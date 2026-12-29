package ru.practicum.android.diploma.util

import android.content.Context
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.core.domain.model.VacancySalary
import java.util.Locale

fun VacancySalary.toDisplayString(context: Context): String {
    val currencySymbol = getCurrencySymbol(context, currency)
    val toFormatted = to?.formatNumber()
    val fromFormatted = from?.formatNumber()

    return when {
        toFormatted != null && fromFormatted != null -> context.getString(
            R.string.salary_from_to,
            toFormatted,
            fromFormatted,
            currencySymbol
        )
        toFormatted != null -> context.getString(R.string.salary_to, toFormatted, currencySymbol)
        fromFormatted != null -> context.getString(R.string.salary_from, fromFormatted, currencySymbol)
        else -> context.getString(R.string.salary_not_specified)
    }
}

fun getCurrencySymbol(context: Context, currency: String?): String {
    return when (currency?.uppercase()) {
        "RUR", "RUB" -> context.getString(R.string.currency_rub)
        "BYR", "BYN" -> context.getString(R.string.currency_byn)
        "USD" -> context.getString(R.string.currency_usd)
        "EUR" -> context.getString(R.string.currency_eur)
        "KZT" -> context.getString(R.string.currency_kzt)
        "UAH" -> context.getString(R.string.currency_uah)
        "AZN" -> context.getString(R.string.currency_azn)
        "UZS" -> context.getString(R.string.currency_uzs)
        "GEL" -> context.getString(R.string.currency_gel)
        "KGT" -> context.getString(R.string.currency_kgt)
        else -> context.getString(R.string.currency_unknown)
    }
}

private fun Int.formatNumber(): String {
    return String.format(Locale.US, "%,d", this).replace(",", " ")
}
