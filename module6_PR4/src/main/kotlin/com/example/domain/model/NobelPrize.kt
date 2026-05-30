package com.example.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class NobelPrize(
    val year: Int,
    val category: String,
    val categoryFullName: String,
    val laureates: List<Laureate>
)
