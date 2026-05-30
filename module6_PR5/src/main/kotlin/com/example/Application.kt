package com.example

import com.example.data.database.DatabaseFactory
import com.example.data.repository.PrizeRepositoryImpl
import com.example.data.repository.UserRepositoryImpl
import io.ktor.server.application.*

fun Application.module() {
    DatabaseFactory.init()

    val userRepository = UserRepositoryImpl()
    val prizeRepository = PrizeRepositoryImpl()

    configureSerialization()
    configureHttp()
    configureSecurity()
    configureStatusPages()
    configureRouting(userRepository, prizeRepository)
}
