package com.example.pparcial2.data.repository

import com.example.pparcial2.data.dto.TrendingDto
import com.example.pparcial2.data.mapper.toModel
import com.example.pparcial2.data.remote.KtorClient
import com.example.pparcial2.domain.Repository
import com.example.pparcial2.domain.TopRatedModel
import io.ktor.client.call.body
import io.ktor.client.request.get

class ApiRepository : Repository {

    override suspend fun getTrendingMovies(): Result<List<TopRatedModel>> {
        return try {
            // Mandamos a llamar la URL completa directa de la documentación
            val response: TrendingDto = KtorClient.client.get(
                "https://api.themoviedb.org/3/tv/popular"
            ).body()

            // Mapeamos los DTOs a modelos legibles para la UI
            val modelList = response.results.map { movieDto -> movieDto.toModel() }

            Result.success(modelList)
        } catch (e: Exception) {
            // Si falla el internet en el examen, esto evita que la app crashee
            Result.failure(e)
        }
    }
}