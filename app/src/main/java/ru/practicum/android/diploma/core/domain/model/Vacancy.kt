package ru.practicum.android.diploma.core.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class Vacancy(
    val id: String,
    val name: String,
    val company: String? = null,
    val city: String? = null,
    val salary: VacancySalary? = null,
    val logoUrl: String? = null
)
