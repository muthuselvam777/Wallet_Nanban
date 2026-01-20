package com.example.walletnanban.ui.expense

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.walletnanban.viewmodel.DashboardViewModel
import com.example.walletnanban.viewmodel.ExpenseViewModel

@Composable
fun AddExpenseRoute(
    navController: NavHostController,
    userId: Long,
    expenseViewModel: ExpenseViewModel = viewModel(),
    dashboardViewModel: DashboardViewModel = viewModel()
) {
    AddExpenseScreen(
        navController = navController,
        onSave = { amount, category, description, paymentMethod, expenseDate ->

            expenseViewModel.addExpense(
                userId = userId,
                amount = amount,
                category = category,
                description = description,
                paymentMethod = paymentMethod,
                onSuccess = {
                    dashboardViewModel.loadCurrent(userId)
                    navController.popBackStack()
                },
                onError = {
                    println("ADD EXPENSE ERROR: $it")
                }
            )
        }
    )
}
