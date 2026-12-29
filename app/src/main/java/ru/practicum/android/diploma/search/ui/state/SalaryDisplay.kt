package ru.practicum.android.diploma.search.ui.state

import androidx.annotation.StringRes

data class SalaryDisplay(
    val from: String?,
    val to: String?,
    @StringRes val currencySymbol: Int
)
