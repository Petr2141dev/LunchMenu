package com.gusto.lunchmenu.domain.repository

import com.gusto.lunchmenu.domain.model.Meal
import kotlinx.coroutines.flow.Flow

interface ILunchMenuRepository {
    fun getLunchMenu(): Flow<List<List<String>>>
    fun getLunchMenuWithAllergen(): Flow<List<List<Meal>>>
}