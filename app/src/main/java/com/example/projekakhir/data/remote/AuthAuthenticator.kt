package com.example.projekakhir.data.remote

import com.example.projekakhir.data.model.RefreshTokenRequest
import com.example.projekakhir.utils.TokenManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject
import javax.inject.Provider

class AuthAuthenticator @Inject constructor(
    private val tokenManager: TokenManager,
    private val apiService: Provider<ApiService>
): Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        
        if (response.request.url.pathSegments.lastOrNull() == "refresh") {
            android.util.Log.e("AuthAuthenticator", "Refresh endpoint itself failed. Logging out.")
            runBlocking { 
                tokenManager.clearData()
            }
            return null
        }

        if (response.code == 401){
            val refreshToken = runBlocking {
                tokenManager.getrefreshToken().first()
            }
            if (refreshToken == null) {
                android.util.Log.e("AuthAuthenticator", "RefreshToken is NULL! Logging out.")
                runBlocking { 
                    tokenManager.clearData()
                }
                return null
            }

            return runBlocking {
                try {
                    android.util.Log.d("AuthAuthenticator", "Refreshing token...")
                    
                    val request = RefreshTokenRequest(refreshToken)
                    val apiResponse = apiService.get().refreshToken(request)
                    
                    if (apiResponse.success && apiResponse.data != null){
                        val newToken = apiResponse.data.token
                        val newRefreshToken = apiResponse.data.refreshToken
                        android.util.Log.d("AuthAuthenticator", "Success! New Token: ${newToken.take(10)}...")
                        
                        tokenManager.saveToken(newToken, newRefreshToken)
                        response.request.newBuilder()
                            .header("Authorization", "Bearer $newToken")
                            .build()
                    }else{
                        android.util.Log.e("AuthAuthenticator", "Failed: ${apiResponse.message}")
                        tokenManager.clearData()
                        null
                    }
                }catch (e: Exception){
                    android.util.Log.e("AuthAuthenticator", "Exception: ${e.message}")
                    tokenManager.clearData()
                    null
                }
            }
        }
        return null
    }
}
