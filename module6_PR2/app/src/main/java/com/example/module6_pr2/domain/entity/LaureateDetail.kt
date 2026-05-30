package com.example.module6_pr2.domain.entity

data class LaureateDetail(
    val prizeId: Int,
    val awardYear: String,
    val category: String,
    val categoryFullName: String,
    val motivation: String,
    val laureates: List<LaureateBriefInfo>
)

data class LaureateBriefInfo(
    val fullName: String,
    val portion: String,
    val motivation: String,
    val portraitUrl: String
)
