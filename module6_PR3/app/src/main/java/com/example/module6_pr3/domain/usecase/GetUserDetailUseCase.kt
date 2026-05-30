package com.example.module6_pr3.domain.usecase

import com.example.module6_pr3.domain.entity.UserDetail
import com.example.module6_pr3.domain.repository.UserRepository

class GetUserDetailUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(token: String, id: Int): UserDetail =
        repository.getUserDetail(token, id)
}
