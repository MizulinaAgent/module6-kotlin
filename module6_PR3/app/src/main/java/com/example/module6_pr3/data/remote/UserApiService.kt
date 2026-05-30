package com.example.module6_pr3.data.remote

import com.example.module6_pr3.data.remote.dto.UserDto
import com.example.module6_pr3.data.remote.dto.UsersResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders

class UserApiService(private val client: HttpClient) {

    companion object {
        private const val BASE_URL = "https://dummyjson.com"
    }

    suspend fun getUsers(token: String): UsersResponseDto {
        return client.get("$BASE_URL/users") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.body()
    }

    suspend fun getUserDetail(token: String, id: Int): UserDto {
        return client.get("$BASE_URL/users/$id") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.body()
    }
}
