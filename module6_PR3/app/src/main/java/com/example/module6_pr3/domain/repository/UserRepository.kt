package com.example.module6_pr3.domain.repository

import com.example.module6_pr3.domain.entity.User
import com.example.module6_pr3.domain.entity.UserDetail

interface UserRepository {
    suspend fun getUsers(token: String): List<User>
    suspend fun getUserDetail(token: String, id: Int): UserDetail
}
