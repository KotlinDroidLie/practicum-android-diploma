package ru.practicum.android.diploma.core.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class VacancySalary(
    val from: Int? = null,
    val to: Int? = null,
    val currency: Currency? = null,
)
