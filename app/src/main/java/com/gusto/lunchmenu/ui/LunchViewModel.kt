package com.gusto.lunchmenu.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gusto.lunchmenu.domain.model.LunchItem
import com.gusto.lunchmenu.domain.usecase.GetFormattedLunchMenuUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LunchViewModel(
    private val getFormattedLunchMenuUseCase: GetFormattedLunchMenuUseCase
) : ViewModel() {

    private val _lunchItems = MutableStateFlow<List<LunchItem>>(emptyList())
    val lunchItems: StateFlow<List<LunchItem>> = _lunchItems

    init {
        viewModelScope.launch {
            getFormattedLunchMenuUseCase()
                .collect { items ->
                    _lunchItems.value = items
                }
        }
    }
}
