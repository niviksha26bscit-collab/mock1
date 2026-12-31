package com.carevia.app.ui.screens

import android.content.Intent
import android.net.Uri
import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Key
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MarkEmailRead
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carevia.app.ui.components.CareviaCard
import com.carevia.app.ui.components.PrimaryActionButton
import com.carevia.app.ui.theme.CareviaPrimary
import com.carevia.app.ui.theme.CareviaPrimaryContainer
import com.carevia.app.ui.theme.CareviaTheme
import com.carevia.app.ui.theme.StatusCompletedBg
import com.carevia.app.ui.theme.StatusCompletedText

@Composable
fun ForgotPasswordScreen(
    resetEmail: String,
    resetCodeSent: Boolean,
    resetMessage: String?,
    demoResetCode: String?,
    passwordResetSuccess: Boolean,
    authError: String?,
    onRequestReset: (email: String) -> Boolean,
    onResetPassword: (email: String, code: String, newPassword: String) -> Boolean,
    onChangeEmail: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onClearError: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    var email by rememberSaveable { mutableStateOf(resetEmail) }
    var code by rememberSaveable { mutableStateOf("") }
    var newPassword by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var newPasswordVisible by rememberSaveable { mutableStateOf(false) }
    var confirmPasswordVisible by rememberSaveable { mutableStateOf(false) }

    var emailError by rememberSaveable { mutableStateOf<String?>(null) }
    var codeError by rememberSaveable { mutableStateOf<String?>(null) }
    var passwordError by rememberSaveable { mutableStateOf<String?>(null) }
    var confirmPasswordError by rememberSaveable { mutableStateOf<String?>(null) }

    fun validateAndSendCode() {
        onClearError()
        val trimmedEmail = email.trim()
        emailError = when {
            trimmedEmail.isEmpty() -> "Please enter your email address."
            !Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() -> "Please enter a valid email address."
            else -> null
        }

        if (emailError == null) {
            if (onRequestReset(trimmedEmail)) {
                code = ""
                codeError = null
                passwordError = null
                confirmPasswordError = null
            }
        }
    }

    fun validateAndResetPassword() {
        onClearError()
        val targetEmail = resetEmail.ifBlank { email.trim() }
        val trimmedCode = code.trim()

        codeError = when {
            trimmedCode.isEmpty() -> "Please enter the 6-digit recovery code."
            trimmedCode.length != 6 || !trimmedCode.all { it.isDigit() } -> "Enter a valid 6-digit numeric code."
            else -> null
        }
        passwordError = when {
            newPassword.isEmpty() -> "Please enter a new password."
            newPassword.length < 6 -> "Password must be at least 6 characters."
            else -> null
        }
        confirmPasswordError = when {
            confirmPassword.isEmpty() -> "Please confirm your new password."
            confirmPassword != newPassword -> "Passwords do not match."
            else -> null
        }

        if (codeError == null && passwordError == null && confirmPasswordError == null) {
            onResetPassword(targetEmail, trimmedCode, newPassword)
        }
    }

    fun openEmailApp(recipient: String, recoveryCode: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$recipient")
            putExtra(Intent.EXTRA_SUBJECT, "Carevia Password Recovery Code")
            putExtra(
                Intent.EXTRA_TEXT,
                "Hello,\n\nYour Carevia password recovery code is: $recoveryCode\n\nThis code will expire in 10 minutes.\n\nIf you did not request this, you can safely ignore this email.",
            )
        }
        runCatching { context.startActivity(intent) }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            modifier = Modifier.size(68.dp),
            shape = RoundedCornerShape(20.dp),
            color = if (passwordResetSuccess) StatusCompletedBg else CareviaPrimaryContainer,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = when {
                        passwordResetSuccess -> Icons.Outlined.CheckCircle
                        resetCodeSent -> Icons.Outlined.MarkEmailRead
                        else -> Icons.Outlined.Key
                    },
                    contentDescription = null,
                    tint = if (passwordResetSuccess) StatusCompletedText else CareviaPrimary,
                    modifier = Modifier.size(34.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = when {
                passwordResetSuccess -> "Password Updated"
                resetCodeSent -> "Check Your Email"
                else -> "Forgot Password"
            },
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )
        Text(
            text = when {
                passwordResetSuccess -> "Your account is ready to use with your new password."
                resetCodeSent -> "Enter the 6-digit recovery code sent to your email."
                else -> "Enter your registered email to receive a recovery code."
            },
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp),
        )

        Spacer(modifier = Modifier.height(24.dp))

        CareviaCard {
            when {
                passwordResetSuccess -> {
                    Surface(
                        color = StatusCompletedBg,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = resetMessage
                                ?: "Your password has been updated. You can now log in with your new password.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = StatusCompletedText,
                            modifier = Modifier.padding(14.dp),
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    PrimaryActionButton(
                        text = "Back to Log In",
                        onClick = onNavigateToLogin,
                    )
                }

                !resetCodeSent -> {
                    if (authError != null) {
                        Text(
                            text = authError,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(bottom = 12.dp),
                        )
                    }

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            if (emailError != null) emailError = null
                            if (authError != null) onClearError()
                        },
                        label = { Text("Email Address") },
                        placeholder = { Text("you@example.com") },
                        leadingIcon = { Icon(Icons.Outlined.Email, contentDescription = null) },
                        isError = emailError != null,
                        supportingText = { emailError?.let { Text(it) } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Done,
                        ),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    PrimaryActionButton(
                        text = "Send Recovery Code",
                        onClick = ::validateAndSendCode,
                    )
                }

                else -> {
                    if (resetMessage != null) {
                        Surface(
                            color = CareviaPrimaryContainer.copy(alpha = 0.7f),
                            shape = MaterialTheme.shapes.medium,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = resetMessage,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                                if (demoResetCode != null) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "Local demo code: $demoResetCode",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = CareviaPrimary,
                                    )
                                    Text(
                                        text = "No email server is configured in this offline build, so the code is previewed here and stored securely as a salted hash.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(top = 2.dp),
                                    )
                                }
                            }
                        }
                    }

                    if (demoResetCode != null) {
                        OutlinedButton(
                            onClick = { openEmailApp(resetEmail.ifBlank { email.trim() }, demoResetCode) },
                            shape = MaterialTheme.shapes.medium,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Email,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Open Email App")
                        }
                    }

                    if (authError != null) {
                        Text(
                            text = authError,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(bottom = 12.dp),
                        )
                    }

                    OutlinedTextField(
                        value = code,
                        onValueChange = { input ->
                            val digitsOnly = input.filter { it.isDigit() }.take(6)
                            code = digitsOnly
                            if (codeError != null) codeError = null
                            if (authError != null) onClearError()
                        },
                        label = { Text("6-Digit Recovery Code") },
                        placeholder = { Text("123456") },
                        leadingIcon = { Icon(Icons.Outlined.Key, contentDescription = null) },
                        isError = codeError != null,
                        supportingText = { codeError?.let { Text(it) } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next,
                        ),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = {
                            newPassword = it
                            if (passwordError != null) passwordError = null
                        },
                        label = { Text("New Password") },
                        placeholder = { Text("Minimum 6 characters") },
                        leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = null) },
                        trailingIcon = {
                            IconButton(onClick = { newPasswordVisible = !newPasswordVisible }) {
                                Icon(
                                    imageVector = if (newPasswordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                    contentDescription = if (newPasswordVisible) "Hide password" else "Show password",
                                )
                            }
                        },
                        visualTransformation = if (newPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        isError = passwordError != null,
                        supportingText = { passwordError?.let { Text(it) } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Next,
                        ),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = {
                            confirmPassword = it
                            if (confirmPasswordError != null) confirmPasswordError = null
                        },
                        label = { Text("Confirm New Password") },
                        placeholder = { Text("Re-enter your new password") },
                        leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = null) },
                        trailingIcon = {
                            IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                Icon(
                                    imageVector = if (confirmPasswordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                    contentDescription = if (confirmPasswordVisible) "Hide password" else "Show password",
                                )
                            }
                        },
                        visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        isError = confirmPasswordError != null,
                        supportingText = { confirmPasswordError?.let { Text(it) } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done,
                        ),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    PrimaryActionButton(
                        text = "Reset Password",
                        onClick = ::validateAndResetPassword,
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        TextButton(onClick = {
                            onClearError()
                            onChangeEmail()
                        }) {
                            Text("Change Email")
                        }
                        TextButton(onClick = {
                            onClearError()
                            onRequestReset(resetEmail.ifBlank { email.trim() })
                        }) {
                            Text("Resend Code")
                        }
                    }
                }
            }
        }

        if (!passwordResetSuccess) {
            Spacer(modifier = Modifier.height(12.dp))

            TextButton(onClick = onNavigateToLogin) {
                Text(
                    text = "Remember your password? Log In",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ForgotPasswordScreenPreview() {
    CareviaTheme {
        ForgotPasswordScreen(
            resetEmail = "",
            resetCodeSent = false,
            resetMessage = null,
            demoResetCode = null,
            passwordResetSuccess = false,
            authError = null,
            onRequestReset = { true },
            onResetPassword = { _, _, _ -> true },
            onChangeEmail = {},
            onNavigateToLogin = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ForgotPasswordScreenCodeSentPreview() {
    CareviaTheme {
        ForgotPasswordScreen(
            resetEmail = "alex@example.com",
            resetCodeSent = true,
            resetMessage = "A 6-digit recovery code has been prepared for alex@example.com. It expires in 10 minutes.",
            demoResetCode = "482910",
            passwordResetSuccess = false,
            authError = null,
            onRequestReset = { true },
            onResetPassword = { _, _, _ -> true },
            onChangeEmail = {},
            onNavigateToLogin = {},
        )
    }
}
