package com.example.walletnanban.data.repository

import com.example.walletnanban.data.model.ExpenseRequest
import com.example.walletnanban.data.model.ExpenseResponse
import com.example.walletnanban.data.remote.ExpenseApi

class ExpenseRepository(
    private val api: ExpenseApi
) {

    suspend fun addExpense(
        userId: Long,
        amount: Int,
        category: String,
        description: String,
        paymentMethod: String,
        expenseDate: String
    ) {
        api.addExpense(
            ExpenseRequest(
                userId = userId,
                amount = amount,
                category = category,
                description = description,
                paymentMethod = paymentMethod,
                expenseDate = expenseDate
            )
        )
    }


    suspend fun getExpenses(userId: Long): List<ExpenseResponse> {
        return api.getExpenses(userId)
    }
}
