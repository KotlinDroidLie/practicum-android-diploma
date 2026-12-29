package ru.practicum.android.diploma.core.data.network.dto

data class VacancyCardDto(
    val id: String,
    val name: String,
    val company: String? = null,
    val city: String? = null,
    val salary: VacancyCardSalaryDto? = null,
    val logo: String? = null
)
