package com.example.duitnowwallet.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    background = Color(0xFF111114),
    surface = Color(0xFF1C1C22),
    primary = Color(0xFFB4C5FF),
    onPrimary = Color.Black,
    secondary = Color(0xFFED2C67)
)

@Composable
fun DuitNowQRWalletTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
