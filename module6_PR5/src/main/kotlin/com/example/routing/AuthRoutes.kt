package com.example.routing

import com.example.domain.repository.UserRepository
import com.example.models.dto.LoginRequest
import com.example.models.dto.LoginResponse
import com.example.security.JwtConfig
import com.example.security.PasswordHasher
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.authRoutes(userRepository: UserRepository) {
    post("/login") {
        val request = call.receive<LoginRequest>()
        if (request.username.isBlank() || request.password.isBlank()) {
            call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Username and password required"))
            return@post
        }
        val user = userRepository.findByUsername(request.username)
        if (user != null && PasswordHasher.verify(request.password, user.passwordHash)) {
            call.respond(HttpStatusCode.OK, LoginResponse(JwtConfig.generateToken(user.username)))
        } else {
            call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid username or password"))
        }
    }
}
