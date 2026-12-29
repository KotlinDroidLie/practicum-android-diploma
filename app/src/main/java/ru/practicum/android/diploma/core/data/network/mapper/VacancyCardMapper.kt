package ru.practicum.android.diploma.core.data.network.mapper

import ru.practicum.android.diploma.core.data.network.dto.VacancyCardDto
import ru.practicum.android.diploma.core.domain.model.Vacancy
import ru.practicum.android.diploma.core.domain.model.VacancySalary

fun VacancyCardDto.toDomain(): Vacancy {
    return Vacancy(
        id = id,
        name = name,
        company = company,
        city = city,
        salary = salary?.toDomain() ?: VacancySalary(),
        logoUrl = logo
    )
}
