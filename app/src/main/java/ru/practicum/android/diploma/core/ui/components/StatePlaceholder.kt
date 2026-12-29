package ru.practicum.android.diploma.core.ui.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.core.ui.theme.DiplomaTheme

private const val PlaceholderTextPadding = 16
private const val PlaceholderHeight = 223
private const val PlaceholderWidth = 328

@Composable
fun StatePlaceholder(
    modifier: Modifier = Modifier,
    @DrawableRes placeholderRes: Int,
    @StringRes stringRes: Int? = null
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(PlaceholderTextPadding.dp),
    ) {
        Image(
            modifier = Modifier.size(height = PlaceholderHeight.dp, width = PlaceholderWidth.dp),
            contentDescription = stringRes?.let { stringResource(it) },
            painter = painterResource(placeholderRes)
        )
        stringRes?.let {
            Text(
                text = stringResource(it),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun Preview() {
    DiplomaTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
        ) {
            StatePlaceholder(
                placeholderRes = R.drawable.img_no_internet,
                stringRes = R.string.text_no_internet
            )
        }
    }
}
