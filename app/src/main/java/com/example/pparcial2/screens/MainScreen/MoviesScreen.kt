package com.example.pparcial2.screens.MainScreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pparcial2.Components.MovieCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoviesScreen(
    navigateToMovieDetailScreen: (Int) -> Unit,
    onSearchClick: (String) -> Unit, // 👈 Calcado de tu proyecto de restaurantes
    viewModel: MoviesViewModel = viewModel()
) {
    val movies = viewModel.moviesState.value
    val isLoading = viewModel.isLoading.value
    val error = viewModel.errorMessage.value

    // Estado local para el texto escrito en la barra, persistente ante rotaciones
    var search by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .fillMaxWidth()
            ) {
                // Título superior elegante
                Text(
                    text = "Películas en Tendencia",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 4.dp)
                )

                // 🔍 Tu barra de búsqueda exacta del proyecto anterior
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Buscar película...") },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    if (search.isNotBlank()) {
                                        onSearchClick(search) // Dispara el evento de búsqueda
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Buscar",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        },
                        singleLine = true
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            } else if (error != null) {
                Text(text = error, color = MaterialTheme.colorScheme.error)
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp, start = 16.dp, end = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(movies) { movie ->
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