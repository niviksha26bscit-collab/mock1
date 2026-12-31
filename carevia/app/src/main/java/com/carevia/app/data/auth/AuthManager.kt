package com.carevia.app.data.auth

import android.content.Context
import java.security.SecureRandom

sealed class AuthResult {
    data class Success(val fullName: String, val email: String) : AuthResult()
    data class Error(val message: String) : AuthResult()
}

sealed class PasswordResetRequestResult {
    data class Success(
        val email: String,
        val resetCode: String,
        val expiresAtMillis: Long,
    ) : PasswordResetRequestResult()

    data class Error(val message: String) : PasswordResetRequestResult()
}

data class UserSession(
    val isLoggedIn: Boolean,
    val fullName: String,
    val email: String,
)

data class AccountSettings(
    val appointmentNotificationsEnabled: Boolean = true,
    val medicationAlertsEnabled: Boolean = true,
    val emailUpdatesEnabled: Boolean = false,
)

/**
 * Local authentication and session persistence backed by private SharedPreferences
 * with salted PBKDF2 password hashes.
 */
class AuthManager(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun register(fullName: String, email: String, password: String): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        val trimmedName = fullName.trim()

        if (prefs.contains(keyHash(normalizedEmail))) {
            return AuthResult.Error("An account with this email already exists.")
        }

        val salt = PasswordHasher.generateSalt()
        val hash = PasswordHasher.hashPassword(password, salt)

        prefs.edit()
            .putString(keyName(normalizedEmail), trimmedName)
            .putString(keySalt(normalizedEmail), salt)
            .putString(keyHash(normalizedEmail), hash)
            .putBoolean(KEY_LOGGED_IN, true)
            .putString(KEY_SESSION_EMAIL, normalizedEmail)
            .apply()

        return AuthResult.Success(fullName = trimmedName, email = normalizedEmail)
    }

    fun login(email: String, password: String): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        val salt = prefs.getString(keySalt(normalizedEmail), null)
        val storedHash = prefs.getString(keyHash(normalizedEmail), null)
        val fullName = prefs.getString(keyName(normalizedEmail), null)

        if (salt == null || storedHash == null || fullName == null) {
            return AuthResult.Error("No account found for this email. Please register first.")
        }

        if (!PasswordHasher.verifyPassword(password, salt, storedHash)) {
            return AuthResult.Error("Incorrect password. Please try again.")
        }

        prefs.edit()
            .putBoolean(KEY_LOGGED_IN, true)
            .putString(KEY_SESSION_EMAIL, normalizedEmail)
            .apply()

        return AuthResult.Success(fullName = fullName, email = normalizedEmail)
    }

    fun logout() {
        prefs.edit()
            .putBoolean(KEY_LOGGED_IN, false)
            .remove(KEY_SESSION_EMAIL)
            .apply()
    }

    fun requestPasswordReset(email: String): PasswordResetRequestResult {
        val normalizedEmail = email.trim().lowercase()
        if (!prefs.contains(keyHash(normalizedEmail))) {
            return PasswordResetRequestResult.Error("No account found for this email. Please check and try again.")
        }

        val resetCode = String.format("%06d", SecureRandom().nextInt(1_000_000))
        val salt = PasswordHasher.generateSalt()
        val codeHash = PasswordHasher.hashPassword(resetCode, salt)
        val expiresAt = System.currentTimeMillis() + RESET_CODE_EXPIRY_MS

        prefs.edit()
            .putString(keyResetSalt(normalizedEmail), salt)
            .putString(keyResetHash(normalizedEmail), codeHash)
            .putLong(keyResetExpiry(normalizedEmail), expiresAt)
            .putInt(keyResetAttempts(normalizedEmail), 0)
            .apply()

        return PasswordResetRequestResult.Success(
            email = normalizedEmail,
            resetCode = resetCode,
            expiresAtMillis = expiresAt,
        )
    }

    fun resetPasswordWithCode(email: String, code: String, newPassword: String): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        val trimmedCode = code.trim()

        val fullName = prefs.getString(keyName(normalizedEmail), null)
        if (fullName == null || !prefs.contains(keyHash(normalizedEmail))) {
            return AuthResult.Error("No account found for this email.")
        }

        val salt = prefs.getString(keyResetSalt(normalizedEmail), null)
        val expectedHash = prefs.getString(keyResetHash(normalizedEmail), null)
        val expiresAt = prefs.getLong(keyResetExpiry(normalizedEmail), 0L)
        val attempts = prefs.getInt(keyResetAttempts(normalizedEmail), 0)

        if (salt == null || expectedHash == null || expiresAt == 0L) {
            return AuthResult.Error("No active recovery request found. Please request a new code.")
        }

        if (System.currentTimeMillis() > expiresAt) {
            clearResetToken(normalizedEmail)
            return AuthResult.Error("This recovery code has expired. Please request a new one.")
        }

        if (attempts >= MAX_RESET_ATTEMPTS) {
            clearResetToken(normalizedEmail)
            return AuthResult.Error("Too many incorrect attempts. Please request a new recovery code.")
        }

        if (!PasswordHasher.verifyPassword(trimmedCode, salt, expectedHash)) {
            val updatedAttempts = attempts + 1
            if (updatedAttempts >= MAX_RESET_ATTEMPTS) {
                clearResetToken(normalizedEmail)
                return AuthResult.Error("Too many incorrect attempts. Please request a new recovery code.")
            }
            prefs.edit().putInt(keyResetAttempts(normalizedEmail), updatedAttempts).apply()
            val remaining = MAX_RESET_ATTEMPTS - updatedAttempts
            return AuthResult.Error("Invalid recovery code. $remaining attempt${if (remaining == 1) "" else "s"} remaining.")
        }

        val newSalt = PasswordHasher.generateSalt()
        val newHash = PasswordHasher.hashPassword(newPassword, newSalt)

        prefs.edit()
            .putString(keySalt(normalizedEmail), newSalt)
            .putString(keyHash(normalizedEmail), newHash)
            .remove(keyResetSalt(normalizedEmail))
            .remove(keyResetHash(normalizedEmail))
            .remove(keyResetExpiry(normalizedEmail))
            .remove(keyResetAttempts(normalizedEmail))
            .apply()

        return AuthResult.Success(fullName = fullName, email = normalizedEmail)
    }

    private fun clearResetToken(normalizedEmail: String) {
        prefs.edit()
            .remove(keyResetSalt(normalizedEmail))
            .remove(keyResetHash(normalizedEmail))
            .remove(keyResetExpiry(normalizedEmail))
            .remove(keyResetAttempts(normalizedEmail))
            .apply()
    }

    fun getSession(): UserSession {
        val loggedIn = prefs.getBoolean(KEY_LOGGED_IN, false)
        val email = prefs.getString(KEY_SESSION_EMAIL, null)
        val name = if (email != null) prefs.getString(keyName(email), null) else null

        return if (loggedIn && email != null && name != null) {
            UserSession(isLoggedIn = true, fullName = name, email = email)
        } else {
            UserSession(isLoggedIn = false, fullName = "Alex", email = "")
        }
    }

    fun updateFullName(email: String, newFullName: String): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        val trimmedName = newFullName.trim()
        if (trimmedName.isEmpty()) {
            return AuthResult.Error("Please enter your full name.")
        }
        if (normalizedEmail.isEmpty() || !prefs.contains(keyHash(normalizedEmail))) {
            return AuthResult.Error("Account not found.")
        }
        prefs.edit()
            .putString(keyName(normalizedEmail), trimmedName)
            .apply()
        return AuthResult.Success(fullName = trimmedName, email = normalizedEmail)
    }

    fun changePassword(email: String, currentPassword: String, newPassword: String): AuthResult {
        val normalizedEmail = email.trim().lowercase()
        val salt = prefs.getString(keySalt(normalizedEmail), null)
        val storedHash = prefs.getString(keyHash(normalizedEmail), null)
        val fullName = prefs.getString(keyName(normalizedEmail), null)

        if (salt == null || storedHash == null || fullName == null) {
            return AuthResult.Error("Account not found.")
        }

        if (!PasswordHasher.verifyPassword(currentPassword, salt, storedHash)) {
            return AuthResult.Error("Current password is incorrect.")
        }

        if (newPassword.length < 6) {
            return AuthResult.Error("New password must be at least 6 characters.")
        }

        val newSalt = PasswordHasher.generateSalt()
        val newHash = PasswordHasher.hashPassword(newPassword, newSalt)

        prefs.edit()
            .putString(keySalt(normalizedEmail), newSalt)
            .putString(keyHash(normalizedEmail), newHash)
            .apply()

        return AuthResult.Success(fullName = fullName, email = normalizedEmail)
    }

    fun getAccountSettings(email: String): AccountSettings {
        val normalizedEmail = email.trim().lowercase()
        if (normalizedEmail.isEmpty()) return AccountSettings()
        return AccountSettings(
            appointmentNotificationsEnabled = prefs.getBoolean(keySettingAppointments(normalizedEmail), true),
            medicationAlertsEnabled = prefs.getBoolean(keySettingMedications(normalizedEmail), true),
            emailUpdatesEnabled = prefs.getBoolean(keySettingEmailUpdates(normalizedEmail), false),
        )
    }

    fun saveAccountSettings(email: String, settings: AccountSettings) {
        val normalizedEmail = email.trim().lowercase()
        if (normalizedEmail.isEmpty()) return
        prefs.edit()
            .putBoolean(keySettingAppointments(normalizedEmail), settings.appointmentNotificationsEnabled)
            .putBoolean(keySettingMedications(normalizedEmail), settings.medicationAlertsEnabled)
            .putBoolean(keySettingEmailUpdates(normalizedEmail), settings.emailUpdatesEnabled)
            .apply()
    }

    private fun keyName(email: String) = "user_${email}_name"
    private fun keySalt(email: String) = "user_${email}_salt"
    private fun keyHash(email: String) = "user_${email}_hash"
    private fun keyResetSalt(email: String) = "reset_${email}_salt"
    private fun keyResetHash(email: String) = "reset_${email}_hash"
    private fun keyResetExpiry(email: String) = "reset_${email}_expires_at"
    private fun keyResetAttempts(email: String) = "reset_${email}_attempts"
    private fun keySettingAppointments(email: String) = "settings_${email}_appointments"
    private fun keySettingMedications(email: String) = "settings_${email}_medications"
    private fun keySettingEmailUpdates(email: String) = "settings_${email}_email_updates"

    companion object {
        private const val PREFS_NAME = "carevia_auth_prefs"
        private const val KEY_LOGGED_IN = "session_logged_in"
        private const val KEY_SESSION_EMAIL = "session_email"
        private const val RESET_CODE_EXPIRY_MS = 10 * 60 * 1000L // 10 minutes
        private const val MAX_RESET_ATTEMPTS = 5
    }
}
