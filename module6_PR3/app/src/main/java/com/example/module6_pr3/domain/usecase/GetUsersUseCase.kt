package com.example.module6_pr3.domain.usecase

import com.example.module6_pr3.domain.entity.User
import com.example.module6_pr3.domain.repository.UserRepository

class GetUsersUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(token: String): List<User> =
        repository.getUsers(token)
}
