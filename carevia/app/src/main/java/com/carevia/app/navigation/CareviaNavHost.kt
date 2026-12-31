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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.carevia.app.ui.screens.AppointmentsScreen
import com.carevia.app.ui.screens.ForgotPasswordScreen
import com.carevia.app.ui.screens.HomeScreen
import com.carevia.app.ui.screens.IndianLegalAwarenessScreen
import com.carevia.app.ui.screens.LegalCategoriesScreen
import com.carevia.app.ui.screens.LegalDetailScreen
import com.carevia.app.ui.screens.LoginScreen
import com.carevia.app.ui.screens.ProfileScreen
import com.carevia.app.ui.screens.RegisterScreen
import com.carevia.app.ui.screens.RemindersScreen
import com.carevia.app.ui.screens.SeniorCitizenRightsScreen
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
                    val nextRoute = if (uiState.isLoggedIn) {
                        CareviaRoute.Home.route
                    } else {
                        CareviaRoute.Login.route
                    }
                    navController.navigate(nextRoute) {
                        popUpTo(CareviaRoute.Splash.route) {
                            inclusive = true
                        }
                    }
                },
            )
        }
        composable(CareviaRoute.Login.route) {
            LoginScreen(
                onLogin = viewModel::login,
                onLoginSuccess = {
                    navController.navigate(CareviaRoute.Home.route) {
                        popUpTo(CareviaRoute.Login.route) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToRegister = {
                    viewModel.clearAuthError()
                    navController.navigate(CareviaRoute.Register.route) {
                        launchSingleTop = true
                    }
                },
                onNavigateToForgotPassword = {
                    viewModel.clearPasswordResetState()
                    navController.navigate(CareviaRoute.ForgotPassword.route) {
                        launchSingleTop = true
                    }
                },
                authError = uiState.authError,
                onClearError = viewModel::clearAuthError,
            )
        }
        composable(CareviaRoute.ForgotPassword.route) {
            ForgotPasswordScreen(
                resetEmail = uiState.resetEmail,
                resetCodeSent = uiState.resetCodeSent,
                resetMessage = uiState.resetMessage,
                demoResetCode = uiState.demoResetCode,
                passwordResetSuccess = uiState.passwordResetSuccess,
                authError = uiState.authError,
                onRequestReset = viewModel::requestPasswordReset,
                onResetPassword = viewModel::resetPassword,
                onChangeEmail = viewModel::changeResetEmail,
                onNavigateToLogin = {
                    viewModel.clearPasswordResetState()
                    navController.popBackStack()
                },
                onClearError = viewModel::clearAuthError,
            )
        }
        composable(CareviaRoute.Register.route) {
            RegisterScreen(
                onRegister = viewModel::register,
                onRegisterSuccess = {
                    navController.navigate(CareviaRoute.Home.route) {
                        popUpTo(CareviaRoute.Login.route) {
                            inclusive = true
                        }
                    }
                },
                onNavigateToLogin = {
                    viewModel.clearAuthError()
                    navController.popBackStack()
                },
                authError = uiState.authError,
                onClearError = viewModel::clearAuthError,
            )
        }
        composable(CareviaRoute.Home.route) {
            HomeScreen(
                summary = uiState.summary,
                legalCategories = uiState.legalCategories,
                featuredRights = uiState.featuredRights,
                onViewAppointments = {
                    navController.navigate(CareviaRoute.Appointments.route) {
                        popUpTo(CareviaRoute.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onViewReminders = {
                    navController.navigate(CareviaRoute.Reminders.route) {
                        popUpTo(CareviaRoute.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onViewProfile = {
                    navController.navigate(CareviaRoute.Profile.route) {
                        popUpTo(CareviaRoute.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onViewSeniorRights = {
                    navController.navigate(CareviaRoute.SeniorRights.route) {
                        launchSingleTop = true
                    }
                },
                onViewLegalCategories = {
                    navController.navigate(CareviaRoute.LegalCategories.route) {
                        launchSingleTop = true
                    }
                },
                onViewIndianLaws = {
                    navController.navigate(CareviaRoute.IndianLegalAwareness.route) {
                        launchSingleTop = true
                    }
                },
                onOpenLegalDetail = { categoryId ->
                    navController.navigate(CareviaRoute.LegalDetail.createRoute(categoryId)) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(
            route = CareviaRoute.LegalDetail.route,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId")
            val page = uiState.legalDetailPages.firstOrNull { it.categoryId == categoryId }
                ?: uiState.legalDetailPages.firstOrNull()
            if (page != null) {
                LegalDetailScreen(
                    page = page,
                    onBack = { navController.popBackStack() },
                )
            }
        }
        composable(CareviaRoute.IndianLegalAwareness.route) {
            IndianLegalAwarenessScreen(
                laws = uiState.indianLawGuides,
                onBack = { navController.popBackStack() },
            )
        }
        composable(CareviaRoute.LegalCategories.route) {
            LegalCategoriesScreen(
                categories = uiState.legalCategories,
                onOpenCategoryDetail = { categoryId ->
                    navController.navigate(CareviaRoute.LegalDetail.createRoute(categoryId)) {
                        launchSingleTop = true
                    }
                },
                onBack = { navController.popBackStack() },
            )
        }
        composable(CareviaRoute.SeniorRights.route) {
            SeniorCitizenRightsScreen(
                rights = uiState.seniorCitizenRights,
                onBack = { navController.popBackStack() },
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
            ProfileScreen(
                patientName = uiState.summary.patientName,
                patientEmail = uiState.currentUserEmail,
                upcomingCount = uiState.summary.upcomingCount,
                activeReminders = uiState.summary.activeReminders,
                accountSettings = uiState.accountSettings,
                onUpdateName = viewModel::updateProfileName,
                onChangePassword = viewModel::changePassword,
                onUpdateSettings = viewModel::updateAccountSettings,
                onLogout = {
                    viewModel.logout()
                    navController.navigate(CareviaRoute.Login.route) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                    }
                },
            )
        }
    }
}
