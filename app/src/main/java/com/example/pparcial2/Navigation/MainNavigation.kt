package com.example.pparcial2.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.pparcial2.screens.MainScreen.MoviesScreen
import com.example.pparcial2.screens.MainScreen.SearchedMoviesScreen
import com.example.pparcial2.screens.MovieDetailScreen

@Composable
fun MainNavigation() {
    // Definimos que la app arranca mostrando la lista de películas
    val backStack = rememberNavBackStack(Routes.MoviesScreen)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            // Entrada para la pantalla de la Lista
            entry<Routes.MoviesScreen> {
                MoviesScreen(
                    navigateToMovieDetailScreen = { id ->
                        // Cuando la lista avisa un clic, agregamos la ruta de detalle con su ID
                        backStack.add(Routes.MovieDetailScreen(id = id))
                    },
                    onSearchClick = { query ->
                        // Abre la pantalla de resultados enviando el texto
                        backStack.add(Routes.SearchedMoviesScreen(query = query))
                    }
                )
            }

            // Entrada para la pantalla de Detalle
            entry<Routes.MovieDetailScreen> { route ->
                MovieDetailScreen(
                    movieId = route.id,
                    navigateBack = {
                        // Quita la pantalla actual del tope para regresar a la lista
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<Routes.SearchedMoviesScreen> { route ->
                SearchedMoviesScreen(
                    query = route.query,
                    navigateBack = { backStack.removeLastOrNull() },
                    navigateToMovieDetailScreen = { id ->
                        backStack.add(Routes.MovieDetailScreen(id = id))
                    }
                )
            }
        }
    )
}