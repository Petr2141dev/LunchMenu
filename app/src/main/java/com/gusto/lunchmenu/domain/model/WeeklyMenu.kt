package com.gusto.lunchmenu.domain.model

data class WeeklyMenu(
    val weekNumber: Int,
    val lunches: List<LunchItem>
)
