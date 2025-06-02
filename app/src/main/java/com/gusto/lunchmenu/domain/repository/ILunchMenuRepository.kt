package com.gusto.lunchmenu.domain.repository

import kotlinx.coroutines.flow.Flow

interface ILunchMenuRepository {
    fun getLunchMenu(): Flow<List<List<String>>>
}