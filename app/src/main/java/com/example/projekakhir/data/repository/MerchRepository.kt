package com.example.projekakhir.data.repository

import com.example.projekakhir.data.model.Merchandise
import com.example.projekakhir.data.remote.ApiService
import com.example.projekakhir.utils.ApiResponse
import com.example.projekakhir.utils.Resource
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class MerchRepository @Inject constructor(
    private val apiService: ApiService
){
    private fun String.toTextBody() = this.toRequestBody("text/plain".toMediaTypeOrNull())
    suspend fun getMerchandise(): Resource<List<Merchandise>>{
        return try {
            val response = apiService.getMerchandises()
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Mengambil Merchandise")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun getMerchandiseBySlug(slug: String): Resource<Merchandise>{
       return try {
           val response = apiService.getMerchandisesBySlug(slug)
           if (response.success && response.data != null){
               Resource.Success(response.data)
           }else{
               Resource.Error(response.message ?: "Gagal Mengambil Merchandise")
           }
       }catch (e: Exception){
           Resource.Error(e.message ?: "Terjadi Kesalahan")
       }
    }

    suspend fun searchMerchandise(query: String): Resource<List<Merchandise>>{
        return try {
            val response = apiService.searchMerchandises(query)
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Mengambil Merchandise")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }

    suspend fun createMerchandise(
        nama: String,
        description: String,
        price: Int,
        available: Boolean,
        ukuran: List<String>,
        file: File
    ): Resource<Merchandise> {
        return try {
            val namaBody = nama.toRequestBody("text/plain".toMediaTypeOrNull())
            val descriptionBody = description.toRequestBody("text/plain".toMediaTypeOrNull())
            val priceBody = price.toString().toRequestBody("text/plain".toMediaTypeOrNull())
            val availableBody = available.toString().toRequestBody("text/plain".toMediaTypeOrNull())
            
            // Fix: Kirim sebagai List MultiPart, bukan JSON String
            val ukuranParts = ukuran.map { MultipartBody.Part.createFormData("ukuran", it) }

            val requestImageFile = file.asRequestBody("image/jpeg".toMediaTypeOrNull())
            val imageMultipart: MultipartBody.Part = MultipartBody.Part.createFormData(
                "image",
                file.name,
                requestImageFile
            )
            val response = apiService.createMerchandise(
                namaBody,
                descriptionBody,
                priceBody,
                availableBody,
                ukuranParts,
                imageMultipart
            )
            if (response.success && response.data != null){
                Resource.Success(response.data)
            } else {
                Resource.Error(response.message ?: "Gagal Membuat Merchandise")
            }
        } catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan")
        }
    }


    suspend fun editMerchandise(
        slug: String, nama: String, description: String, price: Int, available: Boolean, ukuran: List<String>, file: File?
    ): Resource<Merchandise> {
        return try {
            val ukuranParts = ukuran.map { MultipartBody.Part.createFormData("ukuran", it) }

            // Jika file ada, buat part gambar. Jika null, kirim null.
            val imagePart = file?.let { prepareImagePart(it, "image") }
            val response = apiService.editMerchandise(
                slug, nama.toTextBody(), description.toTextBody(), price.toString().toTextBody(), available.toString().toTextBody(),
                ukuranParts, imagePart
            )
            handleResponse(response)
        } catch (e: Exception){ Resource.Error(e.message ?: "Error") }
    }

    suspend fun deleteMerchandise(slug: String): Resource<Unit>{
        return try {
            val response = apiService.deleteMerchandise(slug)
            if (response.success){
                Resource.Success(Unit)
            }else{
                Resource.Error(response.message ?: "Gagal Menghapus Merchandise")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "terjadi Ksalahan saat menghapus Merchandise")
        }
    }
}

private fun prepareImagePart(file: File, partName: String): MultipartBody.Part {
    val requestFile = file.asRequestBody("image/jpeg".toMediaTypeOrNull())
    return MultipartBody.Part.createFormData(partName, file.name, requestFile)
}

private fun <T> handleResponse(response: ApiResponse<T>): Resource<T> {
    return if (response.success && response.data != null) Resource.Success(response.data)
    else Resource.Error(response.message ?: "Gagal")
}


