package com.charan.unloop.presentation.settings

import androidx.compose.ui.graphics.Color
import com.charan.unloop.data.model.ThemeOptions
import com.charan.unloop.data.model.TimeFormatOptions
import com.charan.unloop.presentation.theme.defaultSeedColor
import com.charan.unloop.presentation.theme.seedColors

data class SettingsState(
    val is24Hour: Boolean = false,
    val timeFormat: TimeFormatOptions = TimeFormatOptions.SYSTEM_DEFAULT,
    val theme: ThemeOptions = ThemeOptions.SYSTEM_DEFAULT,
    val isDynamicColorsEnabled: Boolean = true,
    val isAmoledThemeEnabled: Boolean = false,
    val isHapticsEnabled: Boolean = true,
    val appVersion : String = "",
    val isExportingData : Boolean = false,
    val isImportingData : Boolean = false,
    val seedColor: Color = defaultSeedColor,
    val themeColors : List<Color> = seedColors
)


