package com.example.domain.repository

import com.example.domain.model.Prize

interface PrizeRepository {
    suspend fun getAll(): List<Prize>
    suspend fun getById(id: Int): Prize?
    suspend fun getUserPrizes(userId: Int): List<Prize>
    suspend fun addUserPrize(userId: Int, prizeId: Int): Boolean
    suspend fun removeUserPrize(userId: Int, prizeId: Int): Boolean
}
