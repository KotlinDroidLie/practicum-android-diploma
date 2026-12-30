package ru.practicum.android.diploma.util

import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.core.domain.model.Currency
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

private fun getCurrencySymbol(currency: Currency?): Int {
    return when (currency) {
        Currency.RUB, Currency.RUR -> R.string.currency_rub
        Currency.USD -> R.string.currency_usd
        Currency.EUR -> R.string.currency_eur
        Currency.KZT -> R.string.currency_kzt
        Currency.UAH -> R.string.currency_uah
        Currency.AZN -> R.string.currency_azn
        Currency.UZS -> R.string.currency_uzs
        Currency.GEL -> R.string.currency_gel
        Currency.KGT -> R.string.currency_kgt
        Currency.BYR, Currency.BYN -> R.string.currency_byn
        null -> R.string.currency_unknown
    }
}

private fun Int.formatNumber(): String {
    return String.format(Locale.US, "%,d", this).replace(",", " ")
}
