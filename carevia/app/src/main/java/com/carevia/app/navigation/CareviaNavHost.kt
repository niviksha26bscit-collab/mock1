package com.carevia.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.carevia.app.ui.screens.AppointmentsScreen
import com.carevia.app.ui.screens.HomeScreen
import com.carevia.app.ui.screens.ProfileScreen
import com.carevia.app.ui.viewmodel.CareviaViewModel

@Composable
fun CareviaNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: CareviaViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = CareviaRoute.Home.route,
        modifier = modifier,
    ) {
        composable(CareviaRoute.Home.route) {
            HomeScreen(
                summary = uiState.summary,
                onViewAppointments = {
                    navController.navigate(CareviaRoute.Appointments.route) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(CareviaRoute.Appointments.route) {
            AppointmentsScreen(appointments = uiState.appointments)
        }
        composable(CareviaRoute.Profile.route) {
            ProfileScreen(patientName = uiState.summary.patientName)
        }
    }
}
