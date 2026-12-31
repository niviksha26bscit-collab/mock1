package com.carevia.app.data.repository

import com.carevia.app.data.model.AppointmentStatus
import com.carevia.app.data.model.CareAppointment
import com.carevia.app.data.model.CareProvider
import com.carevia.app.data.model.CareReminder
import com.carevia.app.data.model.CareSummary
import com.carevia.app.data.model.FeaturedRight
import com.carevia.app.data.model.LegalCategory
import com.carevia.app.data.model.SeniorCitizenRight

interface CareviaRepository {
    fun getCareSummary(): CareSummary
    fun getAppointments(): List<CareAppointment>
    fun getReminders(): List<CareReminder>
    fun getLegalCategories(): List<LegalCategory>
    fun getFeaturedRights(): List<FeaturedRight>
    fun getSeniorCitizenRights(): List<SeniorCitizenRight>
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
            id = "cat-senior",
            title = "Senior Rights",
            subtitle = "Support, safety & dignity",
            articleCount = 6,
        ),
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

    private val sampleSeniorCitizenRights = listOf(
        SeniorCitizenRight(
            id = "sr-maintenance",
            title = "Right to Financial Support & Care",
            shortSummary = "You deserve help with food, housing, medicine, and daily needs.",
            simpleExplanation = "In many countries, adult children or legal heirs who inherit property have a legal duty to help support aging parents who cannot meet their basic needs on their own. You should never have to go without food, shelter, or medicine.",
            keyPoints = listOf(
                "Basic support covers housing, healthy food, clothing, and medical care.",
                "If family support stops, you can apply to a senior citizen or family welfare tribunal for help.",
                "Keep copies of medical bills, rent receipts, and bank statements in a safe folder.",
            ),
            helpfulTip = "Ask a trusted friend, social worker, or local legal aid center to help you fill out any forms.",
        ),
        SeniorCitizenRight(
            id = "sr-housing",
            title = "Right to Safe & Dignified Living",
            shortSummary = "You have the right to live in peace without fear, threats, or neglect.",
            simpleExplanation = "Every senior citizen has the right to live safely and with respect. No one is allowed to threaten, lock out, neglect, or force you out of your home against your will.",
            keyPoints = listOf(
                "Emotional, physical, or financial abuse is against the law.",
                "You can report unsafe living conditions to local senior helplines or welfare officers.",
                "If you live in a care home, you have the right to clean surroundings, privacy, and visitors.",
            ),
            helpfulTip = "Save emergency helpline numbers and one trusted contact on speed dial on your phone.",
        ),
        SeniorCitizenRight(
            id = "sr-property",
            title = "Right to Protect Your Property & Money",
            shortSummary = "Your home, pension, and savings belong to you.",
            simpleExplanation = "You have full control over your own money, pension, and property. No one can pressure you to sign over your house or withdraw cash. If property was gifted on the promise of care and that care stops, the law often lets you ask to cancel the transfer.",
            keyPoints = listOf(
                "Never sign blank papers or documents you have not had time to read clearly.",
                "Read any property or bank agreement carefully with someone you trust before signing.",
                "Keep original wills, deeds, and bank passbooks in a secure place.",
            ),
            helpfulTip = "Take your time—anyone rushing you to sign a financial paper is a warning sign.",
        ),
        SeniorCitizenRight(
            id = "sr-healthcare",
            title = "Right to Fair & Accessible Healthcare",
            shortSummary = "You deserve respectful medical care and clear explanations.",
            simpleExplanation = "Hospitals and clinics must treat older adults with patience and dignity. Doctors should explain your health condition, medicines, and costs in simple words before starting treatment.",
            keyPoints = listOf(
                "Many public hospitals offer priority queues or reserved beds for senior citizens.",
                "You can request large-print instructions or ask a family member to sit with you during visits.",
                "You have the right to ask for copies of your medical reports and test results.",
            ),
            helpfulTip = "Write down your questions before a doctor visit so nothing gets forgotten.",
        ),
        SeniorCitizenRight(
            id = "sr-fraud",
            title = "Protection Against Scams & Fraud",
            shortSummary = "You are protected from trick calls, fake messages, and theft.",
            simpleExplanation = "Scammers often pretend to be banks, police, or government workers to ask for passwords, OTPs, or urgent payments. Real banks and officials will never ask for your secret PIN or OTP over the phone.",
            keyPoints = listOf(
                "Never share your bank OTP, PIN, or password with anyone on a call or text message.",
                "If a call makes you feel scared or rushed, hang up and check with a family member first.",
                "Report suspicious calls or lost money to your bank and local cyber-crime helpline right away.",
            ),
            helpfulTip = "Keep SMS alerts turned on for your bank account so you notice any unexpected activity quickly.",
        ),
        SeniorCitizenRight(
            id = "sr-legalaid",
            title = "Right to Free Legal Aid & Fast Help",
            shortSummary = "Free or low-cost legal guidance is available if you need it.",
            simpleExplanation = "You do not have to afford an expensive lawyer to stand up for your rights. Legal aid offices, community groups, and senior citizen tribunals offer free advice and simpler steps to solve disputes quickly.",
            keyPoints = listOf(
                "Senior citizens often qualify for free legal advice through government legal aid centers.",
                "Many courts give priority hearings to cases involving older adults.",
                "Bring any letters, bills, or written notes when speaking to a legal aid helper.",
            ),
            helpfulTip = "Ask for written summaries after every legal aid meeting so you can review them calmly at home.",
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

    override fun getSeniorCitizenRights(): List<SeniorCitizenRight> = sampleSeniorCitizenRights
}
