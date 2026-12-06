package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = NavyDeep,
    onPrimary = Color.White,
    primaryContainer = NavyContainer,
    onPrimaryContainer = NavyDeep,
    secondary = TealPrimary,
    onSecondary = Color.White,
    secondaryContainer = TealLightContainer,
    onSecondaryContainer = Color(0xFF064241),
    tertiary = SubjectMathLight,
    onTertiary = Color.White,
    background = AlabasterBg,
    onBackground = OnSurfaceDarkText,
    surface = SurfaceWhite,
    onSurface = OnSurfaceDarkText,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceMutedText,
    outline = OutlineLight,
    outlineVariant = Color(0xFFE2E8F0),
    error = ErrorCrimson,
    onError = Color.White,
    errorContainer = ErrorCrimsonBgLight,
    onErrorContainer = ErrorCrimson
)

private val DarkColorScheme = darkColorScheme(
    primary = TealBright,
    onPrimary = Color(0xFF042F2E),
    primaryContainer = TealDarkContainer,
    onPrimaryContainer = Color(0xFF99F6E4),
    secondary = SubjectPhysicsDark,
    onSecondary = Color(0xFF082032),
    secondaryContainer = Color(0xFF173654),
    onSecondaryContainer = Color(0xFFBAE6FD),
    tertiary = SubjectMathDark,
    onTertiary = Color(0xFF1E194D),
    background = BgDark,
    onBackground = OnDarkText,
    surface = SurfaceDark,
    onSurface = OnDarkText,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnDarkMutedText,
    outline = OutlineDark,
    outlineVariant = Color(0xFF24344D),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
    errorContainer = ErrorCrimsonBgDark,
    onErrorContainer = Color(0xFFFCA5A5)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun Study30Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
