package ru.practicum.android.diploma.core.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.practicum.android.diploma.core.data.network.dto.VacancyDto

@Serializable
data class VacanciesResponse(
    @SerialName("found") val found: Int? = null,
    @SerialName("pages") val pages: Int? = null,
    @SerialName("page") val page: Int? = null,
    @SerialName("items") val items: List<VacancyDto>? = null
) : Response()
