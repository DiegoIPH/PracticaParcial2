package com.example.pparcial2.domain

//Aquí van las variables que voy a usar para la aplicación
data class TopRatedModel(
    val id: Int,
    val name: String,
    val description: String,
    val imageUrl: String,
    val rating: Double,
    val language: String
)