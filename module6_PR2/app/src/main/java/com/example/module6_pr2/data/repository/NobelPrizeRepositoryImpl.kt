package com.example.module6_pr2.data.repository

import com.example.module6_pr2.data.local.TokenDataStore
import com.example.module6_pr2.data.mapper.toDetail
import com.example.module6_pr2.data.mapper.toItem
import com.example.module6_pr2.data.remote.NobelPrizeApiService
import com.example.module6_pr2.domain.entity.LaureateDetail
import com.example.module6_pr2.domain.entity.NobelLaureateItem
import com.example.module6_pr2.domain.repository.NobelPrizeRepository

class NobelPrizeRepositoryImpl(
    private val apiService: NobelPrizeApiService,
    private val tokenDataStore: TokenDataStore
) : NobelPrizeRepository {

    override suspend fun getNobelLaureates(year: String?, category: String?): List<NobelLaureateItem> {
        val prizes = apiService.getPrizes()
        val token = tokenDataStore.getToken()
        val favoriteIds: Set<Int> = if (token != null) {
            runCatching { apiService.getUserFavorites(token).map { it.id }.toSet() }
                .getOrElse { emptySet() }
        } else emptySet()

        return prizes
            .filter { year == null || it.awardYear == year }
            .filter { category == null || it.category == category }
            .map { it.toItem(favoriteIds) }
    }

    override suspend fun getPrizeDetail(prizeId: Int): LaureateDetail? =
        apiService.getPrizes().firstOrNull { it.id == prizeId }?.toDetail()

    override suspend fun addFavorite(prizeId: Int): Boolean {
        val token = tokenDataStore.getToken() ?: return false
        return apiService.addFavorite(token, prizeId)
    }

    override suspend fun removeFavorite(prizeId: Int): Boolean {
        val token = tokenDataStore.getToken() ?: return false
        return apiService.removeFavorite(token, prizeId)
    }
}
