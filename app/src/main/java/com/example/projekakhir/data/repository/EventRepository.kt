package com.example.projekakhir.data.repository

import com.example.projekakhir.data.model.Event
import com.example.projekakhir.data.remote.ApiService
import com.example.projekakhir.utils.Resource
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class EventRepository @Inject constructor(
    private val apiService: ApiService
){
    private fun String.toTextBody() = this.toRequestBody("text/plain".toMediaTypeOrNull())
    suspend fun getEvents(): Resource<List<Event>>{
        return try{
            val response = apiService.getEvents()
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Mengambil Event")
            }

        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan Saat mengambil event")
        }
    }

    suspend fun getEventsBySlug(slug: String): Resource<Event>{
        return try{
            val response = apiService.getEventBySlug(slug)
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Event Tidak ditemukan")
            }

        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan Saat mengambil event")
        }
    }

    suspend fun searchEvent(query: String): Resource<List<Event>>{
        return try {
            val response = apiService.searchEvents(query)
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Event Tidak ditemukan")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan Saat mengambil event")
        }

    }

    suspend fun createEvent(
        nama: String,
        description: String,
        startDate: String,
        endDate: String,
        saleStartDate: String,
        saleEndDate: String,
        price: Int,
        location: String,
        categoryId: Int,
        file: File
    ): Resource<Event>{
        return try {
            val imagePart = prepareImagePart(file,"image")
            val response = apiService.createEvent(
                nama.toTextBody(),
                description.toTextBody(),
                startDate.toTextBody(),
                endDate.toTextBody(),
                saleStartDate.toTextBody(),
                saleEndDate.toTextBody(),
                price.toString().toTextBody(),
                location.toTextBody(),
                categoryId.toString().toTextBody(),
                imagePart
            )
            if (response.success && response.data != null){
                Resource.Success(response.data)
            }else{
                Resource.Error(response.message ?: "Gagal Membuat Event")
            }
        }catch (e: Exception){
            Resource.Error(e.message ?: "Terjadi Kesalahan Saat mengambil event")
        }
    }

    suspend fun editEvent(
        slug: String,
        nama: String,
        description: String,
        startDate: String,
        endDate: String,
        saleStartDate: String,
        saleEndDate: String,
        price: Int,
        location: String,
        categoryId: Int,
        file: File?
    ): Resource<Event> {
        return try {
            val imagePart = file?.let {prepareImagePart(it,"image")  }
            val response = apiService.editEvent(
                slug,
                nama.toTextBody(),
                description.toTextBody(),
                startDate.toTextBody(),
                endDate.toTextBody(),
                saleStartDate.toTextBody(),
                saleEndDate.toTextBody(),
                price.toString().toTextBody(),
                location.toTextBody(),
                categoryId.toString().toTextBody(),
                imagePart
            )
            if (response.success && response.data != null) {
                Resource.Success(response.data)
            } else {
                Resource.Error(response.message ?: "Gagal Mengedit Event")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi Kesalahan Saat Mengedit Event")
        }
    }

    suspend fun deleteEvent(slug: String): Resource<Unit> {
        return try {
            val response = apiService.deleteEvent(slug)
            if (response.success) {
                Resource.Success(Unit)
            } else {
                Resource.Error(response.message ?: "Gagal menghapus event")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Terjadi kesalahan")
        }
    }


}
private fun prepareImagePart(file: File, partName: String): MultipartBody.Part {
    val requestFile = file.asRequestBody("image/jpeg".toMediaTypeOrNull())
    return MultipartBody.Part.createFormData(partName, file.name, requestFile)
}
