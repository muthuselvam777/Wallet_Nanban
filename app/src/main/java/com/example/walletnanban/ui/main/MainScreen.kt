package com.example.walletnanban.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.walletnanban.ui.components.BottomBar
import com.example.walletnanban.ui.navigation.BottomNavGraph
import com.example.walletnanban.viewmodel.ExpenseViewModel
import com.example.walletnanban.viewmodel.UserViewModel

@Composable
fun MainScreen(
    rootNavController: NavHostController,
    userViewModel: UserViewModel
) {
    val bottomNavController = rememberNavController()
    val expenseViewModel: ExpenseViewModel = viewModel()
    
    val userId by userViewModel.userId.collectAsState()

    // 🛡️ Handle null userId to prevent crash
    if (userId == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Scaffold(
        bottomBar = { BottomBar(bottomNavController) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { bottomNavController.navigate("add") }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Expense")
            }
        }
    ) { padding ->
        BottomNavGraph(
            navController = bottomNavController,
            userId = userId!!, // Safe to unwrap here because of the check above
            userViewModel = userViewModel,
            expenseViewModel = expenseViewModel,
            modifier = Modifier.padding(padding)
        )
    }
}
