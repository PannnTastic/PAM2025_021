package com.example.projekakhir.ui.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projekakhir.data.model.Merchandise
import com.example.projekakhir.data.repository.MerchRepository
import com.example.projekakhir.utils.FileUtils
import com.example.projekakhir.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class MerchViewModel @Inject constructor(
    private val merchRepository: MerchRepository
): ViewModel(){

    private val _merchState = MutableStateFlow<Resource<List<Merchandise>>?>(null)
    val merchState: StateFlow<Resource<List<Merchandise>>?> = _merchState.asStateFlow()

    private val _merchDetailState = MutableStateFlow<Resource<Merchandise>?>(null)
    val merchDetailState: StateFlow<Resource<Merchandise>?> = _merchDetailState.asStateFlow()

    private val _searchState = MutableStateFlow<Resource<List<Merchandise>>?>(null)
    val searchState: StateFlow<Resource<List<Merchandise>>?> = _searchState.asStateFlow()

    private val _createState = MutableStateFlow<Resource<Merchandise>?>(null)
    val createState: StateFlow<Resource<Merchandise>?> = _createState.asStateFlow()

    private val _editState = MutableStateFlow<Resource<Merchandise>?>(null)
    val editState: StateFlow<Resource<Merchandise>?> = _editState.asStateFlow()

    private val _deleteState = MutableStateFlow<Resource<Unit>?>(null)
    val deleteState: StateFlow<Resource<Unit>?> = _deleteState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing : StateFlow<Boolean> = _isRefreshing.asStateFlow()

    fun refreshMerchandises(){
        viewModelScope.launch {
            _isRefreshing.value = true
            _merchState.value = merchRepository.getMerchandise()
            _isRefreshing.value = false
        }
    }

    fun getMerchandises(){
        viewModelScope.launch {
            _merchState.value = Resource.Loading()
            _merchState.value = merchRepository.getMerchandise()
        }
    }

    fun getDetailMerchandise(slug: String){
        viewModelScope.launch {
            _merchDetailState.value = Resource.Loading()
            _merchDetailState.value = merchRepository.getMerchandiseBySlug(slug)
        }
    }

    fun searchMerchandises(query: String){
        viewModelScope.launch {
            _searchState.value = Resource.Loading()
            _searchState.value = merchRepository.searchMerchandise(query)
        }
    }

    fun createMerchandise(
        nama: String,
        description: String,
        price: Int,
        available: Boolean,
        ukuran: List<String>,
        imageUri: Uri,
        context: Context
    ){
        viewModelScope.launch {
            _createState.value = Resource.Loading()
            try {
                val file = FileUtils.uriToFile(imageUri,context)
                _createState.value = merchRepository.createMerchandise(
                    nama,
                    description,
                    price,
                    available,
                    ukuran,
                    file
                )
            }catch (e: Exception){
                _createState.value = Resource.Error("Gagal Membbuat Merchandise")
            }
        }
    }

    fun editMerchandise(
        slug: String,
        nama: String,
        description: String,
        price: Int,
        available: Boolean,
        ukuran: List<String>,
        imageUri: Uri?,
        context: Context
    ){
        viewModelScope.launch {
            _editState.value = Resource.Loading()
            try {
                val file = imageUri?.let { FileUtils.uriToFile(it,context) }
                _editState.value = merchRepository.editMerchandise(
                    slug,
                    nama,
                    description,
                    price,
                    available,
                    ukuran,
                    file,
                )
            }catch (e: Exception){
                _editState.value = Resource.Error("Gagal Mengedit Merchandise")
            }
        }
    }

    fun deleteMerchandise(slug: String){
        viewModelScope.launch {
            _deleteState.value = Resource.Loading()
            _deleteState.value = merchRepository.deleteMerchandise(slug)
        }
    }

    fun resetCreateState(){
        _createState.value = null
    }

    fun resetEditState(){
        _editState.value = null
    }

    fun resetDeleteState(){
        _deleteState.value = null
    }

}