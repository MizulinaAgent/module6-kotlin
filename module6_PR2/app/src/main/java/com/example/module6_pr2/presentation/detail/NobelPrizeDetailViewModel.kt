package com.example.module6_pr2.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6_pr2.domain.entity.LaureateDetail
import com.example.module6_pr2.domain.usecase.GetLaureateDetailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class DetailState {
    object Loading : DetailState()
    data class Success(val detail: LaureateDetail) : DetailState()
    data class Error(val message: String) : DetailState()
}

class NobelPrizeDetailViewModel(
    private val getLaureateDetailUseCase: GetLaureateDetailUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<DetailState>(DetailState.Loading)
    val state: StateFlow<DetailState> = _state

    private var currentPrizeId: Int = 0

    fun load(prizeId: Int) {
        currentPrizeId = prizeId
        viewModelScope.launch {
            _state.value = DetailState.Loading
            runCatching { getLaureateDetailUseCase(prizeId) }
                .onSuccess { detail ->
                    _state.value = if (detail != null) DetailState.Success(detail)
                    else DetailState.Error("Премия не найдена")
                }
                .onFailure { _state.value = DetailState.Error(it.message ?: "Ошибка загрузки") }
        }
    }

    fun retry() = load(currentPrizeId)

    companion object {
        fun factory(useCase: GetLaureateDetailUseCase) = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                NobelPrizeDetailViewModel(useCase) as T
        }
    }
}
