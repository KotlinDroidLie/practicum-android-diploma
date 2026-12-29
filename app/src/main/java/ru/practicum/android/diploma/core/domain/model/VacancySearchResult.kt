package ru.practicum.android.diploma.core.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class VacancySearchResult(
    val totalCount: Int,
    val pagesCount: Int,
    val currentPage: Int,
    val items: List<Vacancy>
)
