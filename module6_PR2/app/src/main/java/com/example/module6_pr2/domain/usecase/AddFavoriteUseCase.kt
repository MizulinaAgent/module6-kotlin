package com.example.module6_pr2.domain.usecase

import com.example.module6_pr2.domain.repository.NobelPrizeRepository

class AddFavoriteUseCase(private val repository: NobelPrizeRepository) {
    suspend operator fun invoke(prizeId: Int): Boolean = repository.addFavorite(prizeId)
}
