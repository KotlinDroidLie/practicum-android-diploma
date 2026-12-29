package ru.practicum.android.diploma.util

import android.content.Context
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.core.domain.model.VacancySalary
import java.util.Locale

fun VacancySalary.toDisplayString(context: Context): String {
    val currencySymbol = getCurrencySymbol(context, currency)
    val fromFormatted = from?.formatNumber()
    val toFormatted = to?.formatNumber()

    return when {
        toFormatted != null && fromFormatted != null -> context.getString(
            R.string.salary_from_to,
            fromFormatted,
            toFormatted,
            currencySymbol
        )
        toFormatted != null -> context.getString(R.string.salary_to, toFormatted, currencySymbol)
        fromFormatted != null -> context.getString(R.string.salary_from, fromFormatted, currencySymbol)
        else -> context.getString(R.string.salary_not_specified)
    }
}

fun getCurrencySymbol(context: Context, currency: String?): String {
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
