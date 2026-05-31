package com.example.pparcial2.screens.MainScreen

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pparcial2.data.repository.ApiRepository
import com.example.pparcial2.domain.Repository
import com.example.pparcial2.domain.TopRatedModel
import kotlinx.coroutines.launch

class MoviesViewModel(
    private val repository: Repository = ApiRepository()
) : ViewModel() {

    private val _moviesState = mutableStateOf<List<TopRatedModel>>(emptyList())
    val moviesState: State<List<TopRatedModel>> = _moviesState

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    init {
        fetchMovies()
    }

    fun fetchMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            repository.getTrendingMovies()
                .onSuccess { lista ->
                    _moviesState.value = lista
                    _isLoading.value = false
                }
                .onFailure { error ->
                    _errorMessage.value = "Error: ${error.localizedMessage}"
                    _isLoading.value = false
                }
        }
    }
}