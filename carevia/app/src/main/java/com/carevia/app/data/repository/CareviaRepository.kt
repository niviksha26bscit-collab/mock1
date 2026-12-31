package com.carevia.app.data.repository

import com.carevia.app.data.model.AppointmentStatus
import com.carevia.app.data.model.CareAppointment
import com.carevia.app.data.model.CareProvider
import com.carevia.app.data.model.CareReminder
import com.carevia.app.data.model.CareSummary
import com.carevia.app.data.model.FeaturedRight
import com.carevia.app.data.model.GovernmentScheme
import com.carevia.app.data.model.IndianLawGuide
import com.carevia.app.data.model.LegalCategory
import com.carevia.app.data.model.LegalDetailPage
import com.carevia.app.data.model.LegalReference
import com.carevia.app.data.model.QuizQuestion
import com.carevia.app.data.model.SeniorCitizenRight

interface CareviaRepository {
    fun getCareSummary(): CareSummary
    fun getAppointments(): List<CareAppointment>
    fun getReminders(): List<CareReminder>
    fun getLegalCategories(): List<LegalCategory>
    fun getFeaturedRights(): List<FeaturedRight>
    fun getSeniorCitizenRights(): List<SeniorCitizenRight>
    fun getIndianLawGuides(): List<IndianLawGuide>
    fun getLegalDetailPages(): List<LegalDetailPage>
    fun getQuizQuestions(): List<QuizQuestion>
    fun getGovernmentSchemes(): List<GovernmentScheme>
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
            id = "cat-maintenance",
            title = "Maintenance Rights",
            subtitle = "Support for daily living & care",
            articleCount = 5,
            overview = "Maintenance rights help ensure older adults receive fair support for food, shelter, clothing, and medical needs from legally responsible family members or heirs.",
            keyTopics = listOf(
                "Right to basic food, housing, and medical support",
                "Who is legally responsible for maintenance",
                "How to apply to a welfare tribunal for support",
                "Keeping records of bills and daily expenses",
            ),
        ),
        LegalCategory(
            id = "cat-property",
            title = "Property Rights",
            subtitle = "Ownership, wills & home security",
            articleCount = 6,
            overview = "Your home, land, and savings belong to you. Property rights protect you against forced eviction, unfair pressure to sign deeds, and neglected gift agreements.",
            keyTopics = listOf(
                "Full control over self-earned property and assets",
                "Writing and safely storing a clear will",
                "Safeguards when gifting or transferring property",
                "Protection against being forced out of your home",
            ),
        ),
        LegalCategory(
            id = "cat-healthcare",
            title = "Healthcare",
            subtitle = "Treatment access, consent & records",
            articleCount = 6,
            overview = "Healthcare rights ensure you are treated with dignity, given clear explanations before procedures, and able to access your own medical records anytime.",
            keyTopics = listOf(
                "Right to informed consent and second opinions",
                "Priority queues and accessible hospital care",
                "Access to lab results, prescriptions, and visit notes",
                "Understanding itemized bills and insurance appeals",
            ),
        ),
        LegalCategory(
            id = "cat-pensions",
            title = "Pensions",
            subtitle = "Retirement benefits & timely payouts",
            articleCount = 5,
            overview = "Pension rules protect your earned retirement income, survivor benefits, and fair, timely disbursement through banks or government offices.",
            keyTopics = listOf(
                "Checking monthly pension eligibility and amounts",
                "Nominating a spouse or dependent for family pension",
                "Annual life certificate submissions made simple",
                "How to raise a complaint for delayed payments",
            ),
        ),
        LegalCategory(
            id = "cat-protection",
            title = "Protection",
            subtitle = "Safety from abuse, neglect & scams",
            articleCount = 5,
            overview = "Protection laws guard senior citizens against physical, emotional, or financial abuse, neglect, and phone or online scams targeting savings.",
            keyTopics = listOf(
                "Recognizing fraud calls, fake OTPs, and phishing",
                "Reporting elder abuse or unsafe living conditions",
                "Emergency helplines and trusted contact plans",
                "Safe banking habits to protect your account",
            ),
        ),
        LegalCategory(
            id = "cat-welfare",
            title = "Government Welfare Schemes",
            subtitle = "Subsidies, insurance & concessions",
            articleCount = 7,
            overview = "Government welfare schemes provide financial relief through health coverage, travel concessions, tax rebates, housing aid, and free legal advice.",
            keyTopics = listOf(
                "Senior citizen health insurance and clinic programs",
                "Monthly old-age pension and assistance schemes",
                "Rail, bus, and public service concessions",
                "Free legal aid centers and priority court hearings",
            ),
        ),
    )

    private val sampleFeaturedRights = listOf(
        FeaturedRight(
            id = "right-1",
            categoryId = "cat-healthcare",
            categoryTitle = "Healthcare",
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
            categoryId = "cat-maintenance",
            categoryTitle = "Maintenance Rights",
            title = "Right to Financial Support & Care",
            summary = "Aging parents who cannot meet basic needs may seek fair monthly support for food, housing, and medical expenses.",
            keyTakeaways = listOf(
                "Support covers essentials like shelter, healthy meals, clothing, and medicines.",
                "Welfare tribunals offer a simpler, faster way to request maintenance.",
                "Keep medical receipts and expense notes ready when seeking help.",
            ),
        ),
        FeaturedRight(
            id = "right-3",
            categoryId = "cat-property",
            categoryTitle = "Property Rights",
            title = "Safeguards on Property Transfers & Gifts",
            summary = "Never feel rushed to sign over a home or land. Conditional gift deeds can often be reviewed if promised care stops.",
            keyTakeaways = listOf(
                "Read all documents carefully with a trusted advisor before signing.",
                "Keep original wills, deeds, and bank records in a secure place.",
                "You cannot be forced out of your own home against your will.",
            ),
        ),
        FeaturedRight(
            id = "right-4",
            categoryId = "cat-pensions",
            categoryTitle = "Pensions",
            title = "Timely Pension & Family Nomination Rights",
            summary = "Ensure your pension payouts stay active and nominate a spouse or dependent so benefits remain protected.",
            keyTakeaways = listOf(
                "Keep nominee details updated with your bank or pension office.",
                "Submit annual life certificates on time to avoid interruptions.",
                "Follow up with a written grievance if a payout is delayed.",
            ),
        ),
        FeaturedRight(
            id = "right-5",
            categoryId = "cat-protection",
            categoryTitle = "Protection",
            title = "Protection Against Scams & Fraud",
            summary = "Real banks and officials will never ask for your OTP, PIN, or password over a phone call or text message.",
            keyTakeaways = listOf(
                "Hang up on urgent or frightening calls asking for secret codes.",
                "Check with a trusted family member before sending any money.",
                "Report suspicious activity to your bank immediately.",
            ),
        ),
        FeaturedRight(
            id = "right-6",
            categoryId = "cat-welfare",
            categoryTitle = "Government Welfare Schemes",
            title = "Accessing Senior Concessions & Free Legal Aid",
            summary = "Older adults may qualify for subsidized health insurance, travel discounts, old-age assistance, and free legal guidance.",
            keyTakeaways = listOf(
                "Carry an age/ID proof document when applying for concessions.",
                "Check local district offices for available senior welfare programs.",
                "Legal aid centers provide free initial advice and form assistance.",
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

    private val sampleIndianLawGuides = listOf(
        IndianLawGuide(
            id = "law-mwpsc-2007",
            shortTitle = "MWPSC Act, 2007",
            officialName = "Maintenance and Welfare of Parents and Senior Citizens Act, 2007",
            year = "2007",
            categoryTag = "Maintenance & Welfare",
            summary = "A landmark Indian law that gives senior citizens (60+) and parents a simple, affordable way to claim maintenance, healthcare, and protection of property and life.",
            keyProvisions = listOf(
                "Children and adult relatives who inherit property have a legal duty to provide maintenance covering food, shelter, clothing, and medical care.",
                "Maintenance Tribunals offer a faster, simpler process than regular civil courts, without mandatory lawyer fees.",
                "Under Section 23, if a senior citizen transfers property on the condition of care and that care is refused, the Tribunal can declare the transfer void.",
                "State governments are encouraged to maintain old-age homes and provide dedicated hospital beds and priority care for seniors.",
            ),
            helplineNote = "Elder Line (National Helpline for Senior Citizens): 14567",
            references = listOf(
                LegalReference(
                    label = "India Code — Full Act Text",
                    source = "Legislative Department, Govt. of India",
                    url = "https://www.indiacode.nic.in/handle/123456789/2033",
                ),
                LegalReference(
                    label = "Ministry of Social Justice & Empowerment",
                    source = "Senior Citizens Welfare Portal",
                    url = "https://socialjustice.gov.in/",
                ),
            ),
        ),
        IndianLawGuide(
            id = "law-nalsa-1987",
            shortTitle = "Legal Services Authorities Act, 1987",
            officialName = "Legal Services Authorities Act, 1987 (Free Legal Aid)",
            year = "1987",
            categoryTag = "Free Legal Aid",
            summary = "Establishes National, State, and District Legal Services Authorities so eligible citizens—including senior citizens in many states—can receive free legal advice and representation.",
            keyProvisions = listOf(
                "Provides access to free legal counsel, help drafting applications, and Lok Adalat dispute resolution.",
                "Lok Adalats settle disputes amicably with no court fees and fast decisions.",
                "Senior citizens can contact their District Legal Services Authority (DLSA) or NALSA helpline for guidance.",
            ),
            helplineNote = "NALSA Free Legal Aid Helpline: 15100",
            references = listOf(
                LegalReference(
                    label = "NALSA Official Portal",
                    source = "National Legal Services Authority",
                    url = "https://nalsa.gov.in/",
                ),
                LegalReference(
                    label = "India Code — Legal Services Authorities Act",
                    source = "Legislative Department, Govt. of India",
                    url = "https://www.indiacode.nic.in/",
                ),
            ),
        ),
        IndianLawGuide(
            id = "law-npop-1999",
            shortTitle = "NPOP, 1999",
            officialName = "National Policy on Older Persons (NPOP), 1999",
            year = "1999",
            categoryTag = "Government Welfare",
            summary = "India's guiding national policy aimed at supporting the well-being, financial security, healthcare, shelter, and protection of older persons across the country.",
            keyProvisions = listOf(
                "Promotes financial security, pension awareness, and age-friendly public services.",
                "Encourages affordable geriatric healthcare and community-based elder care.",
                "Supports awareness against elder abuse and promotes dignified ageing.",
            ),
            references = listOf(
                LegalReference(
                    label = "Ministry of Social Justice & Empowerment",
                    source = "Govt. of India Policy Archive",
                    url = "https://socialjustice.gov.in/",
                ),
            ),
        ),
        IndianLawGuide(
            id = "law-succession",
            shortTitle = "Succession & Will Laws",
            officialName = "Hindu Succession Act, 1956 & Indian Succession Act, 1925",
            year = "1925 / 1956",
            categoryTag = "Property Rights",
            summary = "These laws govern inheritance, property rights, and making a valid Will so your assets pass smoothly according to your wishes and applicable personal laws.",
            keyProvisions = listOf(
                "Self-acquired property can generally be transferred or willed as the owner chooses.",
                "A clearly written, signed, and witnessed Will helps prevent family disputes.",
                "Legal heirs can seek succession certificates or probate when settling estates.",
            ),
            references = listOf(
                LegalReference(
                    label = "India Code — Central Acts Repository",
                    source = "Legislative Department, Govt. of India",
                    url = "https://www.indiacode.nic.in/",
                ),
            ),
        ),
        IndianLawGuide(
            id = "law-health-pmjay",
            shortTitle = "Healthcare & AB-PMJAY",
            officialName = "Ayushman Bharat — Pradhan Mantri Jan Arogya Yojana (AB-PMJAY)",
            year = "2018",
            categoryTag = "Healthcare",
            summary = "A flagship public health assurance scheme offering cashless hospitalization coverage for eligible families and senior citizens at empanelled hospitals.",
            keyProvisions = listOf(
                "Provides cashless secondary and tertiary hospitalization benefits at empanelled public and private hospitals.",
                "Recent expansions include dedicated senior citizen coverage guidelines—verify eligibility on the official portal.",
                "Carry your Aadhaar/ID proof and scheme card when seeking empanelled care.",
            ),
            helplineNote = "AB-PMJAY Helpline: 14555",
            references = listOf(
                LegalReference(
                    label = "PM-JAY Official Portal",
                    source = "National Health Authority, Govt. of India",
                    url = "https://pmjay.gov.in/",
                ),
            ),
        ),
        IndianLawGuide(
            id = "law-pension-rules",
            shortTitle = "Pension & Retirement Rules",
            officialName = "Central Civil Services (Pension) Rules & Pensioners' Portal",
            year = "2021",
            categoryTag = "Pensions",
            summary = "Provides rules for retirement pensions, family pensions, life certificates, and grievance redressal for eligible government pensioners.",
            keyProvisions = listOf(
                "Family pension safeguards protect eligible spouses and dependents.",
                "Annual Digital Life Certificate (Jeevan Pramaan) simplifies verification.",
                "Centralized grievance portals help resolve delayed or incorrect payouts.",
            ),
            references = listOf(
                LegalReference(
                    label = "Pensioners' Portal",
                    source = "Dept. of Pension & Pensioners' Welfare",
                    url = "https://pensionersportal.gov.in/",
                ),
            ),
        ),
        IndianLawGuide(
            id = "law-it-cyber",
            shortTitle = "IT Act, 2000 & Cyber Safety",
            officialName = "Information Technology Act, 2000 (Online Fraud Protection)",
            year = "2000",
            categoryTag = "Protection",
            summary = "Addresses cyber offences, identity theft, impersonation, and online financial fraud—protecting senior citizens from digital scams and unauthorized transactions.",
            keyProvisions = listOf(
                "Covers impersonation, phishing, and cheating by personation using electronic devices.",
                "Quick reporting of bank or UPI fraud improves chances of freezing stolen funds.",
                "Never share OTPs, ATM PINs, or remote-access apps with unknown callers.",
            ),
            helplineNote = "National Cyber Crime Helpline: 1930",
            references = listOf(
                LegalReference(
                    label = "National Cyber Crime Reporting Portal",
                    source = "Ministry of Home Affairs, Govt. of India",
                    url = "https://cybercrime.gov.in/",
                ),
            ),
        ),
        IndianLawGuide(
            id = "law-income-tax",
            shortTitle = "Income-tax Act, 1961",
            officialName = "Income-tax Act, 1961 (Senior & Super Senior Benefits)",
            year = "1961",
            categoryTag = "Government Welfare",
            summary = "Includes special tax slabs, higher deduction limits for health insurance and medical treatment, and simplified filing exemptions for eligible senior citizens (60+ and 80+).",
            keyProvisions = listOf(
                "Senior citizens (60–79) and super senior citizens (80+) have distinct tax relief provisions depending on the chosen tax regime.",
                "Deductions for interest income and medical/health insurance may apply under the old regime.",
                "Always check the latest annual Finance Act rules on the official Income Tax portal.",
            ),
            references = listOf(
                LegalReference(
                    label = "Income Tax Department Portal",
                    source = "CBDT, Govt. of India",
                    url = "https://www.incometaxindia.gov.in/",
                ),
            ),
        ),
    )

    private val sampleLegalDetailPages = listOf(
        LegalDetailPage(
            categoryId = "cat-maintenance",
            title = "Maintenance Rights",
            subtitle = "Support for daily living, housing & medical care",
            explanation = "Under the Maintenance and Welfare of Parents and Senior Citizens Act, 2007, parents and senior citizens (60+) who cannot maintain themselves from their own income or property can seek monthly financial support from adult children or legal heirs who stand to inherit their property. The goal is to ensure every older adult lives with dignity, adequate food, safe shelter, and timely medical care.",
            exampleTitle = "Example: Requesting Monthly Support",
            exampleScenario = "Mrs. Meera, aged 72, has no regular pension and lives alone. Her two adult children stopped helping with rent and medicine bills. She can submit a simple application to the local Maintenance Tribunal asking for fair monthly support. The Tribunal aims to resolve the matter quickly without requiring an expensive lawyer.",
            importantPoints = listOf(
                "Maintenance covers food, clothing, housing, and necessary medical treatment.",
                "Applications are filed before the local Maintenance Tribunal, which is simpler and faster than civil courts.",
                "Keep copies of medical prescriptions, hospital bills, and monthly expense receipts.",
                "If a senior citizen is unable to apply alone, a trusted organization or authorized representative may assist.",
            ),
            helplineNote = "Elder Line (National Helpline): 14567",
            references = listOf(
                LegalReference(
                    label = "India Code — MWPSC Act, 2007",
                    source = "Legislative Department, Govt. of India",
                    url = "https://www.indiacode.nic.in/handle/123456789/2033",
                ),
                LegalReference(
                    label = "Ministry of Social Justice & Empowerment",
                    source = "Senior Citizens Welfare Portal",
                    url = "https://socialjustice.gov.in/",
                ),
            ),
        ),
        LegalDetailPage(
            categoryId = "cat-property",
            title = "Property Rights",
            subtitle = "Ownership, Wills & protection from eviction",
            explanation = "Senior citizens have full legal rights over self-earned money, land, and housing. No one can force you to sign a deed, sell your home, or leave your residence against your will. Under Section 23 of the MWPSC Act, 2007, if a senior citizen transfers property on the written condition that the recipient will care for them and that care is later denied, the Tribunal can cancel the transfer.",
            exampleTitle = "Example: Conditional Property Gift",
            exampleScenario = "Mr. Rao gifted his house to his nephew with a clause stating he would be cared for and allowed to live there. After the transfer, the nephew stopped supporting him and asked him to leave. Mr. Rao can approach the Maintenance Tribunal to request cancellation of the gift deed under Section 23.",
            importantPoints = listOf(
                "Never sign blank pages or property documents without reading them thoroughly with a trusted advisor.",
                "Write a clear, signed, and witnessed Will to ensure your wishes are respected.",
                "Include care conditions in writing whenever gifting or transferring property.",
                "Store original deeds, Wills, and bank records safely and keep copies with a trusted person.",
            ),
            helplineNote = "NALSA Free Legal Aid Helpline: 15100",
            references = listOf(
                LegalReference(
                    label = "India Code — Central Acts & Succession Laws",
                    source = "Legislative Department, Govt. of India",
                    url = "https://www.indiacode.nic.in/",
                ),
                LegalReference(
                    label = "India Code — MWPSC Act, 2007 (Section 23)",
                    source = "Legislative Department, Govt. of India",
                    url = "https://www.indiacode.nic.in/handle/123456789/2033",
                ),
            ),
        ),
        LegalDetailPage(
            categoryId = "cat-healthcare",
            title = "Healthcare Rights",
            subtitle = "Medical access, consent & records",
            explanation = "Every patient—especially senior citizens—has the right to respectful, non-discriminatory medical care. Healthcare providers should explain diagnoses, medicines, risks, and expected costs in plain language before non-emergency treatment. Patients also have the right to access copies of their lab reports, prescriptions, and hospital bills.",
            exampleTitle = "Example: Asking for Clear Information",
            exampleScenario = "Before a knee surgery, Mr. Sharma wants to understand recovery time, risks, and alternatives. He has the right to ask the doctor to explain in simple terms, bring his daughter to take notes, request a cost estimate, and seek a second opinion before signing consent.",
            importantPoints = listOf(
                "Always ask for an itemized hospital bill and copies of discharge summaries.",
                "You have the right to accept or refuse recommended treatments after being informed.",
                "Public hospitals are encouraged to provide priority queues and dedicated beds for senior citizens.",
                "Check if you are eligible for cashless coverage under government schemes like AB-PMJAY.",
            ),
            helplineNote = "AB-PMJAY Health Scheme Helpline: 14555",
            references = listOf(
                LegalReference(
                    label = "Ayushman Bharat — PM-JAY Portal",
                    source = "National Health Authority, Govt. of India",
                    url = "https://pmjay.gov.in/",
                ),
                LegalReference(
                    label = "Ministry of Social Justice & Empowerment",
                    source = "Govt. of India",
                    url = "https://socialjustice.gov.in/",
                ),
            ),
        ),
        LegalDetailPage(
            categoryId = "cat-pensions",
            title = "Pension Rights",
            subtitle = "Retirement benefits, nominees & grievances",
            explanation = "Pensions are a vital source of financial independence after retirement. Laws and service rules protect eligible pensioners' right to timely monthly payouts, family pension benefits for surviving spouses or dependents, and accessible grievance portals if payments are delayed or miscalculated.",
            exampleTitle = "Example: Delayed Pension Payout",
            exampleScenario = "Mrs. Iyer noticed her monthly pension did not arrive after submitting her annual life certificate. She can keep her acknowledgment receipt, contact her bank branch's pension desk, and—if unresolved—raise a formal complaint through the Pensioners' Portal.",
            importantPoints = listOf(
                "Submit your annual Life Certificate (Jeevan Pramaan) before the deadline each year.",
                "Ensure your spouse or eligible dependent is properly listed as a nominee.",
                "Keep pension payment orders (PPO), passbooks, and receipts organized.",
                "Save written complaint reference numbers when following up on delays.",
            ),
            references = listOf(
                LegalReference(
                    label = "Pensioners' Portal",
                    source = "Dept. of Pension & Pensioners' Welfare, Govt. of India",
                    url = "https://pensionersportal.gov.in/",
                ),
            ),
        ),
        LegalDetailPage(
            categoryId = "cat-protection",
            title = "Protection Against Abuse & Fraud",
            subtitle = "Safety from neglect, scams & cyber crime",
            explanation = "Senior citizens are legally protected against physical, emotional, and financial abuse, as well as digital fraud. Under the Information Technology Act, 2000 and criminal laws, impersonating banks or officials to steal OTPs, passwords, or money is a punishable offence. Reporting fraud quickly improves the chance of stopping unauthorized transfers.",
            exampleTitle = "Example: Fake Bank KYC Call",
            exampleScenario = "Mr. Kapoor receives an urgent call claiming his bank account will be blocked unless he shares a 6-digit OTP. Knowing that real banks never ask for OTPs over the phone, he hangs up immediately, checks with his daughter, and reports the number on the National Cyber Crime Portal.",
            importantPoints = listOf(
                "Never share your OTP, ATM PIN, CVV, or banking password with anyone on a call or SMS.",
                "Do not install unknown screen-sharing or remote-access apps requested by callers.",
                "Keep SMS and email transaction alerts enabled on all bank accounts.",
                "Report financial fraud right away to your bank and call helpline 1930.",
            ),
            helplineNote = "National Cyber Crime Helpline: 1930 | Elder Line: 14567",
            references = listOf(
                LegalReference(
                    label = "National Cyber Crime Reporting Portal",
                    source = "Ministry of Home Affairs, Govt. of India",
                    url = "https://cybercrime.gov.in/",
                ),
                LegalReference(
                    label = "India Code — Information Technology Act, 2000",
                    source = "Legislative Department, Govt. of India",
                    url = "https://www.indiacode.nic.in/",
                ),
            ),
        ),
        LegalDetailPage(
            categoryId = "cat-welfare",
            title = "Government Welfare Schemes",
            subtitle = "Subsidies, concessions & free legal aid",
            explanation = "Central and state governments in India offer multiple welfare programs to ease daily expenses for senior citizens. These include free legal aid through NALSA/DLSA, old-age pension assistance, health assurance schemes, tax relief provisions under the Income-tax Act, and travel or public service concessions.",
            exampleTitle = "Example: Accessing Free Legal Advice",
            exampleScenario = "Mr. Das needs help understanding a property notice but worries about lawyer fees. He calls the NALSA helpline (15100) and visits his District Legal Services Authority (DLSA), where eligible senior citizens can receive free legal guidance and help preparing documents.",
            importantPoints = listOf(
                "Carry valid age and identity proof (such as Aadhaar or Senior Citizen Card) when applying for benefits.",
                "Check both central government portals and your state social welfare office for local schemes.",
                "Ask about Lok Adalats for quick, zero-fee settlement of eligible disputes.",
                "Verify latest income tax slabs and health deductions each financial year on the official portal.",
            ),
            helplineNote = "NALSA Free Legal Aid: 15100 | Elder Line: 14567",
            references = listOf(
                LegalReference(
                    label = "NALSA — Free Legal Services",
                    source = "National Legal Services Authority",
                    url = "https://nalsa.gov.in/",
                ),
                LegalReference(
                    label = "Income Tax Department Portal",
                    source = "CBDT, Govt. of India",
                    url = "https://www.incometaxindia.gov.in/",
                ),
                LegalReference(
                    label = "Ministry of Social Justice & Empowerment",
                    source = "Govt. of India",
                    url = "https://socialjustice.gov.in/",
                ),
            ),
        ),
    )

    private val sampleQuizQuestions = listOf(
        QuizQuestion(
            id = "q-1",
            topicTag = "MWPSC Act, 2007",
            question = "Which Indian law gives parents and senior citizens (60+) the right to claim maintenance from adult children or heirs?",
            options = listOf(
                "Maintenance and Welfare of Parents and Senior Citizens Act, 2007",
                "Motor Vehicles Act, 1988",
                "Consumer Protection Act, 1986",
                "Indian Contract Act, 1872",
            ),
            correctOptionIndex = 0,
            explanation = "The Maintenance and Welfare of Parents and Senior Citizens Act, 2007 sets up Maintenance Tribunals so seniors can claim fair support for food, shelter, and healthcare.",
        ),
        QuizQuestion(
            id = "q-2",
            topicTag = "Helplines",
            question = "What is the National Helpline number for Senior Citizens (Elder Line) in India?",
            options = listOf("1098", "14567", "100", "1075"),
            correctOptionIndex = 1,
            explanation = "Elder Line (14567) is India's national toll-free helpline offering guidance, emotional support, and legal/rescue assistance for senior citizens.",
        ),
        QuizQuestion(
            id = "q-3",
            topicTag = "Property Rights",
            question = "Under Section 23 of the MWPSC Act, 2007, what can a senior citizen do if property was gifted on the condition of care and that care is refused?",
            options = listOf(
                "Nothing can be done once signed",
                "Wait 10 years before complaining",
                "Apply to the Tribunal to declare the transfer void",
                "Pay a fine to the recipient",
            ),
            correctOptionIndex = 2,
            explanation = "If a property transfer includes a condition to provide basic amenities and care—and the recipient refuses—the Maintenance Tribunal can declare the transfer void.",
        ),
        QuizQuestion(
            id = "q-4",
            topicTag = "Cyber Safety",
            question = "Someone calls claiming to be from your bank and asks for your 6-digit OTP to stop your account from being blocked. What should you do?",
            options = listOf(
                "Share the OTP quickly so the account stays open",
                "Hang up immediately and never share your OTP",
                "Send your ATM PIN instead of the OTP",
                "Install a screen-sharing app they suggest",
            ),
            correctOptionIndex = 1,
            explanation = "Real banks and officials never ask for your OTP, PIN, or password over a phone call. Hang up immediately and report suspicious fraud on helpline 1930.",
        ),
        QuizQuestion(
            id = "q-5",
            topicTag = "Free Legal Aid",
            question = "Which national authority provides free legal advice and representation to eligible citizens in India?",
            options = listOf("TRAI", "NALSA (Helpline 15100)", "RBI", "SEBI"),
            correctOptionIndex = 1,
            explanation = "The National Legal Services Authority (NALSA) and District Legal Services Authorities (DLSA) offer free legal guidance and Lok Adalat dispute resolution.",
        ),
        QuizQuestion(
            id = "q-6",
            topicTag = "Healthcare Rights",
            question = "Before a non-emergency medical procedure, what right do you have as a patient?",
            options = listOf(
                "To have risks, benefits, and alternatives explained clearly (Informed Consent)",
                "To sign without asking any questions",
                "Only family members may hear the doctor's explanation",
                "You cannot request a second opinion",
            ),
            correctOptionIndex = 0,
            explanation = "Informed consent means your doctor must explain treatment options, risks, and benefits in plain language—and you are free to ask questions or seek a second opinion.",
        ),
        QuizQuestion(
            id = "q-7",
            topicTag = "Cyber Safety",
            question = "Which helpline number should you call right away in India to report online financial or UPI fraud?",
            options = listOf("1930", "1444", "1800", "1111"),
            correctOptionIndex = 0,
            explanation = "Helpline 1930 is the National Cyber Crime Reporting Helpline. Calling quickly helps authorities try to freeze stolen funds before they are withdrawn.",
        ),
        QuizQuestion(
            id = "q-8",
            topicTag = "Pensions",
            question = "What simple annual step helps pensioners keep their monthly payouts active without interruption?",
            options = listOf(
                "Closing the bank account every year",
                "Submitting an annual Life Certificate (Jeevan Pramaan)",
                "Changing nominees every month",
                "Avoiding bank statements",
            ),
            correctOptionIndex = 1,
            explanation = "Submitting your annual Life Certificate (including digitally via Jeevan Pramaan) confirms pension continuity and prevents delayed payouts.",
        ),
    )

    private val sampleGovernmentSchemes = listOf(
        GovernmentScheme(
            id = "scheme-ignoaps",
            title = "Indira Gandhi National Old Age Pension Scheme",
            shortCode = "IGNOAPS",
            categoryTag = "Monthly Pension",
            ministry = "Ministry of Rural Development (NSAP)",
            summary = "Provides monthly financial pension assistance to senior citizens aged 60 and above who belong to eligible Below Poverty Line (BPL) households.",
            eligibility = "Indian citizens aged 60+ meeting BPL / state eligibility criteria.",
            keyBenefits = listOf(
                "Regular monthly central pension support with additional top-ups provided by many states.",
                "Higher monthly rate applies for beneficiaries aged 80 years and above.",
                "Direct benefit transfer into the beneficiary's bank or post office account.",
            ),
            howToApply = "Apply through your local Gram Panchayat, Municipal office, or state social welfare portal with age proof, Aadhaar, and bank details.",
            references = listOf(
                LegalReference(
                    label = "NSAP Official Portal",
                    source = "National Social Assistance Programme, Govt. of India",
                    url = "https://nsap.nic.in/",
                ),
            ),
        ),
        GovernmentScheme(
            id = "scheme-pmjay",
            title = "Ayushman Bharat — Pradhan Mantri Jan Arogya Yojana",
            shortCode = "AB-PMJAY",
            categoryTag = "Healthcare",
            ministry = "National Health Authority (MoHFW)",
            summary = "India's flagship public health assurance scheme providing cashless hospitalization coverage at empanelled public and private hospitals.",
            eligibility = "Eligible families and senior citizens covered under current AB-PMJAY guidelines (verify latest eligibility on the official portal).",
            keyBenefits = listOf(
                "Cashless secondary and tertiary inpatient care coverage.",
                "Covers pre-existing conditions and follow-up hospitalization expenses as per scheme rules.",
                "Access to a nationwide network of empanelled hospitals.",
            ),
            howToApply = "Check eligibility online at pmjay.gov.in or visit a nearby empanelled hospital / Common Service Centre (CSC) with ID proof.",
            helplineNote = "AB-PMJAY Helpline: 14555",
            references = listOf(
                LegalReference(
                    label = "PM-JAY Official Portal",
                    source = "National Health Authority, Govt. of India",
                    url = "https://pmjay.gov.in/",
                ),
            ),
        ),
        GovernmentScheme(
            id = "scheme-scss",
            title = "Senior Citizen Savings Scheme",
            shortCode = "SCSS",
            categoryTag = "Savings & Income",
            ministry = "Ministry of Finance (India Post & Banks)",
            summary = "A government-backed savings scheme designed to offer safe, regular quarterly interest income for senior citizens and eligible retirees.",
            eligibility = "Resident Indian citizens aged 60+ (or 55+ / 50+ for eligible retired employees under scheme rules).",
            keyBenefits = listOf(
                "Backed by the Government of India for high capital safety.",
                "Predictable quarterly interest payouts directly to your linked account.",
                "Available at post offices and authorized public/private sector banks.",
            ),
            howToApply = "Open an SCSS account at your nearest post office or authorized bank branch with KYC documents, age proof, and nominee details.",
            references = listOf(
                LegalReference(
                    label = "India Post — Savings Schemes",
                    source = "Department of Posts, Govt. of India",
                    url = "https://www.indiapost.gov.in/",
                ),
            ),
        ),
        GovernmentScheme(
            id = "scheme-rvy",
            title = "Rashtriya Vayoshri Yojana",
            shortCode = "RVY",
            categoryTag = "Assistive Devices",
            ministry = "Ministry of Social Justice & Empowerment",
            summary = "Supplies free physical aids and assistive living devices to senior citizens with age-related disabilities from eligible households.",
            eligibility = "Senior citizens aged 60+ belonging to BPL or eligible low-income categories experiencing age-related disabilities.",
            keyBenefits = listOf(
                "Provides walking sticks, walkers, wheelchairs, hearing aids, spectacles, and dentures.",
                "Devices are distributed through organized assessment camps.",
                "Includes guidance and after-care support where applicable.",
            ),
            howToApply = "Contact your District Social Welfare Officer or check upcoming camp schedules via the Ministry portal or Elder Line.",
            helplineNote = "Elder Line: 14567",
            references = listOf(
                LegalReference(
                    label = "Ministry of Social Justice & Empowerment",
                    source = "Govt. of India",
                    url = "https://socialjustice.gov.in/",
                ),
            ),
        ),
        GovernmentScheme(
            id = "scheme-avyay",
            title = "Atal Vayo Abhyuday Yojana",
            shortCode = "AVYAY",
            categoryTag = "Shelter & Care",
            ministry = "Ministry of Social Justice & Empowerment",
            summary = "An umbrella initiative supporting senior citizen homes, day-care centres, geriatric healthcare awareness, and the national Elder Line.",
            eligibility = "Senior citizens across India seeking care homes, helpline support, or community wellness programs.",
            keyBenefits = listOf(
                "Supports Integrated Programme for Senior Citizens (homes, nutrition, and basic healthcare).",
                "Funds Elder Line (14567) for toll-free information, guidance, and rescue support.",
                "Encourages active ageing, intergenerational bonding, and dignity.",
            ),
            howToApply = "Call Elder Line (14567) or visit the Ministry portal for state-wise supported homes and programs.",
            helplineNote = "Elder Line: 14567",
            references = listOf(
                LegalReference(
                    label = "Ministry of Social Justice & Empowerment",
                    source = "Govt. of India",
                    url = "https://socialjustice.gov.in/",
                ),
            ),
        ),
        GovernmentScheme(
            id = "scheme-jeevan-pramaan",
            title = "Jeevan Pramaan (Digital Life Certificate)",
            shortCode = "DLC",
            categoryTag = "Pensions",
            ministry = "Dept. of Pension & Pensioners' Welfare",
            summary = "Allows pensioners to submit their mandatory annual Life Certificate digitally without having to visit the bank or pension office in person.",
            eligibility = "Central, state, and other eligible pensioners receiving pension through participating agencies.",
            keyBenefits = listOf(
                "Saves travel and standing in queues every year.",
                "Biometric / face authentication options available at CSCs, banks, and mobile apps.",
                "Instant SMS confirmation and downloadable certificate ID.",
            ),
            howToApply = "Generate your Digital Life Certificate via the official Jeevan Pramaan portal, nearby CSC, or your bank's doorstep service.",
            references = listOf(
                LegalReference(
                    label = "Jeevan Pramaan Official Portal",
                    source = "Govt. of India",
                    url = "https://jeevanpramaan.gov.in/",
                ),
                LegalReference(
                    label = "Pensioners' Portal",
                    source = "Dept. of Pension & Pensioners' Welfare",
                    url = "https://pensionersportal.gov.in/",
                ),
            ),
        ),
        GovernmentScheme(
            id = "scheme-nalsa",
            title = "NALSA Free Legal Aid for Senior Citizens",
            shortCode = "NALSA",
            categoryTag = "Legal Support",
            ministry = "National Legal Services Authority",
            summary = "Offers free legal advice, document drafting, and representation through District Legal Services Authorities (DLSA) and Lok Adalats.",
            eligibility = "Senior citizens qualifying under NALSA/State Legal Services Authority criteria.",
            keyBenefits = listOf(
                "Free guidance from panel lawyers on maintenance, property, and pension issues.",
                "No court fee for amicable dispute settlement through Lok Adalats.",
                "Toll-free legal aid helpline available across India.",
            ),
            howToApply = "Call 15100 or visit your nearest District Legal Services Authority office with relevant documents.",
            helplineNote = "NALSA Free Legal Aid Helpline: 15100",
            references = listOf(
                LegalReference(
                    label = "NALSA Official Portal",
                    source = "National Legal Services Authority",
                    url = "https://nalsa.gov.in/",
                ),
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

    override fun getSeniorCitizenRights(): List<SeniorCitizenRight> = sampleSeniorCitizenRights

    override fun getIndianLawGuides(): List<IndianLawGuide> = sampleIndianLawGuides

    override fun getLegalDetailPages(): List<LegalDetailPage> = sampleLegalDetailPages

    override fun getQuizQuestions(): List<QuizQuestion> = sampleQuizQuestions

    override fun getGovernmentSchemes(): List<GovernmentScheme> = sampleGovernmentSchemes
}
