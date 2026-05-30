package com.example.module6_pr3.data.mapper

import com.example.module6_pr3.data.remote.dto.UserDto
import com.example.module6_pr3.domain.entity.User
import com.example.module6_pr3.domain.entity.UserDetail

fun UserDto.toUser() = User(
    id = id,
    firstName = firstName,
    lastName = lastName,
    username = username,
    email = email,
    image = image
)

fun UserDto.toUserDetail() = UserDetail(
    id = id,
    firstName = firstName,
    lastName = lastName,
    username = username,
    email = email,
    phone = phone,
    age = age,
    gender = gender,
    image = image,
    address = address?.let { "${it.street}, ${it.city}, ${it.country}" } ?: ""
)
