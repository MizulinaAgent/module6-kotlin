package com.example.models.dto

import com.example.domain.model.Prize
import kotlinx.serialization.Serializable

@Serializable
data class PrizeResponse(
    val id: Int,
    val awardYear: Int,
    val category: String,
    val categoryFullName: String,
    val motivation: String,
    val detailLink: String,
    val laureates: List<LaureateResponse>
)

@Serializable
data class LaureateResponse(
    val id: Int,
    val fullName: String,
    val portion: String,
    val motivation: String,
    val portraitUrl: String
)

fun Prize.toResponse() = PrizeResponse(
    id = id,
    awardYear = awardYear,
    category = category,
    categoryFullName = categoryFullName,
    motivation = motivation,
    detailLink = detailLink,
    laureates = laureates.map {
        LaureateResponse(it.id, it.fullName, it.portion, it.motivation, it.portraitUrl)
    }
)
