package com.example.walletnanban.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.walletnanban.ui.dashboard.DashboardScreen
import com.example.walletnanban.ui.expense.AddExpenseRoute
import com.example.walletnanban.ui.profile.ProfileScreen
import com.example.walletnanban.viewmodel.UserViewModel
import com.example.walletnanban.viewmodel.ExpenseViewModel

@Composable
fun BottomNavGraph(
    navController: NavHostController,
    userId: Long,
    userViewModel: UserViewModel,
    expenseViewModel: ExpenseViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            DashboardScreen(
                userId = userId,
                viewModel = androidx.lifecycle.viewmodel.compose.viewModel()
            )
        }
        composable("add") {
            AddExpenseRoute(
                navController = navController,
                userId = userId,
                expenseViewModel = expenseViewModel
            )
        }
        composable("profile") {
            ProfileScreen(
                userId = userId,
                userViewModel = userViewModel
            )
        }
    }
}
