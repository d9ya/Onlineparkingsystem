package com.example.onlineparkingsystem.repository

import com.example.onlineparkingsystem.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore

class UserRepoImpl : UserRepo {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val userCollection = db.collection("users")

    // 🔐 LOGIN
    override fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                callback(true, "Login successful")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Login failed")
            }
    }


    override fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener {
                callback(true, "Password reset email sent")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Failed to send reset email")
            }
    }

    override fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                val userId = it.user?.uid ?: ""
                callback(true, "Registration successful", userId)
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Registration failed", "")
            }
    }


    override fun addUserToDatabase(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        userCollection.document(userId)
            .set(model)
            .addOnSuccessListener {
                callback(true, "User added to database")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Failed to save user")
            }
    }


    override fun getUserById(
        userId: String,
        callback: (Boolean, UserModel?) -> Unit
    ) {
        userCollection.document(userId)
            .get()
            .addOnSuccessListener { doc ->
                val user = doc.toObject(UserModel::class.java)
                callback(true, user)
            }
            .addOnFailureListener {
                callback(false, null)
            }
    }


    override fun getAllUser(
        callback: (Boolean, List<UserModel>?) -> Unit
    ) {
        userCollection.get()
            .addOnSuccessListener { snapshot ->
                val users = snapshot.toObjects(UserModel::class.java)
                callback(true, users)
            }
            .addOnFailureListener {
                callback(false, null)
            }
    }


    override fun getCurrentUser(): FirebaseUser? {
        return auth.currentUser
    }

    override fun deleteUser(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {
        userCollection.document(userId)
            .delete()
            .addOnSuccessListener {
                callback(true, "User deleted")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Failed to delete user")
            }
    }

    override fun updateProfile(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        userCollection.document(userId)
            .set(model)
            .addOnSuccessListener {
                callback(true, "Profile updated")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Update failed")
            }
    }
}
