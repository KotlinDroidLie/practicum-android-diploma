package ru.practicum.android.diploma.team.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.core.ui.theme.DiplomaTheme

private const val ScreenVerticalPadding = 19
private const val ScreenHorizontalPadding = 16

@Composable
fun TeamInfoScreen(modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier,
        topBar = {
            Text(
                modifier = Modifier.padding(
                    horizontal = ScreenHorizontalPadding.dp,
                    vertical = ScreenVerticalPadding.dp
                ),
                color = MaterialTheme.colorScheme.onBackground,
                text = stringResource(id = R.string.team_screen_title),
                style = MaterialTheme.typography.titleLarge
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = ScreenHorizontalPadding.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                color = MaterialTheme.colorScheme.onBackground,
                text = stringResource(id = R.string.team_screen_subtitle),
                style = MaterialTheme.typography.headlineLarge,
            )
            Spacer(modifier = Modifier.height(32.dp))
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                    color = MaterialTheme.colorScheme.onBackground,
                    text = stringResource(id = R.string.text_first_student),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    color = MaterialTheme.colorScheme.onBackground,
                    text = stringResource(id = R.string.text_second_student),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    color = MaterialTheme.colorScheme.onBackground,
                    text = stringResource(id = R.string.text_third_student),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
@PreviewLightDark
fun TeamInfoScreenPreview() {
    DiplomaTheme {
        TeamInfoScreen()
    }
}
