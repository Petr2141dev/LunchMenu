package com.gusto.lunchmenu.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gusto.lunchmenu.domain.model.WeeklyMenu
import com.gusto.lunchmenu.domain.usecase.GetFormattedLunchMenuUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LunchViewModel(
    private val getFormattedLunchMenuUseCase: GetFormattedLunchMenuUseCase
) : ViewModel() {

    private val _weeklyMenu = MutableStateFlow<List<WeeklyMenu>>(emptyList())
    val weeklyMenu: StateFlow<List<WeeklyMenu>> = _weeklyMenu

    init {
        viewModelScope.launch {
            getFormattedLunchMenuUseCase()
                .collect { items ->
                    _weeklyMenu.value = items
                }
        }
    }
}
