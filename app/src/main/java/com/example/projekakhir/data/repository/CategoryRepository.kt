package com.example.projekakhir.data.repository

import com.example.projekakhir.data.model.Category
import com.example.projekakhir.data.remote.ApiService
import com.example.projekakhir.utils.Resource
import javax.inject.Inject

class CategoryRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getCategories(): Resource<List<Category>>{
        return try {
            val response =  apiService.getCategories()
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Mengambil Category")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun getCategoryBySlug(slug: String): Resource<Category>{
        return try {
            val response = apiService.getCategoryBySlug(slug)
            if (response.success && response.data != null){
                return Resource.Success(response.data)
            }else{
                return Resource.Error(response.message ?: "Gagal Mengambil Category")
            }
        }catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun editCategory(slug: String, category: Category): Resource<Category>{
        return try {
            val response = apiService.editCategory(slug, category)
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                 Resource.Error(response.message ?: "Gagal Mengedit Category")
            }
        }catch (e : Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun createCategory(category: Category): Resource<Category>{
        return try {
            val response = apiService.createCategory(category)
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Membuat Category")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?:"Terjadi Kesalahan")
        }
    }

    suspend fun deleteCategory(slug: String): Resource<Unit>{
        return try {
            val response = apiService.deleteCategory(slug)
            if (response.success){
                Resource.Success(Unit)
            }else{
                Resource.Error(response.message ?: "Gagal Menghapus Category")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }
}


