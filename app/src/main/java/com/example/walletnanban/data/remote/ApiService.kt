package com.example.walletnanban.data.remote

import com.example.walletnanban.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @PUT("profile/salary")
    suspend fun updateSalary(
        @Body body: Map<String, Int>
    ): Response<MessageResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("auth/signup")
    suspend fun signup(@Body request: SignupRequest): Response<MessageResponse>


}
