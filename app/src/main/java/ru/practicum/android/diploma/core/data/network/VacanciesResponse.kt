package ru.practicum.android.diploma.core.data.network

import com.google.gson.annotations.SerializedName
import ru.practicum.android.diploma.core.data.network.dto.VacancyDto

data class VacanciesResponse(
    @SerializedName("found") val found: Int? = null,
    @SerializedName("pages") val pages: Int? = null,
    @SerializedName("page") val page: Int? = null,
    @SerializedName("items") val items: List<VacancyDto>? = null
) : Response()
