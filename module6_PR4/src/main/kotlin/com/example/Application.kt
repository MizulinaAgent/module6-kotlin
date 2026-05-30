package com.example

import io.ktor.server.application.*

fun Application.module() {
    configureSerialization()
    configureSecurity()
    configureRouting()
}
