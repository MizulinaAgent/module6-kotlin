package com.example.data.database

import com.example.security.PasswordHasher
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {

    fun init() {
        val config = HikariConfig().apply {
            jdbcUrl = "jdbc:postgresql://ep-hidden-fog-abar4b5z.eu-west-2.aws.neon.tech/neondb?sslmode=require"
            driverClassName = "org.postgresql.Driver"
            username = "neondb_owner"
            password = "npg_7VblWfhtKr1j"
            maximumPoolSize = 5
            minimumIdle = 1
            idleTimeout = 300000
            maxLifetime = 1800000
            connectionTimeout = 30000
        }
        Database.connect(HikariDataSource(config))

        transaction {
            SchemaUtils.create(UserTable, PrizeTable, LaureateTable, UserPrizeTable)
            if (UserTable.selectAll().count() == 0L) seedUsers()
            if (PrizeTable.selectAll().count() == 0L) seedPrizes()
        }
    }

    private fun seedUsers() {
        UserTable.insert {
            it[username] = "admin"
            it[passwordHash] = PasswordHasher.hash("password")
            it[role] = "admin"
        }
        UserTable.insert {
            it[username] = "user"
            it[passwordHash] = PasswordHasher.hash("1234")
            it[role] = "user"
        }
    }

    private fun seedPrizes() {
        // 2024
        insertPrize(2024, "physics", "The Nobel Prize in Physics",
            "for foundational discoveries and inventions that enable machine learning with artificial neural networks", listOf(
                Triple("John J. Hopfield", "1/2", "for foundational discoveries and inventions that enable machine learning with artificial neural networks"),
                Triple("Geoffrey E. Hinton", "1/2", "for foundational discoveries and inventions that enable machine learning with artificial neural networks")
            ))
        insertPrize(2024, "chemistry", "The Nobel Prize in Chemistry",
            "for computational protein design and protein structure prediction", listOf(
                Triple("David Baker", "1/2", "for computational protein design"),
                Triple("Demis Hassabis", "1/4", "for protein structure prediction"),
                Triple("John M. Jumper", "1/4", "for protein structure prediction")
            ))
        insertPrize(2024, "medicine", "The Nobel Prize in Physiology or Medicine",
            "for the discovery of microRNA and its role in post-transcriptional gene regulation", listOf(
                Triple("Victor Ambros", "1/2", "for the discovery of microRNA and its role in post-transcriptional gene regulation"),
                Triple("Gary Ruvkun", "1/2", "for the discovery of microRNA and its role in post-transcriptional gene regulation")
            ))
        insertPrize(2024, "literature", "The Nobel Prize in Literature",
            "for her intense poetic prose that confronts historical traumas and exposes the fragility of human life", listOf(
                Triple("Han Kang", "1/1", "for her intense poetic prose that confronts historical traumas and exposes the fragility of human life")
            ))
        insertPrize(2024, "peace", "The Nobel Peace Prize",
            "for its efforts to achieve a world free of nuclear weapons", listOf(
                Triple("Nihon Hidankyo", "1/1", "for its efforts to achieve a world free of nuclear weapons and for demonstrating through witness testimony that nuclear weapons must never be used again")
            ))
        insertPrize(2024, "economics", "The Sveriges Riksbank Prize in Economic Sciences",
            "for studies of how institutions are formed and affect prosperity", listOf(
                Triple("Daron Acemoglu", "1/3", "for studies of how institutions are formed and affect prosperity"),
                Triple("Simon Johnson", "1/3", "for studies of how institutions are formed and affect prosperity"),
                Triple("James A. Robinson", "1/3", "for studies of how institutions are formed and affect prosperity")
            ))

        // 2023
        insertPrize(2023, "physics", "The Nobel Prize in Physics",
            "for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter", listOf(
                Triple("Pierre Agostini", "1/3", "for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter"),
                Triple("Ferenc Krausz", "1/3", "for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter"),
                Triple("Anne L'Huillier", "1/3", "for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter")
            ))
        insertPrize(2023, "chemistry", "The Nobel Prize in Chemistry",
            "for the discovery and synthesis of quantum dots", listOf(
                Triple("Moungi G. Bawendi", "1/3", "for the discovery and synthesis of quantum dots"),
                Triple("Louis E. Brus", "1/3", "for the discovery and synthesis of quantum dots"),
                Triple("Alexei I. Ekimov", "1/3", "for the discovery and synthesis of quantum dots")
            ))
        insertPrize(2023, "medicine", "The Nobel Prize in Physiology or Medicine",
            "for discoveries concerning nucleoside base modifications that enabled the development of effective mRNA vaccines against COVID-19", listOf(
                Triple("Katalin Karikó", "1/2", "for discoveries concerning nucleoside base modifications that enabled the development of effective mRNA vaccines against COVID-19"),
                Triple("Drew Weissman", "1/2", "for discoveries concerning nucleoside base modifications that enabled the development of effective mRNA vaccines against COVID-19")
            ))
        insertPrize(2023, "literature", "The Nobel Prize in Literature",
            "for his innovative plays and prose which give voice to the unsayable", listOf(
                Triple("Jon Fosse", "1/1", "for his innovative plays and prose which give voice to the unsayable")
            ))
        insertPrize(2023, "peace", "The Nobel Peace Prize",
            "for her fight against the oppression of women in Iran", listOf(
                Triple("Narges Mohammadi", "1/1", "for her fight against the oppression of women in Iran and her efforts to promote human rights and freedom for all")
            ))
        insertPrize(2023, "economics", "The Sveriges Riksbank Prize in Economic Sciences",
            "for having advanced our understanding of women's labour market outcomes", listOf(
                Triple("Claudia Goldin", "1/1", "for having advanced our understanding of women's labour market outcomes")
            ))

        // 2022
        insertPrize(2022, "physics", "The Nobel Prize in Physics",
            "for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science", listOf(
                Triple("Alain Aspect", "1/3", "for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science"),
                Triple("John F. Clauser", "1/3", "for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science"),
                Triple("Anton Zeilinger", "1/3", "for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science")
            ))
        insertPrize(2022, "chemistry", "The Nobel Prize in Chemistry",
            "for the development of click chemistry and bioorthogonal chemistry", listOf(
                Triple("Carolyn R. Bertozzi", "1/3", "for the development of click chemistry and bioorthogonal chemistry"),
                Triple("Morten Meldal", "1/3", "for the development of click chemistry and bioorthogonal chemistry"),
                Triple("K. Barry Sharpless", "1/3", "for the development of click chemistry and bioorthogonal chemistry")
            ))
        insertPrize(2022, "medicine", "The Nobel Prize in Physiology or Medicine",
            "for his discoveries concerning the genomes of extinct hominins and human evolution", listOf(
                Triple("Svante Pääbo", "1/1", "for his discoveries concerning the genomes of extinct hominins and human evolution")
            ))
        insertPrize(2022, "literature", "The Nobel Prize in Literature",
            "for the courage and clinical acuity with which she uncovers the roots, estrangements and collective restraints of personal memory", listOf(
                Triple("Annie Ernaux", "1/1", "for the courage and clinical acuity with which she uncovers the roots, estrangements and collective restraints of personal memory")
            ))
        insertPrize(2022, "peace", "The Nobel Peace Prize",
            "for their outstanding effort to document human rights violations", listOf(
                Triple("Ales Bialiatski", "1/3", "for their outstanding effort to document human rights violations"),
                Triple("Memorial", "1/3", "for their outstanding effort to document human rights violations"),
                Triple("Center for Civil Liberties", "1/3", "for their outstanding effort to document human rights violations")
            ))
        insertPrize(2022, "economics", "The Sveriges Riksbank Prize in Economic Sciences",
            "for research on banks and financial crises", listOf(
                Triple("Ben S. Bernanke", "1/3", "for research on banks and financial crises"),
                Triple("Douglas W. Diamond", "1/3", "for research on banks and financial crises"),
                Triple("Philip H. Dybvig", "1/3", "for research on banks and financial crises")
            ))
    }

    private fun insertPrize(
        year: Int, category: String, fullName: String,
        motivation: String, laureates: List<Triple<String, String, String>>
    ) {
        val prizeId = PrizeTable.insert {
            it[awardYear] = year
            it[PrizeTable.category] = category
            it[categoryFullName] = fullName
            it[PrizeTable.motivation] = motivation
            it[detailLink] = ""
        }[PrizeTable.id].value

        laureates.forEach { (name, portion, mot) ->
            LaureateTable.insert {
                it[LaureateTable.prizeId] = prizeId
                it[LaureateTable.fullName] = name
                it[LaureateTable.portion] = portion
                it[LaureateTable.motivation] = mot
                it[portraitUrl] = ""
            }
        }
    }
}
