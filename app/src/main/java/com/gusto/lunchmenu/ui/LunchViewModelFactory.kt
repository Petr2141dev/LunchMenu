package com.gusto.lunchmenu.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.gusto.lunchmenu.domain.usecase.GetFormattedLunchMenuUseCase

class LunchViewModelFactory(
    private val getFormattedLunchMenuUseCase: GetFormattedLunchMenuUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass == LunchViewModel::class.java -> {
                LunchViewModel(getFormattedLunchMenuUseCase) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
