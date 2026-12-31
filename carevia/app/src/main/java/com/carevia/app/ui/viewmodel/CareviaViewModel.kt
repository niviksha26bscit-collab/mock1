package com.carevia.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.carevia.app.data.repository.CareviaRepository
import com.carevia.app.data.repository.FakeCareviaRepository
import com.carevia.app.ui.state.CareviaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CareviaViewModel(
    private val repository: CareviaRepository = FakeCareviaRepository(),
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CareviaUiState(
            summary = repository.getCareSummary(),
            appointments = repository.getAppointments(),
        ),
    )
    val uiState: StateFlow<CareviaUiState> = _uiState.asStateFlow()
}
