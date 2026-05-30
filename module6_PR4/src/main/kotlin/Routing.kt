package com.example

import com.example.data.repository.NobelPrizeRepository
import com.example.routing.authRoutes
import com.example.routing.prizesRoutes
import io.ktor.server.application.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.routing.*
import org.slf4j.event.Level

fun Application.configureRouting() {
    install(CallLogging) {
        level = Level.INFO
    }
    val repository = NobelPrizeRepository()
    routing {
        authRoutes()
        prizesRoutes(repository)
    }
}
