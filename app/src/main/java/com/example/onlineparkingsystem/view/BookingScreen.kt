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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onlineparkingsystem.model.ParkingSpace

data class BookingData(
    val parkingSpot: ParkingSpace,
    val username: String,
    val nic: String,
    val vehicleType: String,
    val vehicleModel: String,
    val vehicleNumber: String,
    val province: String,
    val district: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(onBookingConfirmed: (BookingData) -> Unit = {}) {

    val parkingSpaces = listOf(
        ParkingSpace(1, "A1", 3),
        ParkingSpace(2, "A2", 0),
        ParkingSpace(3, "B1", 2),
        ParkingSpace(4, "C1", 1)
    )

    val provinces = listOf("Bagmati", "Madhesh", "Gandaki")
    val districtsMap = mapOf(
        "Bagmati" to listOf("Kathmandu", "Lalitpur"),
        "Madhesh" to listOf("Janakpur", "Birgunj"),
        "Gandaki" to listOf("Pokhara", "Lamjung")
    )

    var selectedSpot by remember { mutableStateOf<ParkingSpace?>(null) }
    var submitted by remember { mutableStateOf(false) }
    var bookingSaved by remember { mutableStateOf(false) }

    var province by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("") }

    var username by remember { mutableStateOf("") }
    var nic by remember { mutableStateOf("") }
    var vehicleType by remember { mutableStateOf("Car") }
    var vehicleModel by remember { mutableStateOf("Model A") }
    var vehicleNumber by remember { mutableStateOf("") }

    fun handleSubmit() {
        submitted = true
        if (username.isBlank() || nic.isBlank() || vehicleNumber.isBlank() ||
            province.isBlank() || district.isBlank() || selectedSpot == null
        ) return

        val bookingData = BookingData(
            parkingSpot = selectedSpot!!,
            username = username,
            nic = nic,
            vehicleType = vehicleType,
            vehicleModel = vehicleModel,
            vehicleNumber = vehicleNumber,
            province = province,
            district = district
        )
        bookingSaved = true
        onBookingConfirmed(bookingData)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FBFF))
    ) {
        Text(
            "BOOKING",
            color = Color.White,
            fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0E5AA5))
                .padding(24.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp)
        ) {
            items(parkingSpaces) { spot ->
                val isActive = selectedSpot?.id == spot.id
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = spot.available > 0) { selectedSpot = spot },
                    colors = CardDefaults.cardColors(
                        containerColor = when {
                            spot.available == 0 -> Color(0xFFFEE2E2)
                            isActive -> Color(0xFF7C94E6)
                            else -> Color(0xFF6D81A9)
                        }
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(spot.name, color = Color.White)
                        Text("Available: ${spot.available}", color = Color.White)
                    }
                }
            }

            // Booking Form
            selectedSpot?.let { spot ->
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            fun fieldError(value: String) = submitted && value.isBlank()

                            OutlinedTextField(
                                value = username,
                                onValueChange = { username = it },
                                label = { Text("User Name") },
                                isError = fieldError(username),
                                modifier = Modifier.fillMaxWidth()
                            )
                            if (fieldError(username)) Text("Invalid user name", color = Color.Red, fontSize = 12.sp)

                            OutlinedTextField(
                                value = nic,
                                onValueChange = { nic = it },
                                label = { Text("NIC Number") },
                                isError = fieldError(nic),
                                modifier = Modifier.fillMaxWidth()
                            )
                            if (fieldError(nic)) Text("Invalid NIC number", color = Color.Red, fontSize = 12.sp)

                            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                // Vehicle Type Dropdown
                                var expandedVehicleType by remember { mutableStateOf(false) }
                                ExposedDropdownMenuBox(
                                    expanded = expandedVehicleType,
                                    onExpandedChange = { expandedVehicleType = !expandedVehicleType },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    OutlinedTextField(
                                        value = vehicleType,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Vehicle Type") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedVehicleType) },
                                        modifier = Modifier.menuAnchor()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedVehicleType,
                                        onDismissRequest = { expandedVehicleType = false }
                                    ) {
                                        listOf("Car", "Bike").forEach { type ->
                                            DropdownMenuItem(text = { Text(type) }, onClick = {
                                                vehicleType = type
                                                expandedVehicleType = false
                                            })
                                        }
                                    }
                                }

                                // Vehicle Model Dropdown
                                var expandedVehicleModel by remember { mutableStateOf(false) }
                                ExposedDropdownMenuBox(
                                    expanded = expandedVehicleModel,
                                    onExpandedChange = { expandedVehicleModel = !expandedVehicleModel },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    OutlinedTextField(
                                        value = vehicleModel,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Vehicle Model") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedVehicleModel) },
                                        modifier = Modifier.menuAnchor()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedVehicleModel,
                                        onDismissRequest = { expandedVehicleModel = false }
                                    ) {
                                        listOf("Model A", "Model B").forEach { model ->
                                            DropdownMenuItem(text = { Text(model) }, onClick = {
                                                vehicleModel = model
                                                expandedVehicleModel = false
                                            })
                                        }
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = vehicleNumber,
                                onValueChange = { vehicleNumber = it },
                                label = { Text("Vehicle Number") },
                                isError = fieldError(vehicleNumber),
                                modifier = Modifier.fillMaxWidth()
                            )
                            if (fieldError(vehicleNumber)) Text("Invalid vehicle number", color = Color.Red, fontSize = 12.sp)

                            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                // Province Dropdown
                                var expandedProvince by remember { mutableStateOf(false) }
                                ExposedDropdownMenuBox(
                                    expanded = expandedProvince,
                                    onExpandedChange = { expandedProvince = !expandedProvince },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    OutlinedTextField(
                                        value = province,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Province") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedProvince) },
                                        modifier = Modifier.menuAnchor()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedProvince,
                                        onDismissRequest = { expandedProvince = false }
                                    ) {
                                        provinces.forEach { p ->
                                            DropdownMenuItem(text = { Text(p) }, onClick = {
                                                province = p
                                                district = ""
                                                expandedProvince = false
                                            })
                                        }
                                    }
                                }

                                // District Dropdown
                                var expandedDistrict by remember { mutableStateOf(false) }
                                ExposedDropdownMenuBox(
                                    expanded = expandedDistrict,
                                    onExpandedChange = { expandedDistrict = !expandedDistrict },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    OutlinedTextField(
                                        value = district,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("District") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedDistrict) },
                                        modifier = Modifier.menuAnchor(),
                                        enabled = province.isNotEmpty()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedDistrict,
                                        onDismissRequest = { expandedDistrict = false }
                                    ) {
                                        districtsMap[province]?.forEach { d ->
                                            DropdownMenuItem(text = { Text(d) }, onClick = {
                                                district = d
                                                expandedDistrict = false
                                            })
                                        }
                                    }
                                }
                            }

                            Button(
                                onClick = { handleSubmit() },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Confirm")
                            }

                            if (bookingSaved) {
                                Text(
                                    "Booking saved successfully",
                                    color = Color(0xFF22C55E),
                                    fontSize = 16.sp,
                                    modifier = Modifier.align(Alignment.CenterHorizontally)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}