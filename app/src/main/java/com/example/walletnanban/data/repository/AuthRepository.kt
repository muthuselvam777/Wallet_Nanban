package com.example.walletnanban.data.repository

import com.example.walletnanban.data.model.LoginRequest
import com.example.walletnanban.data.model.SignupRequest
import com.example.walletnanban.data.remote.RetrofitInstance.authApi

class AuthRepository {

    suspend fun signup(request: SignupRequest) =
        authApi.signup(request)

    suspend fun login(request: LoginRequest) =
        authApi.login(request)
}
