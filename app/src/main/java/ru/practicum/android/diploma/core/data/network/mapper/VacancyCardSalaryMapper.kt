package ru.practicum.android.diploma.core.data.network.mapper

import ru.practicum.android.diploma.core.data.network.dto.VacancyCardSalaryDto
import ru.practicum.android.diploma.core.domain.model.VacancySalary

fun VacancyCardSalaryDto.toDomain(): VacancySalary {
    return VacancySalary(
        from = from,
        to = to,
        currency = currency
    )
}
