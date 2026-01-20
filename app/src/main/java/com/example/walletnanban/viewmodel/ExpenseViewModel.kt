package com.example.walletnanban.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletnanban.data.model.ExpenseRequest
import com.example.walletnanban.data.model.ExpenseResponse
import com.example.walletnanban.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExpenseViewModel : ViewModel() {

    private val api = RetrofitInstance.expenseApi

    private val _expenses = MutableStateFlow<List<ExpenseResponse>>(emptyList())
    val expenses = _expenses.asStateFlow()

    fun loadExpenses(userId: Long) {
        viewModelScope.launch {
            try {
                _expenses.value = api.getExpenses(userId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addExpense(
        userId: Long,
        amount: Int,
        category: String,
        description: String,
        paymentMethod: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                api.addExpense(
                    ExpenseRequest(
                        userId = userId,
                        amount = amount,
                        category = category,
                        description = description,
                        paymentMethod = paymentMethod,
                        expenseDate = "2023-08-01"
                    )
                )
                onSuccess()   // 🔥 ONLY callback
            } catch (e: Exception) {
                e.printStackTrace()
                onError(e.message ?: "Error")
            }
        }
    }
}
