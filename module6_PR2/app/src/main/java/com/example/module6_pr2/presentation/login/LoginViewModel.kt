package com.example.module6_pr2.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6_pr2.data.local.TokenDataStore
import com.example.module6_pr2.data.remote.NobelPrizeApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val apiService: NobelPrizeApiService,
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    sealed class LoginState {
        object Checking : LoginState()
        object Idle : LoginState()
        object Loading : LoginState()
        object Success : LoginState()
        data class Error(val message: String) : LoginState()
    }

    private val _state = MutableStateFlow<LoginState>(LoginState.Checking)
    val state: StateFlow<LoginState> = _state

    init {
        checkStoredToken()
    }

    private fun checkStoredToken() {
        viewModelScope.launch {
            val token = tokenDataStore.getToken()
            _state.value = if (token != null) LoginState.Success else LoginState.Idle
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState.Loading
            runCatching { apiService.login(username, password) }
                .onSuccess { response ->
                    tokenDataStore.saveToken(response.token)
                    _state.value = LoginState.Success
                }
                .onFailure { e ->
                    _state.value = LoginState.Error(e.message ?: "Ошибка входа")
                }
        }
    }

    fun logout() {
        viewModelScope.launch {
            tokenDataStore.clearToken()
            _state.value = LoginState.Idle
        }
    }

    companion object {
        fun factory(apiService: NobelPrizeApiService, tokenDataStore: TokenDataStore) =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    LoginViewModel(apiService, tokenDataStore) as T
            }
    }
}
