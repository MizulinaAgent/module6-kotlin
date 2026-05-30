package com.example.module6_pr3.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6_pr3.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val token: String) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            _state.value = LoginState.Error("Заполните все поля")
            return
        }
        viewModelScope.launch {
            _state.value = LoginState.Loading
            runCatching { loginUseCase(username, password) }
                .onSuccess { token -> _state.value = LoginState.Success(token) }
                .onFailure { e ->
                    val message = when {
                        e.message?.contains("401") == true ||
                        e.message?.contains("Unauthorized") == true -> "Неверные учётные данные"
                        e.message?.contains("Unable to resolve") == true ||
                        e.message?.contains("UnknownHostException") == true -> "Нет соединения с интернетом"
                        else -> e.message ?: "Ошибка входа"
                    }
                    _state.value = LoginState.Error(message)
                }
        }
    }

    fun resetError() {
        if (_state.value is LoginState.Error) _state.value = LoginState.Idle
    }

    companion object {
        fun factory(useCase: LoginUseCase) = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                LoginViewModel(useCase) as T
        }
    }
}
