package com.example.ozzo.data.model

data class UserRegistration(
    val name: String,
    val email: String,
    val password: String,
    val confirmPassword: String,
    var userID : String
)
