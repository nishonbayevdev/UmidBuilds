package com.example.umidbuilds

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Blue = Color(0xFF0A63E6)
val BlueDark = Color(0xFF1B62D0)
val BlueLight = Color(0xFF2B84F0)
val SoftBlue = Color(0xFFEEF4FB)
val TextGray = Color(0xFF777777)
val Danger = Color(0xFFD93025)
val Success = Color(0xFF1FA463)

@Composable
fun UmidTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue,
            onPrimary = Color.White,
            background = Color.White,
            surface = Color.White
        ),
        content = content
    )
}
