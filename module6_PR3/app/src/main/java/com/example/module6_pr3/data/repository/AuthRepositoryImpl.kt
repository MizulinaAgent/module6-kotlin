package com.example.module6_pr3.data.repository

import com.example.module6_pr3.data.local.TokenDataStore
import com.example.module6_pr3.data.remote.AuthApiService
import com.example.module6_pr3.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val apiService: AuthApiService,
    private val tokenDataStore: TokenDataStore
) : AuthRepository {

    override suspend fun login(username: String, password: String): String {
        val response = apiService.login(username, password)
        if (response.token.isEmpty()) throw Exception("Неверные учётные данные")
        return response.token
    }

    override suspend fun saveToken(token: String) = tokenDataStore.saveToken(token)

    override suspend fun getToken(): String? = tokenDataStore.getToken()

    override suspend fun clearToken() = tokenDataStore.clearToken()
}
