package com.example.module6_pr3.data.remote

import com.example.module6_pr3.data.remote.dto.LoginRequestDto
import com.example.module6_pr3.data.remote.dto.LoginResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApiService(private val client: HttpClient) {

    companion object {
        private const val BASE_URL = "https://dummyjson.com"
    }

    suspend fun login(username: String, password: String): LoginResponseDto {
        return client.post("$BASE_URL/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(LoginRequestDto(username = username, password = password))
        }.body()
    }
}
