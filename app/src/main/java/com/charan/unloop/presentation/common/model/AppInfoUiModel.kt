package com.charan.unloop.presentation.common.model

import android.graphics.drawable.Drawable

data class AppInfoUiModel(
    val appName: String = "",
    val packageName: String = "",
    val icon: Drawable? = null,
    val category: String = "",
    val isSelected: Boolean = false
)

fun List<AppInfoUiModel>.toggleAppSelection(packageName: String): List<AppInfoUiModel> =
    map { app ->
        if (app.packageName == packageName) app.copy(isSelected = !app.isSelected) else app
    }

fun List<AppInfoUiModel>.toggleSelectAll(
    items: List<AppInfoUiModel> = this
): List<AppInfoUiModel> {
    if (items.isEmpty()) return this
    val targetPackages = items.mapTo(mutableSetOf()) { it.packageName }
    val targetApps = filter { it.packageName in targetPackages }
    if (targetApps.isEmpty()) return this
    val allSelected = targetApps.all { it.isSelected }
    return map { app ->
        if (app.packageName in targetPackages) {
            app.copy(isSelected = !allSelected)
        } else {
            app
        }
    }
}
