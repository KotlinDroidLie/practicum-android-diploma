package ru.practicum.android.diploma.core.ui.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private const val PlaceholderTextPadding = 16

@Composable
fun StatePlaceholder(
    modifier: Modifier = Modifier,
    @DrawableRes placeholderRes: Int,
    @StringRes stringRes: Int? = null
){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            contentDescription = stringRes?.let { stringResource(it) },
            painter = painterResource(placeholderRes)
        )
        stringRes?.let {
            Spacer(modifier = Modifier.height(PlaceholderTextPadding.dp))
            Text(
                text = stringResource(it),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}
