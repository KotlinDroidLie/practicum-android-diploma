package ru.practicum.android.diploma.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.core.domain.model.Currency
import ru.practicum.android.diploma.core.domain.model.VacancySalary
import ru.practicum.android.diploma.core.ui.theme.DiplomaTheme
import ru.practicum.android.diploma.util.toDisplay

@Composable
fun VacancySalaryText(
    salary: VacancySalary?,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyLarge
) {
    if (salary == null) {
        Text(
            modifier = modifier,
            text = stringResource(R.string.salary_not_specified),
            color = MaterialTheme.colorScheme.onBackground,
            style = style
        )
        return
    }

    val display = salary.toDisplay()
    val symbol = stringResource(display.currencySymbol)
    val text = when {
        display.from != null && display.to != null ->
            stringResource(
                R.string.salary_from_to,
                display.from,
                display.to,
                symbol
            )

        display.from != null ->
            stringResource(
                R.string.salary_from,
                display.from,
                symbol
            )

        display.to != null ->
            stringResource(
                R.string.salary_to,
                display.to,
                symbol
            )

        else ->
            stringResource(
                R.string.salary_not_specified
            )
    }

    Text(
        modifier = modifier,
        text = text,
        color = MaterialTheme.colorScheme.onBackground,
        style = style
    )
}

@Composable
@PreviewLightDark
fun VacancySalaryTextPreview() {
    DiplomaTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            VacancySalaryText(
                salary = VacancySalary(from = 30_000, to = 100_000, currency = Currency.RUB)
            )
            VacancySalaryText(
                salary = VacancySalary(from = 50_000, currency = Currency.USD)
            )
            VacancySalaryText(
                salary = VacancySalary(to = 4_000, currency = Currency.GEL)
            )
            VacancySalaryText(
                salary = VacancySalary()
            )
        }
    }
}
