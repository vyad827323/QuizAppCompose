package com.example.quizzappcompose.presentation.util

object Constants {
    val numberAsString = listOf("10")+(1 ..56).map{it.toString()}
    val categories = listOf(
        "General Knowledge",
        "Entertainment: Books",
        "Entertainment: File",
        "Entertainment: Music",
        "Entertainment: Televisions",
        "Entertainment: Theatres",
        "Entertainment: Video Games",
        "Entertainment: Board Games",
        "Science & Nature",
        "Science: Computers",
        "Science: Mathematics",
        "Mythlogy",
        "Sports",
        "Geography",
        "History",
        "Politics",
        "Art",
        "Celebrities",
        "Animals",
        "Vehicles",
        "Entertainment: Comics,"
    )
    val categoriesMap = mapOf(
        "General Knowledge" to 9,
        "Entertainment: Books" to 10,
        "Entertainment: File" to 11,
        "Entertainment: Music" to 12,
        "Entertainment: Televisions" to 14,
        "Entertainment: Theatres" to 13,
        "Entertainment: Video Games" to 15,
        "Entertainment: Board Games" to 16,
        "Science & Nature" to 17,
        "Science: Computers" to 18,
        "Science: Mathematics" to 19,
        "Mythlogy" to 20,
        "Sports" to 21,
        "Geography" to 22,
        "History" to 23,
        "Politics" to 24,
        "Art" to 25,
        "Celebrities" to 26,
        "Animals" to 27,
        "Vehicles" to 28,
        "Entertainment: Comics" to 29,
    )

    val difficulty = listOf("Easy","Medium","Hard")
    val type = listOf("Multiple Choice","TrueORFalse")


}