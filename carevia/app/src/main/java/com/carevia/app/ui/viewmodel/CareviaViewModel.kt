package com.carevia.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.carevia.app.data.repository.CareviaRepository
import com.carevia.app.data.repository.FakeCareviaRepository
import com.carevia.app.ui.state.CareviaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CareviaViewModel(
    private val repository: CareviaRepository = FakeCareviaRepository(),
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CareviaUiState(
            summary = repository.getCareSummary(),
            appointments = repository.getAppointments(),
            reminders = repository.getReminders(),
        ),
    )
    val uiState: StateFlow<CareviaUiState> = _uiState.asStateFlow()

    fun updatePatientName(name: String) {
        _uiState.update { state ->
            state.copy(summary = state.summary.copy(patientName = name))
        }
    }

    fun toggleReminder(reminderId: String) {
        _uiState.update { state ->
            val updatedReminders = state.reminders.map { reminder ->
                if (reminder.id == reminderId) {
                    reminder.copy(isCompleted = !reminder.isCompleted)
                } else {
                    reminder
                }
            }
            state.copy(
                reminders = updatedReminders,
                summary = state.summary.copy(
                    activeReminders = updatedReminders.count { !it.isCompleted },
                ),
            )
        }
    }
}
