package com.gusto.lunchmenu.ui

import com.gusto.lunchmenu.domain.model.WeeklyMenu

sealed class UiState {
    object Loading : UiState()
    data class Success(val data: List<WeeklyMenu>) : UiState()
    data class Error(val message: String) : UiState()
}