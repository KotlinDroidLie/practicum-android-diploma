package ru.practicum.android.diploma.search.data.mapper

import ru.practicum.android.diploma.core.data.network.mapper.toDomain
import ru.practicum.android.diploma.search.data.dto.VacancyResponseDto
import ru.practicum.android.diploma.search.domain.model.VacancySearchResult

fun VacancyResponseDto.toDomain(): VacancySearchResult {
    return VacancySearchResult(
        totalCount = found,
        pagesCount = pages,
        currentPage = page,
        items = items.map { it.toDomain() }
    )
}
