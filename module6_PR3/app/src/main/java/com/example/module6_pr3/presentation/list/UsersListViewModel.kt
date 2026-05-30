package com.example.module6_pr3.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6_pr3.domain.entity.User
import com.example.module6_pr3.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UsersListState {
    object Loading : UsersListState()
    data class Success(val users: List<User>) : UsersListState()
    data class Error(val message: String) : UsersListState()
}

class UsersListViewModel(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UsersListState>(UsersListState.Loading)
    val state: StateFlow<UsersListState> = _state

    fun loadUsers(token: String) {
        viewModelScope.launch {
            _state.value = UsersListState.Loading
            runCatching { getUsersUseCase(token) }
                .onSuccess { _state.value = UsersListState.Success(it) }
                .onFailure { _state.value = UsersListState.Error(it.message ?: "Ошибка загрузки") }
        }
    }

    companion object {
        fun factory(useCase: GetUsersUseCase) = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                UsersListViewModel(useCase) as T
        }
    }
}
