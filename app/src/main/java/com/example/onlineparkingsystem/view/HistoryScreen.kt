package com.example.onlineparkingsystem.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onlineparkingsystem.model.BookingModel

@Composable
fun HistoryScreen(bookings: List<BookingModel>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FBFF))
    ) {
        Text(
            text = "Booking History",
            fontSize = 24.sp,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0E5AA5))
                .padding(24.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (bookings.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No bookings found", color = Color.Gray, fontSize = 16.sp)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp)
            ) {
                items(bookings) { booking ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Spot: ${booking.parkingSpotName}", fontSize = 16.sp)
                            Text("User: ${booking.username}", fontSize = 14.sp)
                            Text("Vehicle: ${booking.vehicleType} - ${booking.vehicleNumber}", fontSize = 14.sp)
                            Text("Location: ${booking.district}, ${booking.province}", fontSize = 14.sp)
                            Text(
                                "Payment Status: ${booking.paymentStatus ?: "Pending"}",
                                fontSize = 14.sp,
                                color = if (booking.paymentStatus == "Success") Color(0xFF22C55E) else Color.Red
                            )
                            booking.transactionId?.let {
                                Text("Transaction ID: $it", fontSize = 12.sp, color = Color.Gray)
                            }
                        }
                    }
                }
            }
        }
    }
}