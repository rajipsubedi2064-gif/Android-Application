package com.example.myapplication.repository

import com.example.myapplication.model.UserModel

interface UserRepo {
    fun login(
        email: String, password: String,
        callback: (String, Boolean) -> Unit
    )
    fun register(
        email: String, password: String,
        callback: (Boolean, String, String?) -> Unit
    )
    fun logout(
        callback: (String, Boolean) -> Unit
    )
    fun forgotPassword(
        email: String,
        callback: (String, Boolean) -> Unit
    )
    fun addUserToDatabase(
        id: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    )
    fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    )
    fun getAllUser(
        callback: (Boolean, String, List<UserModel>?) -> Unit
    )
    fun editProfile(
        id: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    )
    fun deleteUser(
        id: String,
        callback: (Boolean, String) -> Unit
    )
}
