package com.example.projekakhir.data.remote

import com.example.projekakhir.utils.TokenManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
) : Interceptor{
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking {
            tokenManager
                .getToken()
                .first()
        }

        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()

        // Jangan timpa header Authorization jika ini adalah request ke endpoint "refresh"
        if (originalRequest.url.pathSegments.lastOrNull() != "refresh") {
            token?.let {
                requestBuilder.header("Authorization", "Bearer $it")
            }
        }
        
        requestBuilder.addHeader("Accept", "application/json")
        
        return chain.proceed(requestBuilder.build())
    }
}