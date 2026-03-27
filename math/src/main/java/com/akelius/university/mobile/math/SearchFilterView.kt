package com.akelius.university.mobile.math

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.akelius.university.mobile.core.ui.AppTopBar
import com.akelius.university.mobile.core.ui.MainContentHolder

@Composable
fun SearchFilterView() {
    MainContentHolder(
        topBar = {
            AppTopBar("filter")
        }
    ) {
        Text("This is filter view")
    }
}