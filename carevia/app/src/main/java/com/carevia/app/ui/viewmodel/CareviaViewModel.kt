package com.carevia.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.carevia.app.data.auth.AccountSettings
import com.carevia.app.data.auth.AuthManager
import com.carevia.app.data.auth.AuthResult
import com.carevia.app.data.auth.PasswordResetRequestResult
import com.carevia.app.data.bookmarks.BookmarkManager
import com.carevia.app.data.repository.CareviaRepository
import com.carevia.app.data.repository.FakeCareviaRepository
import com.carevia.app.ui.state.CareviaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CareviaViewModel(
    application: Application,
) : AndroidViewModel(application) {

    private val repository: CareviaRepository = FakeCareviaRepository()
    private val authManager: AuthManager = AuthManager(application)
    private val bookmarkManager: BookmarkManager = BookmarkManager(application)

    private val initialSession = authManager.getSession()
    private val initialSummary = repository.getCareSummary()

    private val _uiState = MutableStateFlow(
        CareviaUiState(
            isLoggedIn = initialSession.isLoggedIn,
            currentUserEmail = initialSession.email,
            accountSettings = authManager.getAccountSettings(initialSession.email),
            summary = initialSummary.copy(
                patientName = if (initialSession.isLoggedIn) initialSession.fullName else initialSummary.patientName,
            ),
            appointments = repository.getAppointments(),
            reminders = repository.getReminders(),
            legalCategories = repository.getLegalCategories(),
            featuredRights = repository.getFeaturedRights(),
            seniorCitizenRights = repository.getSeniorCitizenRights(),
            indianLawGuides = repository.getIndianLawGuides(),
            legalDetailPages = repository.getLegalDetailPages(),
            quizQuestions = repository.getQuizQuestions(),
            governmentSchemes = repository.getGovernmentSchemes(),
            bookmarkedIds = bookmarkManager.getBookmarkedIds(),
        ),
    )
    val uiState: StateFlow<CareviaUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String): Boolean {
        return when (val result = authManager.login(email, password)) {
            is AuthResult.Success -> {
                _uiState.update { state ->
                    state.copy(
                        isLoggedIn = true,
                        currentUserEmail = result.email,
                        authError = null,
                        accountSettings = authManager.getAccountSettings(result.email),
                        summary = state.summary.copy(patientName = result.fullName),
                    )
                }
                true
            }
            is AuthResult.Error -> {
                _uiState.update { it.copy(authError = result.message) }
                false
            }
        }
    }

    fun register(fullName: String, email: String, password: String): Boolean {
        return when (val result = authManager.register(fullName, email, password)) {
            is AuthResult.Success -> {
                _uiState.update { state ->
                    state.copy(
                        isLoggedIn = true,
                        currentUserEmail = result.email,
                        authError = null,
                        accountSettings = authManager.getAccountSettings(result.email),
                        summary = state.summary.copy(patientName = result.fullName),
                    )
                }
                true
            }
            is AuthResult.Error -> {
                _uiState.update { it.copy(authError = result.message) }
                false
            }
        }
    }

    fun logout() {
        authManager.logout()
        _uiState.update { state ->
            state.copy(
                isLoggedIn = false,
                currentUserEmail = "",
                authError = null,
            )
        }
    }

    fun clearAuthError() {
        _uiState.update { it.copy(authError = null) }
    }

    fun requestPasswordReset(email: String): Boolean {
        return when (val result = authManager.requestPasswordReset(email)) {
            is PasswordResetRequestResult.Success -> {
                _uiState.update { state ->
                    state.copy(
                        authError = null,
                        resetEmail = result.email,
                        resetCodeSent = true,
                        passwordResetSuccess = false,
                        demoResetCode = result.resetCode,
                        resetMessage = "A 6-digit recovery code has been prepared for ${result.email}. It expires in 10 minutes.",
                    )
                }
                true
            }
            is PasswordResetRequestResult.Error -> {
                _uiState.update { it.copy(authError = result.message) }
                false
            }
        }
    }

    fun resetPassword(email: String, code: String, newPassword: String): Boolean {
        return when (val result = authManager.resetPasswordWithCode(email, code, newPassword)) {
            is AuthResult.Success -> {
                _uiState.update { state ->
                    state.copy(
                        authError = null,
                        resetCodeSent = false,
                        demoResetCode = null,
                        passwordResetSuccess = true,
                        resetMessage = "Your password has been updated. You can now log in with your new password.",
                    )
                }
                true
            }
            is AuthResult.Error -> {
                _uiState.update { it.copy(authError = result.message) }
                false
            }
        }
    }

    fun clearPasswordResetState() {
        _uiState.update { state ->
            state.copy(
                authError = null,
                resetEmail = "",
                resetCodeSent = false,
                resetMessage = null,
                demoResetCode = null,
                passwordResetSuccess = false,
            )
        }
    }

    fun changeResetEmail() {
        _uiState.update { state ->
            state.copy(
                authError = null,
                resetCodeSent = false,
                resetMessage = null,
                demoResetCode = null,
                passwordResetSuccess = false,
            )
        }
    }

    fun toggleReminder(reminderId: String) {
        _uiState.update { state ->
            val updatedReminders = state.reminders.map { reminder ->
                if (reminder.id == reminderId) {
                    reminder.copy(isCompleted = !reminder.isCompleted)
                } else {
                    reminder
                }
            }
            state.copy(
                reminders = updatedReminders,
                summary = state.summary.copy(
                    activeReminders = updatedReminders.count { !it.isCompleted },
                ),
            )
        }
    }

    fun updateProfileName(newFullName: String): String? {
        val email = _uiState.value.currentUserEmail
        return when (val result = authManager.updateFullName(email, newFullName)) {
            is AuthResult.Success -> {
                _uiState.update { state ->
                    state.copy(summary = state.summary.copy(patientName = result.fullName))
                }
                null
            }
            is AuthResult.Error -> result.message
        }
    }

    fun changePassword(currentPassword: String, newPassword: String): String? {
        val email = _uiState.value.currentUserEmail
        return when (val result = authManager.changePassword(email, currentPassword, newPassword)) {
            is AuthResult.Success -> null
            is AuthResult.Error -> result.message
        }
    }

    fun updateAccountSettings(transform: (AccountSettings) -> AccountSettings) {
        val email = _uiState.value.currentUserEmail
        val updated = transform(_uiState.value.accountSettings)
        authManager.saveAccountSettings(email, updated)
        _uiState.update { it.copy(accountSettings = updated) }
    }

    fun toggleBookmark(bookmarkKey: String) {
        val updated = bookmarkManager.toggleBookmark(bookmarkKey)
        _uiState.update { it.copy(bookmarkedIds = updated) }
    }
}
