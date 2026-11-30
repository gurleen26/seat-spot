
package com.example.seatspot.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.seatspot.data.repository.AuthRepository
import androidx.compose.foundation.layout.width
import com.example.seatspot.R
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import com.example.seatspot.data.GoogleSignInHelper
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var isLoading by rememberSaveable { mutableStateOf(false) }
    var passwordVisible by rememberSaveable {
        mutableStateOf(false)
    }
    var isResettingPassword by rememberSaveable {
        mutableStateOf(false)
    }
    var infoMessage by rememberSaveable { mutableStateOf<String?>(null) }

    val authRepository = AuthRepository()

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // SeatSpot Logo
        Box(
            modifier = Modifier
                .size(88.dp)
                .shadow(8.dp, CircleShape)
                .background(
                    color = Color.White,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_seat_logo),
                contentDescription = "SeatSpot logo",
                modifier = Modifier.size(58.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text(
                text = "Welcome Back",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Log in to find your study seat.",
            fontSize = 16.sp,
            color = Color(0xFF64748B),
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                errorMessage = null
                infoMessage = null
            },
            label = { Text("Email") },
            singleLine = true,
            enabled = !isLoading,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFFCBD5E1),
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                errorMessage = null
                infoMessage = null
            },
            label = { Text("Password") },
            singleLine = true,
            enabled = !isLoading,
            visualTransformation = if (passwordVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                IconButton(onClick = {
                    passwordVisible = !passwordVisible
                }) {
                    Icon(
                        imageVector = if (passwordVisible) {
                            Icons.Default.VisibilityOff
                        } else {
                            Icons.Default.Visibility
                        },
                        contentDescription = if (passwordVisible) {
                            "Hide password"
                        } else {
                            "Show password"
                        }
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFFCBD5E1),
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(
                onClick = {
                    errorMessage = null
                    infoMessage = null

                    val cleanEmail = email.trim()

                    if (!android.util.Patterns.EMAIL_ADDRESS
                            .matcher(cleanEmail).matches()
                    ) {
                        errorMessage = "Please enter a valid email address first."
                    } else {
                        isResettingPassword = true

                        FirebaseAuth.getInstance()
                            .sendPasswordResetEmail(cleanEmail)
                            .addOnSuccessListener {
                                infoMessage = "Password reset email sent. Please check your inbox."
                                isResettingPassword = false
                            }
                            .addOnFailureListener {
                                errorMessage = "Unable to send reset email. Please try again."
                                isResettingPassword = false
                            }
                    }
                },
                enabled = !isLoading && !isResettingPassword
            ) {
                Text(if (isResettingPassword) "Sending..." else "Forgot Password?")
            }
        }

        infoMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {
                val cleanEmail = email.trim()

                when {
                    cleanEmail.isBlank() ->
                        errorMessage = "Please enter your email."

                    !android.util.Patterns.EMAIL_ADDRESS
                        .matcher(cleanEmail).matches() ->
                        errorMessage = "Please enter a valid email address."

                    password.isBlank() ->
                        errorMessage = "Please enter your password."

                    else -> {
                        isLoading = true
                        errorMessage = null

                        authRepository.login(
                            email = cleanEmail,
                            password = password
                        ) { success, error ->
                            isLoading = false

                            if (success) {
                                onLoginClick()
                            } else {
                                errorMessage = getFriendlyLoginError(error)
                            }
                        }
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(24.dp),
                contentAlignment = Alignment.Center
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(19.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Log In")
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                coroutineScope.launch {
                    try {
                        isLoading = true
                        errorMessage = null

                        GoogleSignInHelper.signIn(context)

                        onLoginClick()
                    }
                    catch (e: Exception) {
                        android.util.Log.e(
                            "SeatSpotGoogle",
                            "Google sign-in failed",
                            e
                        )

                        errorMessage = when {
                            e.message?.contains("cancel", ignoreCase = true) == true ->
                                "Google sign-in was cancelled."

                            else ->
                                "Google sign-in failed. Please try again."
                        }
                    }finally {
                        isLoading = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_google),
                    contentDescription = "Google logo",
                    modifier = Modifier.size(30.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text("Continue with Google")
            }
        }

        TextButton(
            onClick = onRegisterClick,
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Don't have an account? Register")
        }
    }
}



private fun getFriendlyLoginError(error: String?): String {
    return when {
        error.isNullOrBlank() ->
            "Something went wrong. Please try again."

        error.contains("no user record", ignoreCase = true) ||
                error.contains("user not found", ignoreCase = true) ->
            "No account found with this email. Please register first."

        error.contains("wrong password", ignoreCase = true) ||
                error.contains("invalid credential", ignoreCase = true) ||
                error.contains("invalid login credentials", ignoreCase = true) ||
                error.contains("malformed", ignoreCase = true) ->
            "Unable to log in. Check your email and password, or register for an account."

        error.contains("too many requests", ignoreCase = true) ->
            "Too many attempts. Please wait a while and try again."

        error.contains("network", ignoreCase = true) ->
            "Please check your internet connection and try again."

        error.contains("user disabled", ignoreCase = true) ->
            "This account is disabled. Please contact support."

        else ->
            "We couldn't log you in. Please try again."
    }
}
