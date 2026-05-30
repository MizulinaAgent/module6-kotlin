package com.example.module6_pr2.domain.usecase

import com.example.module6_pr2.domain.entity.LaureateDetail
import com.example.module6_pr2.domain.repository.NobelPrizeRepository

class GetLaureateDetailUseCase(private val repository: NobelPrizeRepository) {
    suspend operator fun invoke(prizeId: Int): LaureateDetail? =
        repository.getPrizeDetail(prizeId)
}
