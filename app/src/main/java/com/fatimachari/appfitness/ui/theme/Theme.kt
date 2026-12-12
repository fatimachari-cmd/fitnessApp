package com.fatimachari.appfitness.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = lightColorScheme(
    primary = Clay,
    onPrimary = Color.White,
    primaryContainer = Sand,
    onPrimaryContainer = Espresso,
    secondary = ClayDark,
    onSecondary = Color.White,
    secondaryContainer = ClayLight,
    onSecondaryContainer = Espresso,
    tertiary = Espresso,
    onTertiary = Color.White,
    background = Bone,
    onBackground = Espresso,
    surface = Bone,
    onSurface = Espresso,
    surfaceVariant = Sand,
    onSurfaceVariant = TextSoft,
    surfaceContainer = Color.White,
    surfaceContainerHigh = Sand,
    surfaceContainerHighest = Sand,
    outline = Clay
)

@Composable
fun AppFitnessTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}
