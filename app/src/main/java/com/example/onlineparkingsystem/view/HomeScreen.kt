package com.example.onlineparkingsystem.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ParkingSpace(val name: String, val location: String, val slots: Int)

@Composable
fun HomeScreen() {

    // ===== State =====
    var availableSlots by remember { mutableStateOf(5) }
    var showParking by remember { mutableStateOf(false) }
    var parkingSpaces by remember { mutableStateOf(
        listOf(
            ParkingSpace("Central Parkade","Kathmandu", 3),
            ParkingSpace("Downtown Garage","Kathmandu", 2)
        )
    ) }

    // ===== Main Column =====
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        // Hero Section
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF6366F1)),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Good Morning, Diya!", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Manage your parking spaces efficiently", color = Color.White.copy(alpha = 0.9f))
                }
                Text("🌤 28°C", color = Color.White, fontSize = 20.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Cards Section
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {

            // Available Slots Card
            Card(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Nearby Parking Spaces", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Available Slots: $availableSlots", fontSize = 32.sp, color = Color(0xFF4338CA))
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { showParking = true }, modifier = Modifier.fillMaxWidth()) {
                        Text("Find Parking")
                    }
                }
            }

            // Recent Payments Card
            Card(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Recent Payments", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    val payments = listOf(
                        "Rs.100 - Central Parkade",
                        "Rs.200 - Downtown Garage",
                        "Rs.400 - City Center Lot"
                    )
                    payments.forEach { payment ->
                        Text(payment)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Rates Section
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Parking Charges (Per Hour)", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    listOf("🚗 Rs.200", "🏍 Rs.150", "🚐 Rs.400", "🚲 Rs.100", "🅿 Visitor").forEach { rate ->
                        Box(modifier = Modifier.background(Color(0xFF536EC5), RoundedCornerShape(12.dp)).padding(16.dp)) {
                            Text(rate, color = Color.White)
                        }
                    }
                }
            }
        }
    }

    // Parking Modal
    if(showParking) {
        Box(
            Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f))
                .clickable { showParking = false },
            contentAlignment = Alignment.Center
        ) {
            Card(modifier = Modifier.width(300.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Available Parking Spaces", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyColumn {
                        items(parkingSpaces) { space ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFF1F5F9), RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Text(space.name, fontWeight = FontWeight.Bold)
                                Text(space.location)
                                Text("Slots Available: ${space.slots}")
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { showParking = false }, modifier = Modifier.fillMaxWidth()) {
                        Text("Close")
                    }
                }
            }
        }
    }
}