package com.example.pparcial2.screens.MainScreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pparcial2.Components.MovieCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchedMoviesScreen(
    query: String,
    navigateBack: () -> Unit,
    navigateToMovieDetailScreen: (Int) -> Unit,
    viewModel: MoviesViewModel = viewModel() // Reutilizamos tu ViewModel que ya tiene la lista cargada
) {
    val movies = viewModel.moviesState.value

    // Filtramos localmente las películas cuyo título contenga la palabra buscada (sin importar mayúsculas/minúsculas)
    val filteredMovies = movies.filter { it.name.contains(query, ignoreCase = true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resultados para: \"$query\"", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            if (filteredMovies.isEmpty()) {
                Text(
                    text = "No se encontraron películas que coincidan.",
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(filteredMovies) { movie ->
                        MovieCard(
                            movie = movie,
                            onClick = { navigateToMovieDetailScreen(movie.id) }
                        )
                    }
                }
            }
        }
    }
}