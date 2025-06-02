package com.gusto.lunchmenu.data

import com.gusto.lunchmenu.domain.repository.ILunchMenuRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class LunchMenuRepositoryImpl(
    private val dataSource: LunchMenuDataSource
) : ILunchMenuRepository {

    override fun getLunchMenu(): Flow<List<List<String>>> = flow {
        val menu = dataSource.getLunchMenu()
        emit(menu)
    }
}