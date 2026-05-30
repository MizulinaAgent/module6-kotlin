package com.example.routing

import com.example.domain.repository.PrizeRepository
import com.example.models.dto.toResponse
import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.prizesRoutes(prizeRepository: PrizeRepository) {
    get("/prizes") {
        call.respond(HttpStatusCode.OK, prizeRepository.getAll().map { it.toResponse() })
    }
}
