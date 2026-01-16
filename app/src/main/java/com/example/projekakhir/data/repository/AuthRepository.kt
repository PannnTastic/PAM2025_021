package com.example.projekakhir.data.repository

import com.example.projekakhir.data.model.AuthData
import com.example.projekakhir.data.model.LoginRequest
import com.example.projekakhir.data.model.RegisterRequest
import com.example.projekakhir.data.model.User
import com.example.projekakhir.data.remote.ApiService
import com.example.projekakhir.utils.Resource
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val apiService: ApiService
){
    suspend fun login(
        email: String,
        password: String
    ): Resource<AuthData>{
        return try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Login Gagal")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): Resource<AuthData>{
        return try {
            val response = apiService.register(RegisterRequest(fullName, email, password))
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Register Gagal")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun logout(): Resource<Unit>{
        return try {
            val response = apiService.logout()
            if (response.success){
                Resource.Success(Unit)
            }else{
                Resource.Error(response.message ?: "Logout Gagal")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun getUser(): Resource<User>{
        return try {
            val response = apiService.getUser()
            if (response.success && response.data != null) {
                Resource.Success(response.data)
            } else {
                Resource.Error(response.message ?: "Gagal memuat user")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi kesalahan")
        }
    }
}

