package com.example.projekakhir.data.repository

import com.example.projekakhir.data.model.CheckoutRequest
import com.example.projekakhir.data.model.Statistics
import com.example.projekakhir.data.model.Transaction
import com.example.projekakhir.data.model.UpdateStatusRequest
import com.example.projekakhir.data.remote.ApiService
import com.example.projekakhir.utils.Resource
import javax.inject.Inject

class TransactionRepository @Inject constructor(
    private val apiService: ApiService
){
    suspend fun checkout(request: CheckoutRequest): Resource<Transaction>{
        return try {
            val response = apiService.checkout(request)
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Melakukan Checkout")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun getMyTransactions(): Resource<List<Transaction>> {
        return try {
            val response = apiService.getMyTransactions()
            if (response.success && response.data != null) {
                Resource.Success(response.data)
            } else {
                Resource.Error(response.message ?: "Gagal memuat transaksi")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi kesalahan")
        }
    }

    suspend fun getAllTransactions(): Resource<List<Transaction>> {
        return try {
            val response = apiService.getAllTransactions()
            if (response.success && response.data != null) {
                Resource.Success(response.data)
            } else {
                Resource.Error(response.message ?: "Gagal memuat transaksi")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi kesalahan")
        }
    }

    suspend fun updateTransactionStatus(id: Int, status: String): Resource<Transaction> {
        return try {
            val response = apiService.updateTransactionStatus(id, UpdateStatusRequest(status))
            if (response.success && response.data != null) {
                Resource.Success(response.data)
            } else {
                Resource.Error(response.message ?: "Gagal update status")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi kesalahan")
        }
    }

    suspend fun getTransactionStatistics(): Resource<Statistics> {
        return try {
            val response = apiService.getTransactionStatistics()
            if (response.success && response.data != null) {
                Resource.Success(response.data)
            } else {
                Resource.Error(response.message ?: "Gagal memuat statistik")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi kesalahan")
        }
    }

    suspend fun getTransactionsById(id: Int): Resource<Transaction>{
        return try {
            val response = apiService.getTransactionsById(id)
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Mendapatkan Transaksi")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan Saat mengambil Transaksi")
        }
    }
}