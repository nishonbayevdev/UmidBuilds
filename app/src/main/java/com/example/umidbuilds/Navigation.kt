package com.example.umidbuilds

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

enum class Screen { SPLASH, SIGNUP, OTP, MAIN, DETAIL }

@Composable
fun AppRoot() {
    var screen by rememberSaveable { mutableStateOf(Screen.SPLASH) }
    var phone by rememberSaveable { mutableStateOf("") }
    var selectedId by rememberSaveable { mutableStateOf(0) }

    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        AnimatedContent(
            targetState = screen,
            transitionSpec = { fadeIn(tween(350)) togetherWith fadeOut(tween(250)) },
            label = "screens"
        ) { target ->
            when (target) {
                Screen.SPLASH -> SplashScreen(onStart = { screen = Screen.SIGNUP })
                Screen.SIGNUP -> SignUpScreen(onSubmit = {
                    phone = it
                    screen = Screen.OTP
                })
                Screen.OTP -> OtpScreen(
                    phone = phone,
                    onVerified = { screen = Screen.MAIN },
                    onBack = { screen = Screen.SIGNUP }
                )
                Screen.MAIN -> MainShell(
                    phone = phone,
                    onOpenListing = {
                        selectedId = it
                        screen = Screen.DETAIL
                    },
                    onLogout = {
                        phone = ""
                        screen = Screen.SIGNUP
                    }
                )
                Screen.DETAIL -> DetailScreen(
                    listing = sampleListings.firstOrNull { it.id == selectedId } ?: sampleListings.first(),
                    onBack = { screen = Screen.MAIN }
                )
            }
        }
    }
}
