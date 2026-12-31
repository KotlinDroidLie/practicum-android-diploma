package ru.practicum.android.diploma.core.data.network

import retrofit2.http.GET
import retrofit2.http.QueryMap

interface DiplomaApi {
    @GET("vacancies")
    suspend fun searchVacancies(
        @QueryMap options: Map<String, String>
    ): VacanciesResponse
}
