package com.radman2222.dong.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val DongColorScheme = lightColorScheme(

    // ------------------------------------------------------------------
    // Brand
    // ------------------------------------------------------------------

    primary = DongNavy,
    onPrimary = Surface,

    secondary = DongGreen,
    onSecondary = Surface,

    tertiary = InfoBlue,
    onTertiary = Surface,

    // ------------------------------------------------------------------
    // Containers
    // ------------------------------------------------------------------

    primaryContainer = DongNavy100,
    onPrimaryContainer = DongNavy900,

    secondaryContainer = DongGreen100,
    onSecondaryContainer = DongGreen900,

    tertiaryContainer = InfoContainer,
    onTertiaryContainer = InfoBlue,

    // ------------------------------------------------------------------
    // Background & Surface
    // ------------------------------------------------------------------

    background = Background,
    onBackground = TextPrimary,

    surface = Surface,
    onSurface = TextPrimary,

    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = TextSecondary,

    surfaceTint = DongNavy,

    // ------------------------------------------------------------------
    // Outline
    // ------------------------------------------------------------------

    outline = Outline,
    outlineVariant = OutlineVariant,

    // ------------------------------------------------------------------
    // Error
    // ------------------------------------------------------------------

    error = ErrorRed,
    onError = Surface,

    errorContainer = ErrorContainer,
    onErrorContainer = ErrorRed,

    // ------------------------------------------------------------------
    // Inverse
    // ------------------------------------------------------------------

    inverseSurface = DongNavy,
    inverseOnSurface = Surface,

    inversePrimary = DongNavy300,

    // ------------------------------------------------------------------
    // Scrim
    // ------------------------------------------------------------------

    scrim = Scrim
)

private val DongDarkColorScheme = darkColorScheme(

    // Brand
    primary = Color.White,
    onPrimary = DarkDongNavyLight,
    primaryContainer = DarkDongNavy500,
    onPrimaryContainer = DarkTextPrimary,

    secondary = DarkDongGreen,
    onSecondary = Color.Black,
    secondaryContainer = DarkSuccessContainer,
    onSecondaryContainer = DarkDongGreen100,

    tertiary = DarkInfoBlue,
    onTertiary = Color.Black,
    tertiaryContainer = DarkInfoContainer,
    onTertiaryContainer = DarkInfoBlue,

    // Backgrounds
    background = DarkBackground,
    onBackground = DarkTextPrimary,

    surface = DarkSurface,
    onSurface = DarkTextPrimary,

    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,

    // Error
    error = DarkErrorRed,
    onError = Color.Black,
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkErrorRed,

    // Borders
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,

    // Misc
    scrim = DarkScrim
)

private val DongExtraColorScheme = DongExtraColors(
    dongNavy300 = DongNavy300,
    disabled = Disabled
)

val DongDarkExtraColorScheme = DongExtraColors(
    dongNavy300 = DarkDongNavy300,
    disabled = DarkDisabled
)

@Composable
fun DongTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DongDarkColorScheme
    } else {
        DongColorScheme
    }

    val extraColors = if (darkTheme) {
        DongDarkExtraColorScheme
    } else {
        DongExtraColorScheme
    }

    CompositionLocalProvider(
        LocalDongExtraColors provides extraColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}