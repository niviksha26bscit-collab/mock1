package com.carevia.app.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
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
import com.carevia.app.ui.screens.LoginScreen
import com.carevia.app.ui.screens.ProfileScreen
import com.carevia.app.ui.screens.RegisterScreen
import com.carevia.app.ui.screens.RemindersScreen
import com.carevia.app.ui.screens.SplashScreen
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
        startDestination = CareviaRoute.Splash.route,
        modifier = modifier,
        enterTransition = {
            fadeIn(animationSpec = tween(280)) +
                slideInHorizontally(animationSpec = tween(280)) { it / 16 }
        },
        exitTransition = {
            fadeOut(animationSpec = tween(220)) +
                slideOutHorizontally(animationSpec = tween(220)) { -it / 16 }
        },
    ) {
        composable(CareviaRoute.Splash.route) {
            SplashScreen(
                onFinished = {
                    navController.navigate(CareviaRoute.Login.route) {
                        popUpTo(CareviaRoute.Splash.route) {
                            inclusive = true
                        }
                    }
                },
            )
        }
        composable(CareviaRoute.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(CareviaRoute.Home.route) {
                        popUpTo(CareviaRoute.Login.route) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(CareviaRoute.Register.route) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(CareviaRoute.Register.route) {
            RegisterScreen(
                onRegisterSuccess = { fullName ->
                    viewModel.updatePatientName(fullName)
                    navController.navigate(CareviaRoute.Home.route) {
                        popUpTo(CareviaRoute.Login.route) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                },
            )
        }
        composable(CareviaRoute.Home.route) {
            HomeScreen(
                summary = uiState.summary,
                onViewAppointments = {
                    navController.navigate(CareviaRoute.Appointments.route) {
                        popUpTo(CareviaRoute.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
            )
        }
        composable(CareviaRoute.Appointments.route) {
            AppointmentsScreen(appointments = uiState.appointments)
        }
        composable(CareviaRoute.Reminders.route) {
            RemindersScreen(
                reminders = uiState.reminders,
                onToggleReminder = viewModel::toggleReminder,
            )
        }
        composable(CareviaRoute.Profile.route) {
            ProfileScreen(patientName = uiState.summary.patientName)
        }
    }
}
