package ru.practicum.android.diploma.search.data.dto

import ru.practicum.android.diploma.core.data.network.dto.VacancyDto

data class VacancySearchResultDto(
    val found: Int,
    val pages: Int,
    val page: Int,
    val items: List<VacancyDto>
)
