package ru.practicum.android.diploma.search.domain.model

import androidx.compose.runtime.Immutable
import ru.practicum.android.diploma.core.domain.model.Vacancy

@Immutable
data class VacancySearchResult(
    val totalCount: Int,
    val pagesCount: Int,
    val currentPage: Int,
    val items: List<Vacancy>
)
