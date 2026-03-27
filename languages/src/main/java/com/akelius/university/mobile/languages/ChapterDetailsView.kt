package com.akelius.university.mobile.languages

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun ChapterDetailsView(
    openCKW: () -> Unit
) {
    MainContentHolder(
        topBar = {
            AppTopBar("chapter")
        }
    ) {
        Column {
            Text("This is chapter learning methods")

            Button(onClick = openCKW) {
                Text("Demo launch CKW")
            }
        }
    }
}