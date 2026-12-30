package ru.practicum.android.diploma.core.data.network.mapper

import ru.practicum.android.diploma.core.data.network.dto.VacancySalaryDto
import ru.practicum.android.diploma.core.domain.model.Currency
import ru.practicum.android.diploma.core.domain.model.VacancySalary

fun VacancySalaryDto.toDomain(): VacancySalary {
    return VacancySalary(
        from = from,
        to = to,
        currency = Currency.fromCode(currency)
    )
}
