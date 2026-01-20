package com.example.walletnanban.ui.salary

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.walletnanban.viewmodel.SalaryViewModel
import com.example.walletnanban.viewmodel.UserViewModel

@Composable
fun SalaryRoute(
    navController: NavController,
    userViewModel: UserViewModel,
    salaryViewModel: SalaryViewModel = viewModel()
) {
    val userId by userViewModel.userId.collectAsState()

    if (userId == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    SalarySetupScreen(
        onSave = { salary ->
            salaryViewModel.saveSalary(
                userId = userId!!,
                salary = salary,
                userViewModel = userViewModel
            ) {
                navController.navigate("main") {
                    popUpTo("salary") { inclusive = true }
                }
            }
        }
    )
}
