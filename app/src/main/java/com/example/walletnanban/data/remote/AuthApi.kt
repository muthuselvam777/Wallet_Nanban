package com.example.walletnanban.data.remote

import com.example.walletnanban.data.model.LoginRequest
import com.example.walletnanban.data.model.LoginResponse
import com.example.walletnanban.data.model.MessageResponse
import com.example.walletnanban.data.model.SignupRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/signup")
    suspend fun signup(
        @Body request: SignupRequest
    ): Response<MessageResponse>

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
}
