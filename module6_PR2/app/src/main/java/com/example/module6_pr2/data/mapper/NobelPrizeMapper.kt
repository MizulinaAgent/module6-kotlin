package com.example.module6_pr2.data.mapper

import com.example.module6_pr2.data.remote.dto.PrizeDto
import com.example.module6_pr2.domain.entity.LaureateDetail
import com.example.module6_pr2.domain.entity.LaureateBriefInfo
import com.example.module6_pr2.domain.entity.NobelLaureateItem

fun PrizeDto.toItem(favoriteIds: Set<Int>): NobelLaureateItem {
    val names = laureates.map { it.fullName }
    val displayName = when (names.size) {
        0 -> "Организация"
        1 -> names[0]
        2 -> "${names[0]}, ${names[1]}"
        else -> "${names[0]} и др."
    }
    return NobelLaureateItem(
        prizeId = id,
        awardYear = awardYear,
        category = category,
        categoryFullName = categoryFullName,
        fullName = displayName,
        motivation = motivation,
        isFavorite = id in favoriteIds
    )
}

fun PrizeDto.toDetail(): LaureateDetail = LaureateDetail(
    prizeId = id,
    awardYear = awardYear,
    category = category,
    categoryFullName = categoryFullName,
    motivation = motivation,
    laureates = laureates.map {
        LaureateBriefInfo(
            fullName = it.fullName,
            portion = it.portion,
            motivation = it.motivation,
            portraitUrl = it.portraitUrl
        )
    }
)
