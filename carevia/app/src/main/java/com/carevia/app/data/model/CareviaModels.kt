package com.carevia.app.data.model

enum class AppointmentStatus {
    UPCOMING,
    COMPLETED,
    CANCELLED,
}

data class CareProvider(
    val id: String,
    val name: String,
    val specialty: String,
)

data class CareAppointment(
    val id: String,
    val provider: CareProvider,
    val dateLabel: String,
    val timeLabel: String,
    val status: AppointmentStatus = AppointmentStatus.UPCOMING,
)

data class CareSummary(
    val patientName: String,
    val upcomingCount: Int,
    val activeReminders: Int,
)
