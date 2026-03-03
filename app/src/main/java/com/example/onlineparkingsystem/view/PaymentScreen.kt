package com.example.onlineparkingsystem.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onlineparkingsystem.model.BookingModel
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun PaymentScreen(
    booking: BookingModel,
    onPaymentSuccess: (String) -> Unit,
    onCancel: () -> Unit
) {

    var selectedMethod by remember { mutableStateOf("Khalti") }
    var isProcessing by remember { mutableStateOf(false) }

    val amount = 200

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F8FF))
            .padding(16.dp)
    ) {

        Text(
            text = "PAYMENT",
            fontSize = 22.sp,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0E5AA5))
                .padding(20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text("Booking Summary", fontSize = 18.sp)

                Spacer(modifier = Modifier.height(12.dp))

                Text("Spot: ${booking.parkingSpotName}")
                Text("User: ${booking.username}")
                Text("Vehicle: ${booking.vehicleType} - ${booking.vehicleNumber}")
                Text("Location: ${booking.district}, ${booking.province}")

                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Total Amount: Rs. $amount",
                    fontSize = 18.sp,
                    color = Color(0xFF0E5AA5)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Select Payment Method", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(10.dp))

        listOf("Khalti", "eSewa", "Cash").forEach { method ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedMethod == method,
                    onClick = { selectedMethod = method }
                )
                Text(method)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { isProcessing = true },
            enabled = !isProcessing,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Pay with $selectedMethod")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = { onCancel() },
            enabled = !isProcessing,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }

        if (isProcessing) {
            Spacer(modifier = Modifier.height(30.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(12.dp))
                Text("Processing Payment...")
            }

            LaunchedEffect(Unit) {
                delay(2500)
                val transactionId = "TXN${Random.nextInt(100000, 999999)}"
                onPaymentSuccess(transactionId)
            }
        }
    }
}