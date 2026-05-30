package com.example.module6_pr3.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UsersResponseDto(
    @SerialName("users") val users: List<UserDto> = emptyList(),
    @SerialName("total") val total: Int = 0,
    @SerialName("skip") val skip: Int = 0,
    @SerialName("limit") val limit: Int = 0
)

@Serializable
data class UserDto(
    @SerialName("id") val id: Int = 0,
    @SerialName("firstName") val firstName: String = "",
    @SerialName("lastName") val lastName: String = "",
    @SerialName("maidenName") val maidenName: String = "",
    @SerialName("age") val age: Int = 0,
    @SerialName("gender") val gender: String = "",
    @SerialName("email") val email: String = "",
    @SerialName("phone") val phone: String = "",
    @SerialName("username") val username: String = "",
    @SerialName("image") val image: String = "",
    @SerialName("address") val address: AddressDto? = null
)

@Serializable
data class AddressDto(
    @SerialName("address") val street: String = "",
    @SerialName("city") val city: String = "",
    @SerialName("state") val state: String = "",
    @SerialName("country") val country: String = ""
)
