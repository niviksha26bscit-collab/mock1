package com.carevia.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class CareviaRoute(
    val route: String,
    val label: String,
    val icon: ImageVector? = null,
) {
    data object Splash : CareviaRoute(route = "splash", label = "Splash")
    data object Login : CareviaRoute(route = "login", label = "Login")
    data object Register : CareviaRoute(route = "register", label = "Register")
    data object ForgotPassword : CareviaRoute(route = "forgot_password", label = "Forgot Password")
    data object Home : CareviaRoute(route = "home", label = "Home", icon = Icons.Outlined.Home)
    data object Appointments : CareviaRoute(route = "appointments", label = "Visits", icon = Icons.Outlined.CalendarMonth)
    data object Reminders : CareviaRoute(route = "reminders", label = "Reminders", icon = Icons.Outlined.Notifications)
    data object Profile : CareviaRoute(route = "profile", label = "Profile", icon = Icons.Outlined.Person)
    data object SeniorRights : CareviaRoute(route = "senior_rights", label = "Senior Rights")
    data object LegalCategories : CareviaRoute(route = "legal_categories", label = "Legal Categories")
    data object IndianLegalAwareness : CareviaRoute(route = "indian_legal_awareness", label = "Indian Laws")
    data object LegalDetail : CareviaRoute(route = "legal_detail/{categoryId}", label = "Legal Guide") {
        fun createRoute(categoryId: String) = "legal_detail/$categoryId"
    }
    data object Bookmarks : CareviaRoute(route = "bookmarks", label = "Bookmarks")
    data object Quiz : CareviaRoute(route = "quiz", label = "Rights Quiz")
    data object GovernmentSchemes : CareviaRoute(route = "government_schemes", label = "Schemes")

    companion object {
        val bottomNavItems = listOf(Home, Appointments, Reminders, Profile)
    }
}
