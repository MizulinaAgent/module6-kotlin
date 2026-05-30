package com.example.module6_pr3.data.repository

import com.example.module6_pr3.data.mapper.toUser
import com.example.module6_pr3.data.mapper.toUserDetail
import com.example.module6_pr3.data.remote.UserApiService
import com.example.module6_pr3.domain.entity.User
import com.example.module6_pr3.domain.entity.UserDetail
import com.example.module6_pr3.domain.repository.UserRepository

class UserRepositoryImpl(
    private val apiService: UserApiService
) : UserRepository {

    override suspend fun getUsers(token: String): List<User> {
        return apiService.getUsers(token).users.map { it.toUser() }
    }

    override suspend fun getUserDetail(token: String, id: Int): UserDetail {
        return apiService.getUserDetail(token, id).toUserDetail()
    }
}
