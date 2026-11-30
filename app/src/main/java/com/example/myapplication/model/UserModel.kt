package com.example.myapplication.model

data class UserModel(
    var id: String = "",
    var name: String = "",
    var email: String = "",
    var password: String = ""
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "id" to id,
            "name" to name,
            "email" to email,
            "password" to password
        )
    }
}
