package com.example.module6_pr2.domain.entity

data class NobelLaureateItem(
    val prizeId: Int,
    val awardYear: String,
    val category: String,
    val categoryFullName: String,
    val fullName: String,
    val motivation: String,
    val isFavorite: Boolean = false
)
