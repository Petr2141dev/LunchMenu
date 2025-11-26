package com.gusto.lunchmenu.data

import com.gusto.lunchmenu.domain.model.Meal
import kotlinx.coroutines.delay

class LunchMenuDataSource {

    suspend fun getLunchMenu(): List<List<String>> {
        delay(3_000)
        return listOf(
            listOf("Chicken and waffles", "Tacos", "Curry", "Pizza", "Sushi"),
            listOf("Breakfast for lunch", "Hamburgers", "Spaghetti", "Salmon", "Sandwiches")
        )
    }

    suspend fun getLunchMenuWithAllergen(): List<List<Meal>> {
        delay(3_000)
        return listOf(
            listOf(Meal("Best Meal", listOf("gluten", "shellfish", "nuts") ))
        )
    }
}
// List<List<String>> -> List<List<Meal>>

//Meal {
//    name : String
//    Allergen : listof<String> // gluten -> 🍞 , shellfish -> 🦐 , nuts -> 🥜
//}

