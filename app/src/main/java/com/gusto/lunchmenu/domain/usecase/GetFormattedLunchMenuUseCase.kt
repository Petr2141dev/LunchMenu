package com.gusto.lunchmenu.domain.usecase

import com.gusto.lunchmenu.domain.model.LunchItem
import com.gusto.lunchmenu.domain.model.Weekday
import com.gusto.lunchmenu.domain.repository.ILunchMenuRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetFormattedLunchMenuUseCase (
    private val repository: ILunchMenuRepository
) {
    operator fun invoke(): Flow<List<LunchItem>> {
        return repository.getLunchMenu().map { weeks ->
            weeks.flatMapIndexed { weekIndex, weekMenu ->
                weekMenu.mapIndexedNotNull { dayIndex, meal ->
                    Weekday.values.getOrNull(dayIndex)?.let { day ->
                        LunchItem(day = day, meal = meal)
                    }
                }
            }
        }
    }
}