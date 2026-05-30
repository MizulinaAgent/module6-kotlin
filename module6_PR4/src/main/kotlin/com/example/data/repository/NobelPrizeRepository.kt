package com.example.data.repository

import com.example.domain.model.Laureate
import com.example.domain.model.NobelPrize

class NobelPrizeRepository {

    private val prizes: List<NobelPrize> = listOf(
        // 2024
        NobelPrize(2024, "physics", "The Nobel Prize in Physics", listOf(
            Laureate(1, "John J. Hopfield", "for foundational discoveries and inventions that enable machine learning with artificial neural networks"),
            Laureate(2, "Geoffrey E. Hinton", "for foundational discoveries and inventions that enable machine learning with artificial neural networks")
        )),
        NobelPrize(2024, "chemistry", "The Nobel Prize in Chemistry", listOf(
            Laureate(3, "David Baker", "for computational protein design"),
            Laureate(4, "Demis Hassabis", "for protein structure prediction"),
            Laureate(5, "John M. Jumper", "for protein structure prediction")
        )),
        NobelPrize(2024, "medicine", "The Nobel Prize in Physiology or Medicine", listOf(
            Laureate(6, "Victor Ambros", "for the discovery of microRNA and its role in post-transcriptional gene regulation"),
            Laureate(7, "Gary Ruvkun", "for the discovery of microRNA and its role in post-transcriptional gene regulation")
        )),
        NobelPrize(2024, "literature", "The Nobel Prize in Literature", listOf(
            Laureate(8, "Han Kang", "for her intense poetic prose that confronts historical traumas and exposes the fragility of human life")
        )),
        NobelPrize(2024, "peace", "The Nobel Peace Prize", listOf(
            Laureate(9, "Nihon Hidankyo", "for its efforts to achieve a world free of nuclear weapons and for demonstrating through witness testimony that nuclear weapons must never be used again")
        )),
        NobelPrize(2024, "economics", "The Sveriges Riksbank Prize in Economic Sciences", listOf(
            Laureate(10, "Daron Acemoglu", "for studies of how institutions are formed and affect prosperity"),
            Laureate(11, "Simon Johnson", "for studies of how institutions are formed and affect prosperity"),
            Laureate(12, "James A. Robinson", "for studies of how institutions are formed and affect prosperity")
        )),

        // 2023
        NobelPrize(2023, "physics", "The Nobel Prize in Physics", listOf(
            Laureate(13, "Pierre Agostini", "for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter"),
            Laureate(14, "Ferenc Krausz", "for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter"),
            Laureate(15, "Anne L'Huillier", "for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter")
        )),
        NobelPrize(2023, "chemistry", "The Nobel Prize in Chemistry", listOf(
            Laureate(16, "Moungi G. Bawendi", "for the discovery and synthesis of quantum dots"),
            Laureate(17, "Louis E. Brus", "for the discovery and synthesis of quantum dots"),
            Laureate(18, "Alexei I. Ekimov", "for the discovery and synthesis of quantum dots")
        )),
        NobelPrize(2023, "medicine", "The Nobel Prize in Physiology or Medicine", listOf(
            Laureate(19, "Katalin Karikó", "for discoveries concerning nucleoside base modifications that enabled the development of effective mRNA vaccines against COVID-19"),
            Laureate(20, "Drew Weissman", "for discoveries concerning nucleoside base modifications that enabled the development of effective mRNA vaccines against COVID-19")
        )),
        NobelPrize(2023, "literature", "The Nobel Prize in Literature", listOf(
            Laureate(21, "Jon Fosse", "for his innovative plays and prose which give voice to the unsayable")
        )),
        NobelPrize(2023, "peace", "The Nobel Peace Prize", listOf(
            Laureate(22, "Narges Mohammadi", "for her fight against the oppression of women in Iran and her efforts to promote human rights and freedom for all")
        )),
        NobelPrize(2023, "economics", "The Sveriges Riksbank Prize in Economic Sciences", listOf(
            Laureate(23, "Claudia Goldin", "for having advanced our understanding of women's labour market outcomes")
        )),

        // 2022
        NobelPrize(2022, "physics", "The Nobel Prize in Physics", listOf(
            Laureate(24, "Alain Aspect", "for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science"),
            Laureate(25, "John F. Clauser", "for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science"),
            Laureate(26, "Anton Zeilinger", "for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science")
        )),
        NobelPrize(2022, "chemistry", "The Nobel Prize in Chemistry", listOf(
            Laureate(27, "Carolyn R. Bertozzi", "for the development of click chemistry and bioorthogonal chemistry"),
            Laureate(28, "Morten Meldal", "for the development of click chemistry and bioorthogonal chemistry"),
            Laureate(29, "K. Barry Sharpless", "for the development of click chemistry and bioorthogonal chemistry")
        )),
        NobelPrize(2022, "medicine", "The Nobel Prize in Physiology or Medicine", listOf(
            Laureate(30, "Svante Pääbo", "for his discoveries concerning the genomes of extinct hominins and human evolution")
        )),
        NobelPrize(2022, "literature", "The Nobel Prize in Literature", listOf(
            Laureate(31, "Annie Ernaux", "for the courage and clinical acuity with which she uncovers the roots, estrangements and collective restraints of personal memory")
        )),
        NobelPrize(2022, "peace", "The Nobel Peace Prize", listOf(
            Laureate(32, "Ales Bialiatski", "for their outstanding effort to document human rights violations, and for representing peace and democracy in their home countries"),
            Laureate(33, "Memorial", "for their outstanding effort to document human rights violations, and for representing peace and democracy in their home countries"),
            Laureate(34, "Center for Civil Liberties", "for their outstanding effort to document human rights violations, and for representing peace and democracy in their home countries")
        )),
        NobelPrize(2022, "economics", "The Sveriges Riksbank Prize in Economic Sciences", listOf(
            Laureate(35, "Ben S. Bernanke", "for research on banks and financial crises"),
            Laureate(36, "Douglas W. Diamond", "for research on banks and financial crises"),
            Laureate(37, "Philip H. Dybvig", "for research on banks and financial crises")
        ))
    )

    fun getAll(): List<NobelPrize> = prizes

    fun getByYearAndCategory(year: Int, category: String): NobelPrize? =
        prizes.find { it.year == year && it.category.equals(category, ignoreCase = true) }
}
