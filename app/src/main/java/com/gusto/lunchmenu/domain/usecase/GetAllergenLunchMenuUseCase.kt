package com.gusto.lunchmenu.domain.usecase

import com.gusto.lunchmenu.domain.model.LunchItem
import com.gusto.lunchmenu.domain.model.Weekday
import com.gusto.lunchmenu.domain.model.WeeklyMenu
import com.gusto.lunchmenu.domain.repository.ILunchMenuRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// TODO: convert allergen to emoji
class GetAllergenLunchMenuUseCase (
    private val repository: ILunchMenuRepository
) {
    operator fun invoke(): Flow<List<WeeklyMenu>> {
        return repository.getLunchMenuWithAllergen().map { weeks ->
            weeks.mapIndexed { weekIndex, weekMenu ->
                val lunches = weekMenu.mapIndexedNotNull { dayIndex, meal ->
                    Weekday.values.getOrNull(dayIndex)?.let { day ->
                        LunchItem(day = day, meal = meal)
                        LunchItemAlergen = when {
                            "gluten" -> LunchItemAlergen(🍞)
                            "shellfish" -> 🦐
                        }
                    }
                }
                WeeklyMenu(weekNumber = weekIndex + 1, lunches = lunches)
            }
        }
    }
}