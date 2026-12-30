package ru.practicum.android.diploma.core.data.network

import java.io.IOException

interface NetworkClient {
    suspend fun searchVacancies(options: Map<String, String>): Response
}

class RetrofitNetworkClient(
    private val api: DiplomaApi
) : NetworkClient {
    override suspend fun searchVacancies(options: Map<String, String>): Response {
        return try {
            api.searchVacancies(options).apply { resultCode = HTTP_OK }
        } catch (e: IOException) {
            Response().apply { resultCode = ERROR_NETWORK }
        } catch (e: Exception) {
            Response().apply { resultCode = ERROR_UNKNOWN }
        }
    }

    companion object {
        const val HTTP_OK = 200
        const val ERROR_NETWORK = -1
        const val ERROR_UNKNOWN = -2
    }
}
