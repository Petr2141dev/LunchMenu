package com.gusto.lunchmenu.di

import com.gusto.lunchmenu.data.LunchMenuDataSource
import com.gusto.lunchmenu.data.LunchMenuRepositoryImpl
import com.gusto.lunchmenu.domain.repository.ILunchMenuRepository
import com.gusto.lunchmenu.domain.usecase.GetFormattedLunchMenuUseCase

object ServiceLocator {

    private val dataSource: LunchMenuDataSource by lazy {
        LunchMenuDataSource()
    }

    val lunchMenuRepository: ILunchMenuRepository by lazy {
        LunchMenuRepositoryImpl(dataSource)
    }

    val getFormattedLunchMenuUseCase: GetFormattedLunchMenuUseCase by lazy {
        GetFormattedLunchMenuUseCase(lunchMenuRepository)
    }
}