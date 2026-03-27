package com.akelius.university.mobile.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun UserProfileView() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("This is common user profile view")
    }
}