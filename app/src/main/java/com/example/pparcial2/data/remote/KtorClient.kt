package com.example.pparcial2.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClient {
    private const val BEARER_TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI0NGRiZTA0NmUxNjQzNzhmOThkODk0Zjc4NTMzMjU3NCIsIm5iZiI6MTc3OTkxODcxMC44NjQsInN1YiI6IjZhMTc2Nzc2MjBjNmU2OTNjYjliNWEzMiIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.hbL1588eM5oRl5nZpZtLVmHEvyj0F2tuVafUrscnGcQ"

    val client = HttpClient(OkHttp) {

        // 1. Cabeceras globales: Aquí se inyecta tu Token de forma automática
        // a cualquier URL completa que le mandes desde el repositorio.
        install(DefaultRequest) {
            header("Authorization", "Bearer $BEARER_TOKEN")
            header("accept", "application/json")
        }

        // 2. Traductor de JSON: Convierte el texto de la API en tus clases DTO automáticamente.
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true // Evita que la app truene si la API manda datos que no usas
                prettyPrint = true
            })
        }
        install(Logging) {
            level = LogLevel.BODY
        }
    }
}