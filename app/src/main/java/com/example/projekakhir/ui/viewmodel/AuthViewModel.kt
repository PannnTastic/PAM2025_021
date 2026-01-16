package com.example.projekakhir.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projekakhir.data.model.AuthData
import com.example.projekakhir.data.model.User
import com.example.projekakhir.data.repository.AuthRepository
import com.example.projekakhir.utils.Resource
import com.example.projekakhir.utils.TokenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenManager: TokenManager
) : ViewModel() {
    private val _loginState = MutableStateFlow<Resource<AuthData>?>(null)
    val loginState: StateFlow<Resource<AuthData>?> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow<Resource<AuthData>?>(null)
    val registerState: StateFlow<Resource<AuthData>?> = _registerState.asStateFlow()

    private val _logoutState = MutableStateFlow<Resource<Unit>?>(null)
    val logoutState: StateFlow<Resource<Unit>?> = _logoutState.asStateFlow()

    private val _userState = MutableStateFlow<Resource<User>?>(null)
    val userState: StateFlow<Resource<User>?> = _userState.asStateFlow()

    val isLoggedIn : StateFlow<Boolean> = tokenManager.getToken()
        .map { !it.isNullOrEmpty() }
        .stateIn(
            scope = viewModelScope,
            started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    private val _userRole = MutableStateFlow<String?>(null)
    val userRole: StateFlow<String?> = _userRole.asStateFlow()

    init {
        viewModelScope.launch {
            tokenManager.getUserRole().collect { _userRole.value = it }
        }
    }

    fun login(email : String, password: String){
        viewModelScope.launch {
            _loginState.value = Resource.Loading()
            val result = authRepository.login(email,password)
            if (result is Resource.Success){
                result.data?.let { authData ->
                    tokenManager.saveToken(authData.token,authData.refreshToken)
                    tokenManager.saveUserData(
                        id = authData.user.id,
                        email = authData.user.email,
                        name = authData.user.fullName,
                        role = authData.user.role
                    )
                }
            }
            _loginState.value = result
        }
    }

    fun register(fullName: String, email: String, password: String){
        viewModelScope.launch {
            _registerState.value = Resource.Loading()
            val result = authRepository.register(
                fullName,
                email,
                password
            )
            if (result is Resource.Success){
                result.data?.let { authData ->
                    tokenManager.saveToken(authData.token,authData.refreshToken)
                    tokenManager.saveUserData(
                        id = authData.user.id,
                        email = authData.user.email,
                        name = authData.user.fullName,
                        role = authData.user.role
                    )
                }
            }
            _registerState.value = result
        }
    }

    fun logout(){
        viewModelScope.launch {
            _logoutState.value = Resource.Loading()
            val result = authRepository.logout()
            tokenManager.clearData()
            _logoutState.value = result
        }
    }

    fun getUser(){
        viewModelScope.launch {
            _userState.value = Resource.Loading()
            val result = authRepository.getUser()
            _userState.value = result
        }
    }

    fun resetLoginState(){
        _loginState.value = null
    }

    fun resetRegisterState(){
        _registerState.value = null
    }
}