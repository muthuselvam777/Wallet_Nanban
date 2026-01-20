package com.example.walletnanban.data.model

data class ExpenseResponse(
    val id: Long,
    val amount: Int,
    val category: String,
    val description: String,
    val paymentMethod: String,
    val expenseDate: String
)
