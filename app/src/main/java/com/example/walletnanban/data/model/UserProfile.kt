package com.example.walletnanban.data.model

data class UserProfile(
    val id: Long,
    val email: String,
    val fullName: String,
    val phone: String?,
    val salary: Int
)
