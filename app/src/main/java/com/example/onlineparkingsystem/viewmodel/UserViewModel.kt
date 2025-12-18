package com.example.onlineparkingsystem.viewmodel

import  UserModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.onlineparkingsystem.repository.UserRepo
import com.google.firebase.auth.FirebaseUser

class UserViewModel(private val repo: UserRepo) : ViewModel() {


    fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.login(email, password, callback)
    }

    fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        repo.register(email, password, callback)
    }

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.forgetPassword(email, callback)
    }


    fun addUserToDatabase(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.addUserToDatabase(userId, model, callback)
    }


    private val _user = MutableLiveData<UserModel?>()
    val user: LiveData<UserModel?>
        get() = _user


    private val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUsers: LiveData<List<UserModel>?>
        get() = _allUsers


    fun getUserById(userId: String) {
        repo.getUserById(userId) { success, user ->
            if (success) {
                _user.postValue(user)
            } else {
                _user.postValue(null)
            }
        }
    }


    fun getAllUser() {
        repo.getAllUser { success, users ->
            if (success) {
                _allUsers.postValue(users)
            } else {
                _allUsers.postValue(emptyList())
            }
        }
    }


    fun getCurrentUser(): FirebaseUser? {
        return repo.getCurrentUser()
    }


    fun deleteUser(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.deleteUser(userId, callback)
    }


    fun updateProfile(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.updateProfile(userId, model, callback)
    }
}
