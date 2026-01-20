package com.example.walletnanban.ui

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.walletnanban.R
import com.example.walletnanban.viewmodel.AuthViewModel
import com.example.walletnanban.viewmodel.SalaryViewModel
import com.example.walletnanban.viewmodel.UserViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    userViewModel: UserViewModel
) {

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel()
    val salaryViewModel: SalaryViewModel = viewModel()

    val loginState by authViewModel.loginState.collectAsState()
    val message by authViewModel.message.collectAsState()

    // ✅ LOGIN SUCCESS HANDLER (ONLY PLACE)
    LaunchedEffect(loginState) {
        loginState?.let { user ->

            val userId = user.userId

            Toast.makeText(context, "Login successful", Toast.LENGTH_SHORT).show()

            userViewModel.setUserId(userId)


            userViewModel.loadUser(userId)

            salaryViewModel.checkSalary(userId) { isSet ->
                if (isSet) {
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                } else {
                    navController.navigate("salary") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            }
        }
    }

    // ❌ ERROR HANDLER
    LaunchedEffect(message) {
        if (message.isNotBlank()) {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    // ================= UI =================
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6FA)),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 60.dp)
        ) {

            Image(
                painter = painterResource(id = R.drawable.icon),
                contentDescription = "logo",
                modifier = Modifier.size(150.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Wallet Nanban",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(0.8f)
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(0.8f)
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    if (email.isBlank() || password.isBlank()) {
                        Toast.makeText(
                            context,
                            "Enter email & password",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        authViewModel.login(context, email, password)
                    }
                }
            ) {
                Text("Login")
            }

            TextButton(
                onClick = { navController.navigate("signup") }
            ) {
                Text("Don't have an account? Sign Up")
            }
        }
    }
}

