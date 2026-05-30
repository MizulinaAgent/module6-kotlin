package com.example

import com.example.domain.repository.PrizeRepository
import com.example.domain.repository.UserRepository
import com.example.routing.authRoutes
import com.example.routing.prizesRoutes
import com.example.routing.userRoutes
import io.ktor.server.application.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.routing.*
import org.slf4j.event.Level

fun Application.configureRouting(
    userRepository: UserRepository,
    prizeRepository: PrizeRepository
) {
    install(CallLogging) {
        level = Level.INFO
    }
    routing {
        authRoutes(userRepository)
        prizesRoutes(prizeRepository)
        userRoutes(userRepository, prizeRepository)
    }
}
