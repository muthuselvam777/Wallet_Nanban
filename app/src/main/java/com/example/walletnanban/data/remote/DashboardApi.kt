package com.example.walletnanban.data.remote

import com.example.walletnanban.data.model.DashboardResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface DashboardApi {

    @GET("api/dashboard/{userId}")
    suspend fun getDashboard(
        @Path("userId") userId: Long
    ): DashboardResponse

    @GET("api/dashboard/{userId}/{month}/{year}")
    suspend fun getDashboardByMonth(
        @Path("userId") userId: Long,
        @Path("month") month: Int,
        @Path("year") year: Int
    ): DashboardResponse
}
