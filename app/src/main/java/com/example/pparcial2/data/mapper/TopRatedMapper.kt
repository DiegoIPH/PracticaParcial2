package com.example.pparcial2.data.mapper

import com.example.pparcial2.data.dto.MovieDto
import com.example.pparcial2.domain.TopRatedModel

fun MovieDto.toModel(): TopRatedModel {
    return TopRatedModel(
        id = this.id,
        // 👈 Si 'title' es nulo (es una serie), toma 'name'. Si no, usa 'title'.
        name = this.name ?: "Sin título",
        description = this.overview,
        // Construimos el link real de la imagen usando la base de servidores de TMDB
        imageUrl = "https://image.tmdb.org/t/p/w500${this.posterPath ?: ""}",
        rating = this.voteAverage,
        language = this.originalLanguage
    )
}