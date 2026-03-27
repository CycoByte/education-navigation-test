package com.akelius.university.mobile.math

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun ChaptersListView(
    openChapter: (Long) -> Unit
) {
    MainContentHolder(
        topBar = {
            AppTopBar("chapters list")
        }
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("this is math chapter list view")
            }
            for (i in 0..5) {
                item {
                    Text(
                        modifier = Modifier
                            .padding(16.dp)
                            .clickable {
                                openChapter(i.toLong())
                            },
                        text = "chapter $i"
                    )
                }
            }
        }
    }
}