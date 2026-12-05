package com.zin.nuwaapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val counter: Int = 0,
    val name: String = "Zin"
)

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun increment() {
        _uiState.update { it.copy(counter = it.counter + 1) }
    }

    fun decrement() {
        _uiState.update { it.copy(counter = it.counter - 1) }
    }

    fun reset() {
        _uiState.update { it.copy(counter = 0) }
    }
}
