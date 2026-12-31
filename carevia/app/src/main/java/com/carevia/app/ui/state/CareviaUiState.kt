package com.carevia.app.ui.state

import com.carevia.app.data.model.CareAppointment
import com.carevia.app.data.model.CareReminder
import com.carevia.app.data.model.CareSummary

data class CareviaUiState(
    val summary: CareSummary = CareSummary(
        patientName = "",
        upcomingCount = 0,
        activeReminders = 0,
    ),
    val appointments: List<CareAppointment> = emptyList(),
    val reminders: List<CareReminder> = emptyList(),
)
