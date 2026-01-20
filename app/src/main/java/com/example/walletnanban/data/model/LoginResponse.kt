package com.example.walletnanban.data.model

data class LoginResponse(
    val token: String,
    val fullName: String,
    val email: String,
    val salary: Int?,
    val userId: Long
)
