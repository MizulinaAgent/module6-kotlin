package com.example.routing

import com.example.domain.repository.PrizeRepository
import com.example.domain.repository.UserRepository
import com.example.models.dto.UserResponse
import com.example.models.dto.toResponse
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes(userRepository: UserRepository, prizeRepository: PrizeRepository) {
    authenticate {
        get("/users/me") {
            val username = call.principal<JWTPrincipal>()?.payload?.getClaim("username")?.asString()
                ?: return@get call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Unauthorized"))
            val user = userRepository.findByUsername(username)
                ?: return@get call.respond(HttpStatusCode.NotFound, mapOf("error" to "User not found"))
            call.respond(UserResponse(user.id, user.username, user.role))
        }

        get("/users/me/prizes") {
            val username = call.principal<JWTPrincipal>()?.payload?.getClaim("username")?.asString()
                ?: return@get call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Unauthorized"))
            val user = userRepository.findByUsername(username)
                ?: return@get call.respond(HttpStatusCode.NotFound, mapOf("error" to "User not found"))
            call.respond(prizeRepository.getUserPrizes(user.id).map { it.toResponse() })
        }

        post("/users/me/prizes/{prizeId}") {
            val username = call.principal<JWTPrincipal>()?.payload?.getClaim("username")?.asString()
                ?: return@post call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Unauthorized"))
            val user = userRepository.findByUsername(username)
                ?: return@post call.respond(HttpStatusCode.NotFound, mapOf("error" to "User not found"))
            val prizeId = call.parameters["prizeId"]?.toIntOrNull()
                ?: return@post call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid prizeId"))
            val added = prizeRepository.addUserPrize(user.id, prizeId)
            if (added) call.respond(HttpStatusCode.Created, mapOf("message" to "Prize added to favorites"))
            else call.respond(HttpStatusCode.Conflict, mapOf("error" to "Prize already in favorites or not found"))
        }

        delete("/users/me/prizes/{prizeId}") {
            val username = call.principal<JWTPrincipal>()?.payload?.getClaim("username")?.asString()
                ?: return@delete call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Unauthorized"))
            val user = userRepository.findByUsername(username)
                ?: return@delete call.respond(HttpStatusCode.NotFound, mapOf("error" to "User not found"))
            val prizeId = call.parameters["prizeId"]?.toIntOrNull()
                ?: return@delete call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid prizeId"))
            val removed = prizeRepository.removeUserPrize(user.id, prizeId)
            if (removed) call.respond(HttpStatusCode.OK, mapOf("message" to "Prize removed from favorites"))
            else call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not in favorites"))
        }
    }
}
