package com.carevia.app.ui.state

import com.carevia.app.data.auth.AccountSettings
import com.carevia.app.data.model.CareAppointment
import com.carevia.app.data.model.CareReminder
import com.carevia.app.data.model.CareSummary
import com.carevia.app.data.model.FeaturedRight
import com.carevia.app.data.model.GovernmentScheme
import com.carevia.app.data.model.IndianLawGuide
import com.carevia.app.data.model.LegalCategory
import com.carevia.app.data.model.LegalDetailPage
import com.carevia.app.data.model.QuizQuestion
import com.carevia.app.data.model.SeniorCitizenRight

data class CareviaUiState(
    val isLoggedIn: Boolean = false,
    val currentUserEmail: String = "",
    val authError: String? = null,
    val resetEmail: String = "",
    val resetCodeSent: Boolean = false,
    val resetMessage: String? = null,
    val demoResetCode: String? = null,
    val passwordResetSuccess: Boolean = false,
    val accountSettings: AccountSettings = AccountSettings(),
    val summary: CareSummary = CareSummary(
        patientName = "",
        upcomingCount = 0,
        activeReminders = 0,
    ),
    val appointments: List<CareAppointment> = emptyList(),
    val reminders: List<CareReminder> = emptyList(),
    val legalCategories: List<LegalCategory> = emptyList(),
    val featuredRights: List<FeaturedRight> = emptyList(),
    val seniorCitizenRights: List<SeniorCitizenRight> = emptyList(),
    val indianLawGuides: List<IndianLawGuide> = emptyList(),
    val legalDetailPages: List<LegalDetailPage> = emptyList(),
    val quizQuestions: List<QuizQuestion> = emptyList(),
    val governmentSchemes: List<GovernmentScheme> = emptyList(),
    val bookmarkedIds: Set<String> = emptySet(),
)
