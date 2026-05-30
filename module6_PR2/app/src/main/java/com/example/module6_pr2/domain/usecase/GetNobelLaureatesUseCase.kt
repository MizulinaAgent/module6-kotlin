package com.example.module6_pr2.domain.usecase

import com.example.module6_pr2.domain.entity.NobelLaureateItem
import com.example.module6_pr2.domain.repository.NobelPrizeRepository

class GetNobelLaureatesUseCase(private val repository: NobelPrizeRepository) {
    suspend operator fun invoke(
        year: String? = null,
        category: String? = null
    ): List<NobelLaureateItem> = repository.getNobelLaureates(year, category)
}
