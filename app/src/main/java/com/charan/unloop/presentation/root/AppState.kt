package com.charan.unloop.presentation.root

import androidx.compose.ui.graphics.Color
import com.charan.unloop.data.model.ThemeOptions
import com.charan.unloop.presentation.theme.defaultSeedColor

data class AppState(
    val is24Hour: Boolean = false,
    val isLoading: Boolean = true,
    val isOnboardingCompleted: Boolean = true,
    val theme: ThemeOptions = ThemeOptions.SYSTEM_DEFAULT,
    val dynamicColorsEnabled: Boolean = true,
    val isAmoledThemeEnabled: Boolean = false,
    val isHapticsEnabled : Boolean = true,
    val seedColor : Color = defaultSeedColor
)
