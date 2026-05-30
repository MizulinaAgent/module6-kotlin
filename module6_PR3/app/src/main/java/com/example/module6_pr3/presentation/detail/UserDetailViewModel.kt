package com.example.module6_pr3.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6_pr3.domain.entity.UserDetail
import com.example.module6_pr3.domain.usecase.GetUserDetailUseCase
import com.example.module6_pr3.domain.usecase.LogoutUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UserDetailState {
    object Loading : UserDetailState()
    data class Success(val user: UserDetail) : UserDetailState()
    data class Error(val message: String) : UserDetailState()
}

class UserDetailViewModel(
    private val getUserDetailUseCase: GetUserDetailUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UserDetailState>(UserDetailState.Loading)
    val state: StateFlow<UserDetailState> = _state

    private var currentToken = ""
    private var currentId = 0

    fun load(token: String, id: Int) {
        currentToken = token
        currentId = id
        viewModelScope.launch {
            _state.value = UserDetailState.Loading
            runCatching { getUserDetailUseCase(token, id) }
                .onSuccess { _state.value = UserDetailState.Success(it) }
                .onFailure { _state.value = UserDetailState.Error(it.message ?: "Ошибка загрузки") }
        }
    }

    fun retry() = load(currentToken, currentId)

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            logoutUseCase()
            onDone()
        }
    }

    companion object {
        fun factory(
            getUserDetailUseCase: GetUserDetailUseCase,
            logoutUseCase: LogoutUseCase
        ) = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                UserDetailViewModel(getUserDetailUseCase, logoutUseCase) as T
        }
    }
}
