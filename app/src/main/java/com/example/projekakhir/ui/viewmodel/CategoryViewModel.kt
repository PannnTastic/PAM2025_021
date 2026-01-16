package com.example.projekakhir.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projekakhir.data.model.Category
import com.example.projekakhir.data.repository.CategoryRepository
import com.example.projekakhir.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
): ViewModel(){

    private val _categoriesState = MutableStateFlow<Resource<List<Category>>?>(null)
    val categoriesState: StateFlow<Resource<List<Category>>?> = _categoriesState.asStateFlow()

    private val _categoriesDetailState = MutableStateFlow<Resource<Category>?>(null)
    val categoriesDetailState: StateFlow<Resource<Category>?> = _categoriesDetailState.asStateFlow()

    private val _createState = MutableStateFlow<Resource<Category>?>(null)
    val createState: StateFlow<Resource<Category>?> = _createState.asStateFlow()

    private val _editState = MutableStateFlow<Resource<Category>?>(null)
    val editState: StateFlow<Resource<Category>?> = _editState.asStateFlow()

    private val _deleteState = MutableStateFlow<Resource<Unit>?>(null)
    val deleteState: StateFlow<Resource<Unit>?> = _deleteState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    fun refreshCategories() {
        viewModelScope.launch {
            _isRefreshing.value = true
            _categoriesState.value = categoryRepository.getCategories()
            _isRefreshing.value = false
        }
    }


    fun getCategories(){
        viewModelScope.launch {
            _categoriesState.value = Resource.Loading()
            _categoriesState.value = categoryRepository.getCategories()
        }
    }

    fun getDetailCategory(slug: String){
        viewModelScope.launch {
            _categoriesDetailState.value = Resource.Loading()
            _categoriesDetailState.value = categoryRepository.getCategoryBySlug(slug)
        }
    }

    fun createCategory(category: Category){
        viewModelScope.launch {
            _createState.value = Resource.Loading()
            _createState.value = categoryRepository.createCategory(category)
        }
    }

    fun editCategory(slug: String,category: Category){
        viewModelScope.launch {
            _editState.value = Resource.Loading()
            _editState.value = categoryRepository.editCategory(slug,category)
        }
    }

    fun deleteCategory(slug: String){
        viewModelScope.launch {
            _deleteState.value = Resource.Loading()
            _deleteState.value = categoryRepository.deleteCategory(slug)
        }
    }

    fun resetCreate(){
        _createState.value = null
    }

    fun resetEdit(){
        _editState.value = null
    }

    fun resetDelete(){
        _deleteState.value = null
    }
}