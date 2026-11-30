
package com.example.seatspot.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val SeatSpotColorScheme = lightColorScheme(
    primary = SeatSpotPrimary,
    onPrimary = SeatSpotOnPrimary,

    background = SeatSpotBackground,
    onBackground = SeatSpotText,

    surface = SeatSpotSurface,
    onSurface = SeatSpotText,

    secondary = SeatSpotTeal,
    onSecondary = Color.White,

    error = SeatSpotError
)

@Composable
fun SeatSpotTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SeatSpotColorScheme,
        content = content
    )
}
