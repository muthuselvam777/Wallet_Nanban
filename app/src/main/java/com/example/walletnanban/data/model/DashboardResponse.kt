package com.example.walletnanban.data.model

import java.math.BigDecimal
import java.time.LocalDate

data class DashboardResponse(
    val salary: BigDecimal,
    val totalExpense: BigDecimal,
    val remaining: BigDecimal,
    val expenses: List<ExpenseItem>
)

data class ExpenseItem(
    val id: Long,
    val amount: BigDecimal,
    val category: String,
    val expenseDate: LocalDate
)
