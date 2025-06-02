package com.gusto.lunchmenu.ui

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

@Composable
fun LunchScreen(modifier: Modifier = Modifier, viewModel: LunchViewModel) {
    val items by viewModel.lunchItems.collectAsState()

    LazyColumn {
        items(items) { item ->
            Text(text = "${item.day.displayName}: ${item.meal}")
        }
    }
}
