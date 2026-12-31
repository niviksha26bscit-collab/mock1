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

data class CareReminder(
    val id: String,
    val title: String,
    val dosageOrDetail: String,
    val timeLabel: String,
    val isCompleted: Boolean = false,
)

data class CareSummary(
    val patientName: String,
    val upcomingCount: Int,
    val activeReminders: Int,
)

data class LegalCategory(
    val id: String,
    val title: String,
    val subtitle: String,
    val articleCount: Int,
    val overview: String = "",
    val keyTopics: List<String> = emptyList(),
)

data class LegalDetailPage(
    val categoryId: String,
    val title: String,
    val subtitle: String,
    val explanation: String,
    val exampleTitle: String,
    val exampleScenario: String,
    val importantPoints: List<String>,
    val helplineNote: String? = null,
    val references: List<LegalReference> = emptyList(),
)

data class QuizQuestion(
    val id: String,
    val topicTag: String,
    val question: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String,
)

data class GovernmentScheme(
    val id: String,
    val title: String,
    val shortCode: String,
    val categoryTag: String,
    val ministry: String,
    val summary: String,
    val eligibility: String,
    val keyBenefits: List<String>,
    val howToApply: String,
    val helplineNote: String? = null,
    val references: List<LegalReference>,
)

data class FeaturedRight(
    val id: String,
    val categoryId: String,
    val categoryTitle: String,
    val title: String,
    val summary: String,
    val keyTakeaways: List<String>,
)

data class SeniorCitizenRight(
    val id: String,
    val title: String,
    val shortSummary: String,
    val simpleExplanation: String,
    val keyPoints: List<String>,
    val helpfulTip: String,
)

data class LegalReference(
    val label: String,
    val source: String,
    val url: String,
)

data class IndianLawGuide(
    val id: String,
    val shortTitle: String,
    val officialName: String,
    val year: String,
    val categoryTag: String,
    val summary: String,
    val keyProvisions: List<String>,
    val helplineNote: String? = null,
    val references: List<LegalReference>,
)
