package com.gusto.lunchmenu.domain.repository

import kotlinx.coroutines.flow.Flow

interface ILunchMenuRepository {
    val lunchMenu: Flow<List<List<String>>>
}