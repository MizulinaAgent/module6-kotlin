package com.example.data.database

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.timestamp

object UserPrizeTable : Table("user_prizes") {
    val userId = integer("user_id")
    val prizeId = integer("prize_id")
    val addedAt = timestamp("added_at")
    override val primaryKey = PrimaryKey(userId, prizeId)
}
