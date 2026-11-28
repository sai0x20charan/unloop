package com.charan.unloop.data.repository

import androidx.compose.ui.graphics.Color
import com.charan.unloop.data.model.ThemeOptions
import com.charan.unloop.data.model.TimeFormatOptions
import kotlinx.coroutines.flow.Flow

interface DataStoreRepository {
    val timeFormat: Flow<TimeFormatOptions>
    val is24Hour: Flow<Boolean>

    suspend fun setTimeFormat(format: TimeFormatOptions)

    val isOnboardingCompleted: Flow<Boolean>

    suspend fun setOnboardingCompleted(completed: Boolean)

    suspend fun setTheme(theme: ThemeOptions)

    val theme: Flow<ThemeOptions>

    suspend fun setDynamicColorsEnabled(isEnabled: Boolean)

    val isDynamicColorsEnabled: Flow<Boolean>


    suspend fun setSeedColor(color : Color)

    val seedColor : Flow<Color>

    suspend fun setAmoledThemeEnabled(isEnabled: Boolean)

    val isAmoledThemeEnabled: Flow<Boolean>

    suspend fun setHapticsEnabled(isEnabled: Boolean)

    val isHapticsEnabled : Flow<Boolean>
}
