package com.example.onlineparkingsystem.model

data class BookingModel(
    val bookingId: String = "",
    val userId: String = "",
    val parkingSpotId: Int = 0,
    val parkingSpotName: String = "",
    val username: String = "",
    val nic: String = "",
    val vehicleType: String = "",
    val vehicleModel: String = "",
    val vehicleNumber: String = "",
    val province: String = "",
    val district: String = "",
    val timestamp: Long = 0L,
    val paymentStatus: String? = null,   // "Success", "Failed", or null
    val transactionId: String? = null
)