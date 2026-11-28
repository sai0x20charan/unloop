package com.charan.unloop.presentation.settings.components

import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.charan.unloop.presentation.common.components.CustomSegmentedListItem
import com.charan.unloop.presentation.theme.IndexItem

@Composable
fun SettingsSwitchItem(
    modifier: Modifier = Modifier,
            title: String,
    index: IndexItem,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    leadingIcon: ImageVector,
    supportingContent : @Composable (() -> Unit)? = null,
) {
    CustomSegmentedListItem(
        indexItem = index,
        headLineContent = {
            Text(title)
        },
        trailingContent = {
            Switch(
                checked = isChecked,
                onCheckedChange = onCheckedChange
            )
        },
        leadingContent = {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null
            )
        },
        onClick = {
            onCheckedChange(!isChecked)
        },
        supportingContent = supportingContent
    )
}
