package ru.practicum.android.diploma.core.data.network.mapper

import ru.practicum.android.diploma.core.data.network.VacanciesResponse
import ru.practicum.android.diploma.search.domain.model.VacancySearchResult

fun VacanciesResponse.toDomain(): VacancySearchResult {
    return VacancySearchResult(
        totalCount = found ?: 0,
        pagesCount = pages ?: 0,
        currentPage = page ?: 0,
        items = items?.map { it.toDomain() } ?: emptyList()
    )
}
