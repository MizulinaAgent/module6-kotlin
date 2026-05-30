package com.example.data.repository

import com.example.data.database.LaureateTable
import com.example.data.database.PrizeTable
import com.example.data.database.UserPrizeTable
import com.example.domain.model.Laureate
import com.example.domain.model.Prize
import com.example.domain.repository.PrizeRepository
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.time.Instant

class PrizeRepositoryImpl : PrizeRepository {

    override suspend fun getAll(): List<Prize> =
        newSuspendedTransaction {
            PrizeTable.selectAll().map { row ->
                row.toPrize(getLaureatesForPrize(row[PrizeTable.id].value))
            }
        }

    override suspend fun getById(id: Int): Prize? =
        newSuspendedTransaction {
            PrizeTable.selectAll()
                .where { PrizeTable.id eq id }
                .map { it.toPrize(getLaureatesForPrize(it[PrizeTable.id].value)) }
                .firstOrNull()
        }

    override suspend fun getUserPrizes(userId: Int): List<Prize> =
        newSuspendedTransaction {
            UserPrizeTable
                .join(PrizeTable, JoinType.INNER, UserPrizeTable.prizeId, PrizeTable.id)
                .selectAll()
                .where { UserPrizeTable.userId eq userId }
                .map { row ->
                    row.toPrize(getLaureatesForPrize(row[PrizeTable.id].value))
                }
        }

    override suspend fun addUserPrize(userId: Int, prizeId: Int): Boolean =
        newSuspendedTransaction {
            val prizeExists = PrizeTable.selectAll()
                .where { PrizeTable.id eq prizeId }.count() > 0
            if (!prizeExists) return@newSuspendedTransaction false

            val alreadyAdded = UserPrizeTable.selectAll()
                .where { (UserPrizeTable.userId eq userId) and (UserPrizeTable.prizeId eq prizeId) }
                .count() > 0
            if (alreadyAdded) return@newSuspendedTransaction false

            UserPrizeTable.insert {
                it[UserPrizeTable.userId] = userId
                it[UserPrizeTable.prizeId] = prizeId
                it[addedAt] = Instant.now()
            }
            true
        }

    override suspend fun removeUserPrize(userId: Int, prizeId: Int): Boolean =
        newSuspendedTransaction {
            val uid = userId
            val pid = prizeId
            val deleted = UserPrizeTable.deleteWhere {
                with(SqlExpressionBuilder) {
                    (UserPrizeTable.userId eq uid) and (UserPrizeTable.prizeId eq pid)
                }
            }
            deleted > 0
        }

    private fun getLaureatesForPrize(prizeId: Int): List<Laureate> =
        LaureateTable.selectAll()
            .where { LaureateTable.prizeId eq prizeId }
            .map { it.toLaureate() }

    private fun ResultRow.toPrize(laureates: List<Laureate>) = Prize(
        id = this[PrizeTable.id].value,
        awardYear = this[PrizeTable.awardYear],
        category = this[PrizeTable.category],
        categoryFullName = this[PrizeTable.categoryFullName],
        motivation = this[PrizeTable.motivation],
        detailLink = this[PrizeTable.detailLink],
        laureates = laureates
    )

    private fun ResultRow.toLaureate() = Laureate(
        id = this[LaureateTable.id].value,
        prizeId = this[LaureateTable.prizeId],
        fullName = this[LaureateTable.fullName],
        portion = this[LaureateTable.portion],
        motivation = this[LaureateTable.motivation],
        portraitUrl = this[LaureateTable.portraitUrl]
    )
}
