package com.example.onlineparkingsystem.view

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.onlineparkingsystem.R
import com.example.onlineparkingsystem.model.BookingModel
import com.example.onlineparkingsystem.ui.theme.Blue
import com.example.onlineparkingsystem.ui.theme.White

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashboardBody()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardBody() {

    val context = LocalContext.current
    val activity = context as Activity

    data class NavItem(val label: String, val icon: Int)
    var selectedIndex by remember { mutableStateOf(0) }
    val listNav = listOf(
        NavItem("Home", R.drawable.baseline_home_24),
        NavItem("Booking", R.drawable.baseline_book_online_24),
        NavItem("Payment", R.drawable.baseline_payment_24),
        NavItem("History", R.drawable.baseline_history_24)
    )

    // Shared state
    var bookingHistory by remember { mutableStateOf<List<BookingModel>>(emptyList()) }
    var currentBooking by remember { mutableStateOf<BookingModel?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Blue,
                    actionIconContentColor = White,
                    titleContentColor = White,
                    navigationIconContentColor = White
                ),
                title = { Text("Dashboard") },
                navigationIcon = {
                    IconButton(onClick = { activity.finish() }) {
                        Icon(painter = painterResource(R.drawable.baseline_arrow_back_ios_24), contentDescription = null)
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                listNav.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(painterResource(item.icon), contentDescription = null) },
                        label = { Text(item.label) },
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index }
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (selectedIndex) {
                0 -> HomeScreen()
                1 -> BookingScreen(onBookingConfirmed = { booking ->
                    currentBooking = booking
                    selectedIndex = 2
                })
                2 -> currentBooking?.let { booking ->
                    PaymentScreen(
                        booking = booking,
                        onPaymentSuccess = { txnId ->
                            val paidBooking = booking.copy(paymentStatus = "Success", transactionId = txnId)
                            bookingHistory = bookingHistory + paidBooking
                            currentBooking = null
                            selectedIndex = 3
                        },
                        onCancel = {
                            currentBooking = null
                            selectedIndex = 1
                        }
                    )
                } ?: BookingScreen(onBookingConfirmed = { booking ->
                    currentBooking = booking
                    selectedIndex = 2
                })
                3 -> HistoryScreen(bookings = bookingHistory)
                else -> HomeScreen()
            }
        }
    }
}