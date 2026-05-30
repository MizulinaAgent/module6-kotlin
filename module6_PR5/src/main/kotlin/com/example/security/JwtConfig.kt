package com.example.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

object JwtConfig {
    const val SECRET = "nobel-prize-api-secret-key-32chars!!"
    const val ISSUER = "com.example.nobelapi"
    const val AUDIENCE = "nobel-prize-api"
    const val REALM = "Nobel Prize API"
    private const val VALIDITY_MS = 30 * 60 * 1000L

    val algorithm: Algorithm = Algorithm.HMAC256(SECRET)

    fun generateToken(username: String): String = JWT.create()
        .withIssuer(ISSUER)
        .withAudience(AUDIENCE)
        .withClaim("username", username)
        .withExpiresAt(Date(System.currentTimeMillis() + VALIDITY_MS))
        .sign(algorithm)
}
