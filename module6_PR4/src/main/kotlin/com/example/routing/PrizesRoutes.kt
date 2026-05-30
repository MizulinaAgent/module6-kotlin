package com.example.routing

import com.example.data.repository.NobelPrizeRepository
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.prizesRoutes(repository: NobelPrizeRepository) {
    authenticate {
        get("/prizes") {
            call.respond(repository.getAll())
        }

        get("/prizes/{year}/{category}") {
            val year = call.parameters["year"]?.toIntOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid year"))
            val category = call.parameters["category"]
                ?: return@get call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Missing category"))
            val prize = repository.getByYearAndCategory(year, category)
                ?: return@get call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found for $year/$category"))
            call.respond(prize)
        }

        get("/prizes/{year}/{category}/laureates") {
            val year = call.parameters["year"]?.toIntOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid year"))
            val category = call.parameters["category"]
                ?: return@get call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Missing category"))
            val prize = repository.getByYearAndCategory(year, category)
                ?: return@get call.respond(HttpStatusCode.NotFound, mapOf("error" to "Prize not found for $year/$category"))
            call.respond(prize.laureates)
        }
    }
}
