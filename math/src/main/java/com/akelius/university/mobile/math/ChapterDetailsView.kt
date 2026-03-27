package com.akelius.university.mobile.math

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun ChapterDetailsView(
    chapterId: Long,
    onOpenCKW: () -> Unit
) {
    MainContentHolder(
        topBar = {
            AppTopBar("chapter details")
        }
    ) {
        Column(

        ) {
            Text("Selected chapter $chapterId")

            Button(
                onClick = onOpenCKW
            ) {
                Text("open CKW")
            }
        }
    }
}