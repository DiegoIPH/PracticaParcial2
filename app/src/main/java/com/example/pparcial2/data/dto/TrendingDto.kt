package com.example.pparcial2.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class TrendingDto(
    val page: Int,
    val results: List<MovieDto> // Aquí se amarra con el molde de arriba
)