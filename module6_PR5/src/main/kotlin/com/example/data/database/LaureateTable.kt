package com.example.data.database

import org.jetbrains.exposed.dao.id.IntIdTable

object LaureateTable : IntIdTable("laureates") {
    val prizeId = integer("prize_id")
    val fullName = varchar("full_name", 255)
    val portion = varchar("portion", 10).default("1")
    val motivation = text("motivation")
    val portraitUrl = varchar("portrait_url", 500).default("")
}
