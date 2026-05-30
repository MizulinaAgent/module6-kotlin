package com.example.module6_pr3.domain.usecase

import com.example.module6_pr3.domain.repository.AuthRepository

class GetSavedTokenUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(): String? = repository.getToken()
}
