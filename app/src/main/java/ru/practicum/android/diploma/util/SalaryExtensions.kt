package ru.practicum.android.diploma.util

import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.core.domain.model.VacancySalary
import ru.practicum.android.diploma.search.ui.state.SalaryDisplay
import java.util.Locale

fun VacancySalary.toDisplay(): SalaryDisplay {
    val fromFormatted = from?.formatNumber()
    val toFormatted = to?.formatNumber()

    return SalaryDisplay(
        from = fromFormatted,
        to = toFormatted,
        currencySymbol = getCurrencySymbol(currency)
    )
}

private fun getCurrencySymbol(currency: String?): Int {
    return when (currency?.uppercase()) {
        "RUR", "RUB" -> R.string.currency_rub
        "BYR", "BYN" -> R.string.currency_byn
        "USD" -> R.string.currency_usd
        "EUR" -> R.string.currency_eur
        "KZT" -> R.string.currency_kzt
        "UAH" -> R.string.currency_uah
        "AZN" -> R.string.currency_azn
        "UZS" -> R.string.currency_uzs
        "GEL" -> R.string.currency_gel
        "KGT" -> R.string.currency_kgt
        else -> R.string.currency_unknown
    }
}

private fun Int.formatNumber(): String {
    return String.format(Locale.US, "%,d", this).replace(",", " ")
}
