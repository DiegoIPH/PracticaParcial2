package com.example.pparcial2.Navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes : NavKey {
    @Serializable
    data object MoviesScreen : Routes()

    @Serializable
    data class MovieDetailScreen(val id: Int) : Routes()

    @Serializable
    data class SearchedMoviesScreen(val query: String) : Routes()
}