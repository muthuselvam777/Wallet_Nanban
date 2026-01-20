package com.example.walletnanban.data.remote

import com.example.walletnanban.data.model.UpdateProfileRequest
import com.example.walletnanban.data.model.UserProfile
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface UserApi {

    @GET("api/user/{userId}")
    suspend fun getUser(@Path("userId") userId: Long): UserProfile

    @PUT("api/user/{userId}")
    suspend fun updateProfile(
        @Path("userId") userId: Long,
        @Body request: UpdateProfileRequest
    )
}