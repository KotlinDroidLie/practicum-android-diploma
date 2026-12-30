package ru.practicum.android.diploma.core.data.network.dto

data class VacancyDto(
    val id: String,
    val name: String,
    val company: String? = null,
    val city: String? = null,
    val salary: VacancySalaryDto? = null,
    val logo: String? = null
)
