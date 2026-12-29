package ru.practicum.android.diploma.search.data.dto

import ru.practicum.android.diploma.core.data.network.dto.VacancyCardDto

data class VacancyResponseDto(
    val found: Int,
    val pages: Int,
    val page: Int,
    val items: List<VacancyCardDto>
)
