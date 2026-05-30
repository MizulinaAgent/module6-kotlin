package com.example

import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.testing.*
import kotlin.test.*

class ServerTest {

    @Test
    fun `login with invalid credentials returns 401`() = testApplication {
        application { module() }
        val response = client.post("/auth/login") {
            contentType(ContentType.Application.Json)
            setBody("""{"username":"wrong","password":"wrong"}""")
        }
        assertEquals(HttpStatusCode.Unauthorized, response.status)
    }

    @Test
    fun `prizes endpoint without token returns 401`() = testApplication {
        application { module() }
        val response = client.get("/prizes")
        assertEquals(HttpStatusCode.Unauthorized, response.status)
    }
}
