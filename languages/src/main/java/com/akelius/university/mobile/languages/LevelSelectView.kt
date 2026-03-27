package com.akelius.university.mobile.languages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun LevelSelectView(
    onLevelSelected: () -> Unit
) {
    MainContentHolder(
        topBar = {
            AppTopBar("Level select")
        }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("This is languages level select")
            Button(
                onClick = onLevelSelected
            ) {
                Text("Click to navigate next")
            }
        }
    }
}