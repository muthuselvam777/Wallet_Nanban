package com.example.walletnanban.data.remote

import com.example.walletnanban.data.model.SalaryRequest
import com.example.walletnanban.data.model.SalaryStatusResponse
import retrofit2.http.*

interface SalaryApi {

    @GET("api/salary/status/{userId}")
    suspend fun checkSalary(
        @Path("userId") userId: Long
    ): SalaryStatusResponse

    @POST("api/salary/set/{userId}")
    suspend fun saveSalary(
        @Path("userId") userId: Long,
        @Body request: SalaryRequest
    )
}
