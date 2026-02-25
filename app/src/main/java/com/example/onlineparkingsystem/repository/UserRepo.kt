package com.example.onlineparkingsystem.repository

import com.example.onlineparkingsystem.model.UserModel
import com.google.firebase.auth.FirebaseUser

interface UserRepo {

    fun login(
        email: String,
        password: String,
        callback: (success: Boolean, message: String) -> Unit
    )

    fun resetPassword(
        email: String,
        callback: (success: Boolean, message: String) -> Unit
    )

    fun register(
        email: String,
        password: String,
        callback: (success: Boolean, message: String, userId: String?) -> Unit
    )

    fun addUserToDatabase(
        userId: String,
        user: UserModel,
        callback: (success: Boolean, message: String) -> Unit
    )

    fun getUserById(
        userId: String,
        callback: (success: Boolean, user: UserModel?) -> Unit
    )

    fun getAllUsers(
        callback: (success: Boolean, users: List<UserModel>?) -> Unit
    )

    fun getCurrentUser(): FirebaseUser?

    fun deleteUser(
        userId: String,
        callback: (success: Boolean, message: String) -> Unit
    )

    fun updateProfile(
        userId: String,
        user: UserModel,
        callback: (success: Boolean, message: String) -> Unit
    )
}