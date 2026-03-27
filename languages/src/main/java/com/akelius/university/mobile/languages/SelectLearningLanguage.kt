package com.akelius.university.mobile.languages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun SelectLearningLanguage(
    onSelectComplete: () -> Unit
) {

    MainContentHolder(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            AppTopBar("select language")
        }
    ) {
        Column() {
            Text(
                text = "This is languages selection - Roger"
            )
            Button(
                onClick = onSelectComplete
            ) {
                Text(
                    text = "Select"
                )
            }
        }
    }

}