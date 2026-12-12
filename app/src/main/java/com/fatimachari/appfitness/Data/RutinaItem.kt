package com.fatimachari.appfitness.Data

data class RutinaItem(
    val id: String = "",
    val exerciseId: String = "",
    val nom: String = "",
    val gifUrl: String = "",
    val series: Int = 3,
    val repeticions: Int = 10,
    val dies: List<String> = emptyList()
)
