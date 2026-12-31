package com.carevia.app.navigation

sealed class CareviaRoute(
    val route: String,
    val label: String,
) {
    data object Splash : CareviaRoute(route = "splash", label = "Splash")
    data object Home : CareviaRoute(route = "home", label = "Home")
    data object Appointments : CareviaRoute(route = "appointments", label = "Appointments")
    data object Profile : CareviaRoute(route = "profile", label = "Profile")

    companion object {
        val bottomNavItems = listOf(Home, Appointments, Profile)
    }
}
