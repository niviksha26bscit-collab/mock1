package com.carevia.app.data.repository

import com.carevia.app.data.model.AppointmentStatus
import com.carevia.app.data.model.CareAppointment
import com.carevia.app.data.model.CareProvider
import com.carevia.app.data.model.CareReminder
import com.carevia.app.data.model.CareSummary

interface CareviaRepository {
    fun getCareSummary(): CareSummary
    fun getAppointments(): List<CareAppointment>
    fun getReminders(): List<CareReminder>
}

class FakeCareviaRepository : CareviaRepository {
    private val sampleAppointments = listOf(
        CareAppointment(
            id = "apt-1",
            provider = CareProvider(
                id = "prov-1",
                name = "Dr. Maya Patel",
                specialty = "Primary Care",
            ),
            dateLabel = "Jan 4, 2027",
            timeLabel = "10:30 AM",
            status = AppointmentStatus.UPCOMING,
        ),
        CareAppointment(
            id = "apt-2",
            provider = CareProvider(
                id = "prov-2",
                name = "Dr. Daniel Kim",
                specialty = "Cardiology",
            ),
            dateLabel = "Jan 12, 2027",
            timeLabel = "2:00 PM",
            status = AppointmentStatus.UPCOMING,
        ),
    )

    private val sampleReminders = listOf(
        CareReminder(
            id = "rem-1",
            title = "Morning Blood Pressure Medication",
            dosageOrDetail = "1 tablet with water",
            timeLabel = "8:00 AM",
            isCompleted = true,
        ),
        CareReminder(
            id = "rem-2",
            title = "Vitamin D Supplement",
            dosageOrDetail = "1 capsule after lunch",
            timeLabel = "1:00 PM",
            isCompleted = false,
        ),
        CareReminder(
            id = "rem-3",
            title = "Evening Walk",
            dosageOrDetail = "20 minutes light walk",
            timeLabel = "5:30 PM",
            isCompleted = false,
        ),
    )

    override fun getCareSummary(): CareSummary = CareSummary(
        patientName = "Alex",
        upcomingCount = sampleAppointments.count { it.status == AppointmentStatus.UPCOMING },
        activeReminders = sampleReminders.count { !it.isCompleted },
    )

    override fun getAppointments(): List<CareAppointment> = sampleAppointments

    override fun getReminders(): List<CareReminder> = sampleReminders
}
