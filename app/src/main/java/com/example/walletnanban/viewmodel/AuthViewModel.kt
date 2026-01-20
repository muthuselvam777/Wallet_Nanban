package com.example.walletnanban.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletnanban.data.local.UserSession
import com.example.walletnanban.data.model.LoginRequest
import com.example.walletnanban.data.model.LoginResponse
import com.example.walletnanban.data.model.SignupRequest
import com.example.walletnanban.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repo = AuthRepository()

    private val _loginState = MutableStateFlow<LoginResponse?>(null)
    val loginState: StateFlow<LoginResponse?> = _loginState

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun login(context: Context, email: String, password: String) {
        viewModelScope.launch {
            try {
                Log.d("AUTH", "Attempting login for: $email")
                val res = repo.login(LoginRequest(email, password))

                if (res.isSuccessful && res.body() != null) {
                    val body = res.body()!!
                    Log.d("AUTH", "Login successful, token: ${body.token}")

                    UserSession(context).saveSession(
                        token = body.token,
                        salary = body.salary
                    )

                    _loginState.value = body
                } else {
                    val errorMsg = res.errorBody()?.string() ?: "Unknown error"
                    Log.e("AUTH", "Login failed: ${res.code()} - $errorMsg")
                    _message.value = "Invalid email or password"
                }

            } catch (e: Exception) {
                Log.e("AUTH", "Login Exception", e)
                _message.value =
                    "Network error: ${e.localizedMessage}. Check if backend is running at 10.0.2.2:8080"
            }
        }
    }

    fun signup(
        fullName: String,
        email: String,
        phone: String,
        password: String
    ) {
        viewModelScope.launch {
            try {
                Log.d("AUTH", "Attempting signup for: $email")
                val res = repo.signup(
                    SignupRequest(fullName, email, phone, password)
                )

                if (res.isSuccessful) {
                    Log.d("AUTH", "Login successful")

                    _message.value = "Login successful"
                } else {
                    val errorMsg = res.errorBody()?.string()
                    Log.e("AUTH", "Login failed: ${res.code()} - $errorMsg")
                    _message.value = errorMsg ?: "Invalid email or password"
                }

            } catch (e: Exception) {
                Log.e("AUTH", "Signup Exception", e)
                _message.value = "Network error: ${e.localizedMessage}"
            }
        }
    }
}

