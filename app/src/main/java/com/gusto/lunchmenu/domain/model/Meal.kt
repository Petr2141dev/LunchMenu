package com.gusto.lunchmenu.domain.model

data class Meal(
    val name: String,
    val allergen: List<String> // TODO: enum, sealed class
    //gluten -> 🍞 , shellfish -> 🦐 , nuts -> 🥜  // TODO: convert in usecase
)
