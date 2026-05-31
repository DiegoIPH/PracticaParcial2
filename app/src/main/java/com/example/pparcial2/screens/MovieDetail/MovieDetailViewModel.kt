package com.example.pparcial2.screens

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pparcial2.data.repository.ApiRepository
import com.example.pparcial2.domain.Repository
import com.example.pparcial2.domain.TopRatedModel
import kotlinx.coroutines.launch

class MovieDetailViewModel(
    private val repository: Repository = ApiRepository()
) : ViewModel() {

    private val _movieState = mutableStateOf<TopRatedModel?>(null)
    val movieState: State<TopRatedModel?> = _movieState

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    // Esta función busca la película correspondiente usando el ID que viene de la navegación
    fun loadMovieDetail(movieId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            repository.getTrendingMovies()
                .onSuccess { lista ->
                    // Buscamos en la lista la película que coincida con el ID
                    val encontrada = lista.find { it.id == movieId }
                    if (encontrada != null) {
                        _movieState.value = encontrada
                    } else {
                        _errorMessage.value = "No se encontró la película."
                    }
                    _isLoading.value = false
                }
                .onFailure { error ->
                    _errorMessage.value = "Error: ${error.localizedMessage}"
                    _isLoading.value = false
                }
        }
    }
}