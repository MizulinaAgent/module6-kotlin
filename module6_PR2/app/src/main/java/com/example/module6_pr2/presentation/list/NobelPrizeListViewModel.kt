package com.example.module6_pr2.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module6_pr2.domain.entity.NobelLaureateItem
import com.example.module6_pr2.domain.usecase.AddFavoriteUseCase
import com.example.module6_pr2.domain.usecase.GetNobelLaureatesUseCase
import com.example.module6_pr2.domain.usecase.RemoveFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class NobelListState {
    object Loading : NobelListState()
    data class Success(val items: List<NobelLaureateItem>) : NobelListState()
    data class Error(val message: String) : NobelListState()
}

class NobelPrizeListViewModel(
    private val getNobelLaureatesUseCase: GetNobelLaureatesUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<NobelListState>(NobelListState.Loading)
    val state: StateFlow<NobelListState> = _state

    private val _selectedYear = MutableStateFlow<String?>(null)
    val selectedYear: StateFlow<String?> = _selectedYear

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory

    private val _showFavoritesOnly = MutableStateFlow(false)
    val showFavoritesOnly: StateFlow<Boolean> = _showFavoritesOnly

    private var allItems: List<NobelLaureateItem> = emptyList()

    fun loadPrizes() {
        viewModelScope.launch {
            _state.value = NobelListState.Loading
            runCatching {
                getNobelLaureatesUseCase(
                    year = _selectedYear.value,
                    category = _selectedCategory.value
                )
            }.onSuccess { items ->
                allItems = items
                updateDisplayedItems()
            }.onFailure { e ->
                _state.value = NobelListState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun setYear(year: String?) {
        _selectedYear.value = year
        loadPrizes()
    }

    fun setCategory(category: String?) {
        _selectedCategory.value = category
        loadPrizes()
    }

    fun toggleFavoritesFilter() {
        _showFavoritesOnly.value = !_showFavoritesOnly.value
        updateDisplayedItems()
    }

    fun toggleFavorite(item: NobelLaureateItem) {
        viewModelScope.launch {
            if (item.isFavorite) {
                removeFavoriteUseCase(item.prizeId)
            } else {
                addFavoriteUseCase(item.prizeId)
            }
            loadPrizes()
        }
    }

    private fun updateDisplayedItems() {
        val displayed = if (_showFavoritesOnly.value) {
            allItems.filter { it.isFavorite }
        } else allItems
        _state.value = if (displayed.isEmpty()) {
            NobelListState.Error("Ничего не найдено")
        } else {
            NobelListState.Success(displayed)
        }
    }

    companion object {
        fun factory(
            getUseCase: GetNobelLaureatesUseCase,
            addUseCase: AddFavoriteUseCase,
            removeUseCase: RemoveFavoriteUseCase
        ) = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                NobelPrizeListViewModel(getUseCase, addUseCase, removeUseCase) as T
        }
    }
}
