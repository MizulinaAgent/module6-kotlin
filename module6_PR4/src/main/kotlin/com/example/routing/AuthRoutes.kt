package com.example.routing

import com.example.models.dto.LoginRequest
import com.example.models.dto.LoginResponse
import com.example.security.JwtConfig
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

private val validCredentials = mapOf(
    "admin" to "password",
    "user" to "1234"
)

fun Route.authRoutes() {
    post("/auth/login") {
        val request = call.receive<LoginRequest>()
        val expectedPassword = validCredentials[request.username]
        if (expectedPassword != null && expectedPassword == request.password) {
            val token = JwtConfig.generateToken(request.username)
            call.respond(HttpStatusCode.OK, LoginResponse(token))
        } else {
            call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid username or password"))
        }
    }
}
