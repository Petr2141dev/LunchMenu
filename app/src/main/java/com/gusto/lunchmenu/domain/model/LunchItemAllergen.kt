package com.gusto.lunchmenu.domain.model

class LunchItemAllergen ( // TODO: maybe need extend LunchItem class
    val day: Weekday,
    val meal: String,
    val allergen: String
)