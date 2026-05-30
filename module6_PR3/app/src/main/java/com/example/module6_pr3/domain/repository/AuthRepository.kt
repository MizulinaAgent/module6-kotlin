package com.example.module6_pr3.domain.repository

interface AuthRepository {
    suspend fun login(username: String, password: String): String
    suspend fun saveToken(token: String)
    suspend fun getToken(): String?
    suspend fun clearToken()
}
