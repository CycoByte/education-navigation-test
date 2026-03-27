package com.akelius.university.mobile.navigationtest.platform

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.akelius.university.mobile.core.domain.LearningPlatform
import com.akelius.university.mobile.core.ui.MainContentHolder
import com.akelius.university.mobile.navigationtest.ui.theme.NavigationTestTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlatformSelectView(
    onPlatformSelected: (LearningPlatform) -> Unit
) {
    MainContentHolder(
        topBar = {
            TopAppBar(
                title = {
                    Text("Select platform")
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LearningPlatform.entries.forEach { platform ->
                SelectablePlatform(
                    platform = platform,
                    onClicked = {
                        onPlatformSelected(platform)
                    }
                )
            }
        }
    }
}

@Composable
private fun SelectablePlatform(
    platform: LearningPlatform,
    onClicked: () -> Unit
) {
    Surface(
        modifier = Modifier
            .widthIn(min = 260.dp),
        onClick = onClicked
    ) {
        Text(
            text = platform.name
        )
    }
}

@Preview
@Composable
private fun PlatformSelectPreview() {
    NavigationTestTheme {
        PlatformSelectView() {
            //
        }
    }
}