package com.example.module6_pr2.data.remote

import com.example.module6_pr2.data.remote.dto.LoginRequestDto
import com.example.module6_pr2.data.remote.dto.LoginResponseDto
import com.example.module6_pr2.data.remote.dto.PrizeDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType

class NobelPrizeApiService(private val client: HttpClient) {

    companion object {
        const val BASE_URL = "http://10.0.2.2:8080"
    }

    suspend fun login(username: String, password: String): LoginResponseDto =
        client.post("$BASE_URL/login") {
            contentType(ContentType.Application.Json)
            setBody(LoginRequestDto(username, password))
        }.body()

    suspend fun getPrizes(): List<PrizeDto> =
        client.get("$BASE_URL/prizes").body()

    suspend fun getUserFavorites(token: String): List<PrizeDto> =
        client.get("$BASE_URL/users/me/prizes") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.body()

    suspend fun addFavorite(token: String, prizeId: Int): Boolean =
        client.post("$BASE_URL/users/me/prizes/$prizeId") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.status.value in 200..299

    suspend fun removeFavorite(token: String, prizeId: Int): Boolean =
        client.delete("$BASE_URL/users/me/prizes/$prizeId") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.status.value in 200..299
}
