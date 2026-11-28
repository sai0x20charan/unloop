package com.charan.unloop.presentation.settings.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.ToggleButtonShapes
import androidx.compose.material3.toPath
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.graphics.shapes.Morph
import com.charan.unloop.presentation.theme.seedColors

@Composable
fun SeedColorPicker(
    colors : List<Color>,
    selectedColor : Color,
    onColorSelect : (Color) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp)
    ) {
        itemsIndexed(
            colors,
            key = { index, color -> "$index-${color.hashCode()}" }
        ) { index , color ->
            ColorItem(
                color = color,
                isSelected = color == selectedColor,
                onClick = {
                    onColorSelect(color)
                }
            )

        }
    }
}

@Composable
fun ColorItem(
    color: Color,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    ToggleButton(
        modifier = Modifier.size(40.dp).padding(3.dp),
        checked = isSelected,
        onCheckedChange = { onClick() },

        colors = ToggleButtonDefaults.colors(
            containerColor = color,
            checkedContainerColor = color
        ),
        contentPadding = PaddingValues(4.dp),
        shapes = ToggleButtonShapes(
            shape = CircleShape,
            pressedShape = ToggleButtonDefaults.pressedShape,
            checkedShape = MaterialShapes.Cookie9Sided.toShape()
        )
    ) {
        if (isSelected) {
            Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = null
            )
        }
    }
}

