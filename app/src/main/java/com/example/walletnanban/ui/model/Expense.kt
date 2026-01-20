package com.example.walletnanban.ui.model

data class Expense(
    val id: Int,
    val amount: Double,
    val category: String,
    val date: String,
    val description: String,
    val paymentMethod: String
)
