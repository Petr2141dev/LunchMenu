package com.gusto.lunchmenu.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gusto.lunchmenu.domain.model.WeeklyMenu
import com.gusto.lunchmenu.domain.usecase.GetFormattedLunchMenuUseCase
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

class LunchViewModel(
    private val getFormattedLunchMenuUseCase: GetFormattedLunchMenuUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    init {
        viewModelScope.launch {
            try {
                withTimeout(5000L) {
                    getFormattedLunchMenuUseCase()
                        .collect { items ->
                            _uiState.value = UiState.Success(items)
                        }
                }
            }  catch (e: TimeoutCancellationException) {
                _uiState.value = UiState.Error("Request timed out.")
            } catch (e: Exception) {
                _uiState.value = UiState.Error("Something went wrong.")
            }
        }
    }
}
