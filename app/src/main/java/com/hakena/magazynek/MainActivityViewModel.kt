package com.hakena.magazynek

import androidx.lifecycle.ViewModel
import com.hakena.magazynek.MainActivityUiState.Success
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainActivityViewModel() : ViewModel() {

    private val _uiState = MutableStateFlow(Success)
    var uiState: StateFlow<MainActivityUiState> = _uiState
}

sealed interface MainActivityUiState {
    data object Loading : MainActivityUiState
    data object Success : MainActivityUiState
}
