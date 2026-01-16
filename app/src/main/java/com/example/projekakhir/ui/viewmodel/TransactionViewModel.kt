package com.example.projekakhir.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projekakhir.data.model.CheckoutRequest
import com.example.projekakhir.data.model.Event
import com.example.projekakhir.data.model.Statistics
import com.example.projekakhir.data.model.Transaction
import com.example.projekakhir.data.repository.TransactionRepository
import com.example.projekakhir.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository
): ViewModel(){

    private val _myTransactionsState = MutableStateFlow<Resource<List<Transaction>>?>(null)
    val myTransactionState: StateFlow<Resource<List<Transaction>>?> = _myTransactionsState.asStateFlow()

    private val _allTransactionsState = MutableStateFlow<Resource<List<Transaction>>?>(null)
    val allTransactionState: StateFlow<Resource<List<Transaction>>?> = _allTransactionsState.asStateFlow()

    private val _checkoutState = MutableStateFlow<Resource<Transaction>?>(null)
    val checkoutState: StateFlow<Resource<Transaction>?> = _checkoutState.asStateFlow()

    private val _updateState = MutableStateFlow<Resource<Transaction>?>(null)
    val updateState: StateFlow<Resource<Transaction>?> = _updateState.asStateFlow()

    private val _statisticsState = MutableStateFlow<Resource<Statistics>?>(null)
    val statisticsState: StateFlow<Resource<Statistics>?> = _statisticsState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    fun refreshMyTransactions() {
        viewModelScope.launch {
            _isRefreshing.value = true
            _myTransactionsState.value = transactionRepository.getMyTransactions()
            _isRefreshing.value = false
        }
    }

    fun refreshAllTransactions() {
        viewModelScope.launch {
            _isRefreshing.value = true
            _allTransactionsState.value = transactionRepository.getAllTransactions()
            _isRefreshing.value = false
        }
    }

    fun refreshStatistics() {
        viewModelScope.launch {
            _isRefreshing.value = true
            _statisticsState.value = transactionRepository.getTransactionStatistics()
            _isRefreshing.value = false
        }
    }


    fun checkout(
        type: String,
        itemId: Int,
        quantity: Int,
        paymentMethod: String,
        notes: String? = null,
        sizes: String? = null
    ){
        viewModelScope.launch {
            _checkoutState.value = Resource.Loading()
            val request = CheckoutRequest(
                type = type,
                itemId = itemId,
                quantity = quantity,
                paymentMethod = paymentMethod,
                notes = notes,
                size = sizes
            )
            _checkoutState.value = transactionRepository.checkout(request)
        }
    }

    fun getMyTransactions(){
        viewModelScope.launch {
            _myTransactionsState.value = Resource.Loading()
            _myTransactionsState.value = transactionRepository.getMyTransactions()
        }
    }

    fun getAllTransactions(){
        viewModelScope.launch {
            _allTransactionsState.value = Resource.Loading()
            _allTransactionsState.value = transactionRepository.getAllTransactions()

        }
    }

    fun updateTransactionStatus(id: Int,status: String){
        viewModelScope.launch {
            _updateState.value = Resource.Loading()
            _updateState.value = transactionRepository.updateTransactionStatus(id, status)
        }
    }

    fun statistics(){
        viewModelScope.launch {
            _statisticsState.value = Resource.Loading()
            _statisticsState.value = transactionRepository.getTransactionStatistics()
        }
    }

    fun resetCheckout(){
        _checkoutState.value = null
    }

    fun resetUpdateStatus(){
        _updateState.value = null
    }
}