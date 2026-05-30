package com.example.module6_pr2.domain.repository

import com.example.module6_pr2.domain.entity.LaureateDetail
import com.example.module6_pr2.domain.entity.NobelLaureateItem

interface NobelPrizeRepository {
    suspend fun getNobelLaureates(
        year: String? = null,
        category: String? = null
    ): List<NobelLaureateItem>

    suspend fun getPrizeDetail(prizeId: Int): LaureateDetail?

    suspend fun addFavorite(prizeId: Int): Boolean

    suspend fun removeFavorite(prizeId: Int): Boolean
}
