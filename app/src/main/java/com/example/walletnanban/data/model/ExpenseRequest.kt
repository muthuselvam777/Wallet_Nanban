package com.example.walletnanban.data.model

data class ExpenseRequest(
    val userId: Long,
    val amount: Int,
    val category: String,
    val description: String,
    val paymentMethod: String,
    val expenseDate: String
)
