package com.example.module6_pr3.domain.entity

data class UserDetail(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val phone: String,
    val age: Int,
    val gender: String,
    val image: String,
    val address: String
)
