package ru.practicum.android.diploma.core.data.network

interface NetworkClient {
    suspend fun searchVacancies(options: Map<String, String>): Response
}
