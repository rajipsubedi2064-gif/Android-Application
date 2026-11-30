package com.example.myapplication.repository

import com.example.myapplication.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class UserRepoImpl : UserRepo {
    val auth: FirebaseAuth = FirebaseAuth.getInstance()
    val database: FirebaseDatabase = FirebaseDatabase.getInstance()
    val ref: DatabaseReference = database.getReference("users")

    override fun login(
        email: String,
        password: String,
        callback: (String, Boolean) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback("Login successful", true)
                } else {
                    callback("${it.exception?.message}", false)
                }
            }
    }

    override fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback(true, "Register successful", "${auth.currentUser?.uid}")
                } else {
                    callback(false, "${it.exception?.message}", null)
                }
            }
    }

    override fun logout(callback: (String, Boolean) -> Unit) {
        try {
            auth.signOut()
            callback("Logout successful", true)
        } catch (e: Exception) {
            callback(e.localizedMessage ?: "Logout failed", false)
        }
    }

    override fun forgotPassword(
        email: String,
        callback: (String, Boolean) -> Unit
    ) {
        auth.sendPasswordResetEmail(email)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    callback("Password reset email sent to $email", true)
                } else {
                    callback("${it.exception?.message}", false)
                }
            }
    }

    override fun addUserToDatabase(
        id: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(id).setValue(model).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                callback(true, "User added to database successfully")
            } else {
                callback(false, task.exception?.message ?: "Failed to add user")
            }
        }
    }

    override fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    ) {
        ref.child(id).get().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val user = task.result.getValue(UserModel::class.java)
                callback(true, "User fetched successfully", user)
            } else {
                callback(false, task.exception?.message ?: "Failed to fetch user", null)
            }
        }
    }

    override fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {
        ref.get().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val userList = mutableListOf<UserModel>()
                for (snapshot in task.result.children) {
                    val user = snapshot.getValue(UserModel::class.java)
                    if (user != null) {
                        userList.add(user)
                    }
                }
                callback(true, "Users fetched successfully", userList)
            } else {
                callback(false, task.exception?.message ?: "Failed to fetch users", null)
            }
        }
    }

    override fun editProfile(
        id: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(id).setValue(model).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                callback(true, "Profile updated successfully")
            } else {
                callback(false, task.exception?.message ?: "Failed to update profile")
            }
        }
    }

    override fun deleteUser(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(id).removeValue().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                callback(true, "User deleted successfully")
            } else {
                callback(false, task.exception?.message ?: "Failed to delete user")
            }
        }
    }
}
