package ru.practicum.android.diploma.core.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class Vacancy(
    val id: String,
    val name: String,
    val company: String?,
    val city: String?,
    val salary: VacancySalary,
    val logoUrl: String? = null
)
