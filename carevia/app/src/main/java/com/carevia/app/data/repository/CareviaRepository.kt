package com.carevia.app.data.repository

import com.carevia.app.data.model.AppointmentStatus
import com.carevia.app.data.model.CareAppointment
import com.carevia.app.data.model.CareProvider
import com.carevia.app.data.model.CareReminder
import com.carevia.app.data.model.CareSummary
import com.carevia.app.data.model.FeaturedRight
import com.carevia.app.data.model.LegalCategory

interface CareviaRepository {
    fun getCareSummary(): CareSummary
    fun getAppointments(): List<CareAppointment>
    fun getReminders(): List<CareReminder>
    fun getLegalCategories(): List<LegalCategory>
    fun getFeaturedRights(): List<FeaturedRight>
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

    private val sampleLegalCategories = listOf(
        LegalCategory(
            id = "cat-patient",
            title = "Patient Rights",
            subtitle = "Access, respect & fair care",
            articleCount = 8,
        ),
        LegalCategory(
            id = "cat-privacy",
            title = "Privacy & Data",
            subtitle = "Records & confidentiality",
            articleCount = 6,
        ),
        LegalCategory(
            id = "cat-insurance",
            title = "Insurance & Billing",
            subtitle = "Claims, estimates & appeals",
            articleCount = 5,
        ),
        LegalCategory(
            id = "cat-consent",
            title = "Consent & Directives",
            subtitle = "Treatment choices & proxies",
            articleCount = 4,
        ),
        LegalCategory(
            id = "cat-leave",
            title = "Workplace & Leave",
            subtitle = "Medical leave & accommodations",
            articleCount = 5,
        ),
        LegalCategory(
            id = "cat-complaints",
            title = "Complaints & Aid",
            subtitle = "Advocacy & grievance steps",
            articleCount = 4,
        ),
    )

    private val sampleFeaturedRights = listOf(
        FeaturedRight(
            id = "right-1",
            categoryId = "cat-privacy",
            categoryTitle = "Privacy & Data",
            title = "Right to Access Your Medical Records",
            summary = "You can request copies of your diagnoses, lab results, prescriptions, and visit notes in digital or paper format.",
            keyTakeaways = listOf(
                "Hospitals and clinics must respond to record requests promptly within statutory timelines.",
                "You can request corrections to inaccurate information in your health file.",
                "Your health data cannot be shared without consent except as allowed by law.",
            ),
        ),
        FeaturedRight(
            id = "right-2",
            categoryId = "cat-consent",
            categoryTitle = "Consent & Directives",
            title = "Right to Informed Consent",
            summary = "Before any non-emergency treatment or procedure, your provider must clearly explain benefits, risks, and alternatives.",
            keyTakeaways = listOf(
                "Ask questions in plain language or request an interpreter at any time.",
                "You may seek a second opinion before agreeing to a major procedure.",
                "You have the right to accept or refuse recommended treatments.",
            ),
        ),
        FeaturedRight(
            id = "right-3",
            categoryId = "cat-insurance",
            categoryTitle = "Insurance & Billing",
            title = "Protection Against Surprise Billing",
            summary = "Request itemized bills and cost estimates before planned care so you can review and dispute unexpected charges.",
            keyTakeaways = listOf(
                "Always ask for an itemized statement showing each service code and charge.",
                "Check whether your provider and facility are in-network before scheduled visits.",
                "If a claim is denied, you have the right to file a formal written appeal.",
            ),
        ),
        FeaturedRight(
            id = "right-4",
            categoryId = "cat-patient",
            categoryTitle = "Patient Rights",
            title = "Right to Non-Discriminatory Care",
            summary = "Every patient is entitled to respectful, timely, and equitable care regardless of background, language, or disability.",
            keyTakeaways = listOf(
                "Accessible communication support should be provided when needed.",
                "Report unfair treatment to the clinic's patient advocate or ombudsman.",
                "Keep notes of dates, names, and written summaries if raising a concern.",
            ),
        ),
    )

    override fun getCareSummary(): CareSummary = CareSummary(
        patientName = "Alex",
        upcomingCount = sampleAppointments.count { it.status == AppointmentStatus.UPCOMING },
        activeReminders = sampleReminders.count { !it.isCompleted },
    )

    override fun getAppointments(): List<CareAppointment> = sampleAppointments

    override fun getReminders(): List<CareReminder> = sampleReminders

    override fun getLegalCategories(): List<LegalCategory> = sampleLegalCategories

    override fun getFeaturedRights(): List<FeaturedRight> = sampleFeaturedRights
}
