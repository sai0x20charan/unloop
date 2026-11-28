package com.charan.unloop.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.charan.unloop.core.utils.isAndroid12OrAbove
import com.charan.unloop.data.model.ThemeOptions
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.material3.rememberDynamicColorScheme

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

val defaultSeedColor = Color(0xFF35693E)

val seedColors = listOf(
    defaultSeedColor,
    Color(0xFFEF5350), // Red
    Color(0xFFFF8075), // Coral
    Color(0xFFEC7099), // Rose
    Color(0xFFE879C6), // Pink
    Color(0xFFAB7CE8), // Purple
    Color(0xFFC4A1F0), // Lavender
    Color(0xFF8585E8), // Indigo
    Color(0xFF6699F5), // Blue
    Color(0xFF70B8F5), // Sky
    Color(0xFF4DC5DB), // Cyan
    Color(0xFF42B8AC), // Teal
    Color(0xFF78D6B0), // Mint
    Color(0xFF70BE79), // Green
    Color(0xFFA3BD91), // Sage
    Color(0xFFB6CD65), // Lime
    Color(0xFFE8C65C), // Yellow
    Color(0xFFF5B942), // Amber
    Color(0xFFF5A267), // Orange
    Color(0xFFFFB49A), // Peach
    Color(0xFFCE8874), // Terracotta
    Color(0xFFB18A72), // Brown
    Color(0xFFD6BE9C), // Sand
    Color(0xFF8296B0), // Slate
    Color(0xFF9CA3AF)  // Gray
)

@Composable
fun ThemeOptions.isDarkTheme(): Boolean = when (this) {
    ThemeOptions.DARK -> true
    ThemeOptions.LIGHT -> false
    ThemeOptions.SYSTEM_DEFAULT -> isSystemInDarkTheme()
}

@Composable
fun UnloopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    seedColor: Color = defaultSeedColor,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    amoled: Boolean = false,
    content: @Composable () -> Unit
) {
    SetSystemBars(darkTheme)

    val useSystemDynamic = dynamicColor && isAndroid12OrAbove()
    val baseColorScheme = when {
        useSystemDynamic -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> darkScheme
        else -> lightScheme
    }

    val isAmoledDark = amoled && darkTheme

    val dynamicColorScheme = rememberDynamicColorScheme(
        seedColor = if (useSystemDynamic) baseColorScheme.primary else seedColor,
        isDark = darkTheme,
        isAmoled = isAmoledDark
    )

    val scheme = when {
        useSystemDynamic && !isAmoledDark -> baseColorScheme
        !useSystemDynamic && seedColor == defaultSeedColor && !isAmoledDark -> baseColorScheme
        else -> dynamicColorScheme
    }

    MaterialExpressiveTheme(
        colorScheme = scheme,
        typography = Typography,
        motionScheme = MotionScheme.expressive(),
        content = content
    )
}

@Composable
private fun SetSystemBars(isDarkMode: Boolean) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !isDarkMode
            controller.isAppearanceLightNavigationBars = !isDarkMode
        }
    }
}
