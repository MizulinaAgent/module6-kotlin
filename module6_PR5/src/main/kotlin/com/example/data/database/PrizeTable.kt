package com.example.data.database

import org.jetbrains.exposed.dao.id.IntIdTable

object PrizeTable : IntIdTable("prizes") {
    val awardYear = integer("award_year")
    val category = varchar("category", 100)
    val categoryFullName = varchar("category_full_name", 255)
    val motivation = text("motivation")
    val detailLink = varchar("detail_link", 500).default("")
}
