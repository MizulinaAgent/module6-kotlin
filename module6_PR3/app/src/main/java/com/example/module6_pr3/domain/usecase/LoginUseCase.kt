package com.example.module6_pr3.domain.usecase

import com.example.module6_pr3.domain.repository.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): String {
        val token = repository.login(username, password)
        repository.saveToken(token)
        return token
    }
}
