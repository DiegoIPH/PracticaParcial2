package com.example.pparcial2.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDto(
    val id: Int, // 👈 Cambiado a opcional para películas
    @SerialName("name") val name: String? = null, // 👈 Agregado para series de TMDB
    @SerialName("overview") val overview: String, // Transforma 'overview' del JSON a nuestra variable
    @SerialName("poster_path") val posterPath: String?, // Puede ser null si la película no tiene foto
    @SerialName("vote_average") val voteAverage: Double,
    @SerialName("original_language") val originalLanguage: String
)