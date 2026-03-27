package com.akelius.university.mobile.math

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun SearchView(
    onOpenFilter: () -> Unit
) {
    MainContentHolder(
        topBar = {
            AppTopBar("search")
        }
    ) {
        Column {
            Text("this is math search view")

            Button(
                onClick = onOpenFilter
            ) {
                Text("open filter")
            }
        }
    }
}