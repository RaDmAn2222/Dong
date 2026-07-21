package com.radman2222.dong.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme

val MaterialTheme.extraColors
    @Composable
    get() = LocalDongExtraColors.current

@Immutable
data class DongExtraColors(
    val dongNavy300: Color,
    val disabled: Color
)

val LocalDongExtraColors = staticCompositionLocalOf {
    DongExtraColors(
        dongNavy300 = Color.Unspecified,
        disabled = Color.Unspecified
    )
}

