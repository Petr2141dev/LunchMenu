package com.gusto.lunchmenu.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gusto.lunchmenu.domain.model.LunchItem
import com.gusto.lunchmenu.domain.model.Weekday
import com.gusto.lunchmenu.domain.model.WeeklyMenu

@Composable
fun LunchScreenContainer(
    modifier: Modifier = Modifier,
    viewModel: LunchViewModel
) {
    val items by viewModel.weeklyMenu.collectAsState()

    LunchScreen(
        modifier = modifier,
        weeklyMenus = items
    )
}

@Composable
fun LunchScreen(
    weeklyMenus: List<WeeklyMenu>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        weeklyMenus.forEach { weeklyMenu ->
            item {
                Text(
                    text = "• Week ${weeklyMenu.weekNumber}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
                )
            }

            items(weeklyMenu.lunches) { lunchItem ->
                Text(
                    text = "◦ ${lunchItem.day.displayName} – ${lunchItem.meal}",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(start = 16.dp, bottom = 2.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LunchScreenPreview() {
    val sampleData = listOf(
        WeeklyMenu(
            weekNumber = 1,
            lunches = listOf(
                LunchItem(Weekday.Monday, "Chicken and waffles"),
                LunchItem(Weekday.Tuesday, "Tacos"),
                LunchItem(Weekday.Wednesday, "Curry"),
                LunchItem(Weekday.Thursday, "Pizza"),
                LunchItem(Weekday.Friday, "Sushi")
            )
        ),
        WeeklyMenu(
            weekNumber = 2,
            lunches = listOf(
                LunchItem(Weekday.Monday, "Breakfast for lunch"),
                LunchItem(Weekday.Tuesday, "Hamburgers"),
                LunchItem(Weekday.Wednesday, "Spaghetti"),
                LunchItem(Weekday.Thursday, "Salmon"),
                LunchItem(Weekday.Friday, "Sandwiches")
            )
        )
    )

    LunchScreen(weeklyMenus = sampleData)
}