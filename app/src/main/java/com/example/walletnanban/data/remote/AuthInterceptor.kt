package com.example.walletnanban.data.remote

import android.content.Context
import com.example.walletnanban.data.local.UserSession
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val context: Context
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()

        val path = request.url().encodedPath()

        if (
            path.contains("/auth/login") ||
            path.contains("/auth/signup")
        ) {
            return chain.proceed(request)
        }

        val token: String? = runBlocking {
            UserSession(context).tokenFlow.first()
        }

        val newRequest = if (!token.isNullOrBlank()) {
            request.newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            request
        }

        return chain.proceed(newRequest)
    }
}
