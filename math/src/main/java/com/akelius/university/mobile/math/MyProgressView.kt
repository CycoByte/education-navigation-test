package com.akelius.university.mobile.math

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun MyProgressView(
    onOpenConsumerKit: () -> Unit
) {
    MainContentHolder(
        topBar = {
            AppTopBar("my progress")
        }
    ) {
        Button(
            onClick = onOpenConsumerKit
        ) {
            Text("open CKW")
        }
    }
}