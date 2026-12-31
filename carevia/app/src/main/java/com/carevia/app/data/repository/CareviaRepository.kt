package com.carevia.app.data.repository

import com.carevia.app.data.model.AppointmentStatus
import com.carevia.app.data.model.CareAppointment
import com.carevia.app.data.model.CareProvider
import com.carevia.app.data.model.CareSummary

interface CareviaRepository {
    fun getCareSummary(): CareSummary
    fun getAppointments(): List<CareAppointment>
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

    override fun getCareSummary(): CareSummary = CareSummary(
        patientName = "Alex",
        upcomingCount = sampleAppointments.count { it.status == AppointmentStatus.UPCOMING },
        activeReminders = 3,
    )

    override fun getAppointments(): List<CareAppointment> = sampleAppointments
}
