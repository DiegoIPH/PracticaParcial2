package com.example.pparcial2.domain

interface Repository {
    suspend fun getTrendingMovies(): Result<List<TopRatedModel>>
}