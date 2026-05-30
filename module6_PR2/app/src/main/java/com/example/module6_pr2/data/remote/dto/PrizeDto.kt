package com.example.module6_pr2.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PrizeDto(
    val id: Int,
    val awardYear: String,
    val category: String,
    val categoryFullName: String,
    val motivation: String = "",
    val detailLink: String = "",
    val laureates: List<LaureateDto> = emptyList()
)

@Serializable
data class LaureateDto(
    val id: Int,
    val prizeId: Int,
    val fullName: String,
    val portion: String,
    val motivation: String,
    val portraitUrl: String = ""
)

@Serializable
data class LoginRequestDto(val username: String, val password: String)

@Serializable
data class LoginResponseDto(val token: String)
