package com.example.domain.model

data class Prize(
    val id: Int,
    val awardYear: Int,
    val category: String,
    val categoryFullName: String,
    val motivation: String,
    val detailLink: String,
    val laureates: List<Laureate> = emptyList()
)
