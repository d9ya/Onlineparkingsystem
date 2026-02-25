package com.example.onlineparkingsystem.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.onlineparkingsystem.model.UserModel
import com.example.onlineparkingsystem.repository.UserRepo
import com.google.firebase.auth.FirebaseUser

class UserViewModel(private val repo: UserRepo) : ViewModel() {

    // Login
    fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.login(email, password, callback)
    }

    // Register
    fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String?) -> Unit
    ) {
        repo.register(email, password, callback)
    }

    // Reset password
    fun resetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.resetPassword(email, callback)
    }

    // Add user to database
    fun addUserToDatabase(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.addUserToDatabase(userId, model, callback)
    }

    // LiveData for single user
    private val _user = MutableLiveData<UserModel?>()
    val user: LiveData<UserModel?>
        get() = _user

    // LiveData for all users
    private val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUsers: LiveData<List<UserModel>?>
        get() = _allUsers

    // Get user by ID
    fun getUserById(userId: String) {
        repo.getUserById(userId) { success, user ->
            if (success) {
                _user.postValue(user)
            } else {
                _user.postValue(null)
            }
        }
    }

    // Get all users
    fun getAllUsers() {
        repo.getAllUsers { success, users ->
            if (success) {
                _allUsers.postValue(users)
            } else {
                _allUsers.postValue(emptyList())
            }
        }
    }

    // Get current Firebase user
    fun getCurrentUser(): FirebaseUser? {
        return repo.getCurrentUser()
    }

    // Delete user
    fun deleteUser(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.deleteUser(userId, callback)
    }

    // Update profile
    fun updateProfile(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.updateProfile(userId, model, callback)
    }
}