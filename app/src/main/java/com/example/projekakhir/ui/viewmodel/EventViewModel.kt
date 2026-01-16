package com.example.projekakhir.ui.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projekakhir.data.model.Event
import com.example.projekakhir.data.repository.EventRepository
import com.example.projekakhir.utils.FileUtils
import com.example.projekakhir.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EventViewModel @Inject constructor(
    private val eventRepository: EventRepository
) : ViewModel() {

    private val _eventsState = MutableStateFlow<Resource<List<Event>>?>(null)
    val eventsState: StateFlow<Resource<List<Event>>?> = _eventsState.asStateFlow()

    private val _eventsDetailState = MutableStateFlow<Resource<Event>?>(null)
    val eventsDetailState: StateFlow<Resource<Event>?> = _eventsDetailState.asStateFlow()

    private val _searchState = MutableStateFlow<Resource<List<Event>>?>(null)
    val searchState: StateFlow<Resource<List<Event>>?> = _searchState.asStateFlow()

    private val _createState = MutableStateFlow<Resource<Event>?>(null)
    val createState: StateFlow<Resource<Event>?> = _createState.asStateFlow()

    private val _editState = MutableStateFlow<Resource<Event>?>(null)
    val editState: StateFlow<Resource<Event>?> = _editState.asStateFlow()

    private val _deleteState = MutableStateFlow<Resource<Unit>?>(null)
    val deleteState: StateFlow<Resource<Unit>?> = _deleteState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    fun refreshEvents() {
        viewModelScope.launch {
            _isRefreshing.value = true
            _eventsState.value = eventRepository.getEvents()
            _isRefreshing.value = false
        }
    }

    fun getEvents(){
        viewModelScope.launch {
            _eventsState.value = Resource.Loading()
            _eventsState.value = eventRepository.getEvents()
        }
    }

    fun getEventsBySlug(slug: String){
        viewModelScope.launch {
            _eventsDetailState.value = Resource.Loading()
            _eventsDetailState.value = eventRepository.getEventsBySlug(slug)
        }
    }

    fun searchEvents(query: String){
        viewModelScope.launch {
            _searchState.value = Resource.Loading()
            _searchState.value = eventRepository.searchEvent(query)
        }
    }

    fun createEvent(
        nama: String,
        description: String,
        startDate: String,
        endDate: String,
        saleStartDate: String,
        saleEndDate: String,
        price: Int,
        location: String,
        categoryId: Int,
        imageUri: Uri,
        context: Context
    ){
        viewModelScope.launch {
            _createState.value = Resource.Loading()
            try {
                val file = FileUtils.uriToFile(imageUri, context)
                _createState.value = eventRepository.createEvent(
                    nama, description, startDate, endDate, saleStartDate, saleEndDate,
                    price, location, categoryId, file
                )
            } catch (e: Exception) {
                _createState.value = Resource.Error("Gagal memproses gambar")
            }
        }
    }

    fun editEvents(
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
        imageUri: Uri?,
        context: Context
    ) {
        viewModelScope.launch {
            _editState.value = Resource.Loading()
            try {
                val file = imageUri?.let { FileUtils.uriToFile(it, context) }
                _editState.value = eventRepository.editEvent(
                    slug,
                    nama,
                    description,
                    startDate,
                    endDate,
                    saleStartDate,
                    saleEndDate,
                    price,
                    location,
                    categoryId,
                    file
                )
            } catch (e: Exception) {
                _editState.value = Resource.Error("Gagal memproses gambar")
            }
        }
    }

    fun deleteEvent(slug: String){
        viewModelScope.launch {
            _deleteState.value = Resource.Loading()
            _deleteState.value = eventRepository.deleteEvent(slug)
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