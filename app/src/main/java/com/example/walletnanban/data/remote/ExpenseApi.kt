package com.example.walletnanban.data.remote


import com.example.walletnanban.data.model.ExpenseRequest
import com.example.walletnanban.data.model.ExpenseResponse
import retrofit2.http.*

interface ExpenseApi {

     @POST("api/expense/add")
    suspend fun addExpense(
        @Body request: ExpenseRequest
    )

    @GET("api/expense/{userId}")
    suspend fun getExpenses(
        @Path("userId") userId: Long
    ): List<ExpenseResponse>
}
