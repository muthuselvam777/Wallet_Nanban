package com.example.walletnanban.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.walletnanban.ui.LoginScreen
import com.example.walletnanban.ui.SignupScreen
import com.example.walletnanban.ui.main.MainScreen
import com.example.walletnanban.ui.salary.SalaryRoute
import com.example.walletnanban.viewmodel.UserViewModel

@Composable
fun AppNavGraph() {

    val rootNavController = rememberNavController()

    // 🔥 ONE SHARED USER VIEWMODEL (ONLY ONCE)
    val userViewModel: UserViewModel = viewModel()

    NavHost(
        navController = rootNavController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                navController = rootNavController,
                userViewModel = userViewModel
            )
        }

        composable("signup") {
            SignupScreen(rootNavController)
        }

        composable("salary") {
            SalaryRoute(
                navController = rootNavController,
                userViewModel = userViewModel   // ✅ MUST
            )
        }

        composable("main") {
            MainScreen(
                rootNavController = rootNavController,
                userViewModel = userViewModel
            )
        }
    }
}
