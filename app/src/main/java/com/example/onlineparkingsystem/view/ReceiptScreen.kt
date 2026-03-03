package com.example.onlineparkingsystem.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onlineparkingsystem.model.BookingModel

@Composable
fun ReceiptScreen(
    booking: BookingModel,
    onDone: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0FFF4))
            .padding(16.dp)
    ) {

        Text(
            "RECEIPT",
            fontSize = 22.sp,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF16A34A))
                .padding(20.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {

                Text("Booking Confirmed 🎉", fontSize = 18.sp)

                Spacer(modifier = Modifier.height(16.dp))

                Text("Spot: ${booking.parkingSpotName}")
                Text("User: ${booking.username}")
                Text("Vehicle: ${booking.vehicleType} - ${booking.vehicleNumber}")
                Text("Location: ${booking.district}, ${booking.province}")
                Text("Amount Paid: Rs. 200")

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = { onDone() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Done")
                }
            }
        }
    }
}