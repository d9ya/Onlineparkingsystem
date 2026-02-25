package com.example.onlineparkingsystem.model

data class UserModel(
    val userId: String = "",
    val email: String = "",
    val userName: String = "",
    val phoneNumber: String = "",
    val vehicleNumber: String = "",
    val walletBalance: Double = 0.0
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "userId" to userId,
            "email" to email,
            "userName" to userName,
            "phoneNumber" to phoneNumber,
            "vehicleNumber" to vehicleNumber,
            "walletBalance" to walletBalance
        )
    }
}

data class ParkingSpace(
    val id: Int = 0,
    val name: String = "",
    val available: Int = 0
)