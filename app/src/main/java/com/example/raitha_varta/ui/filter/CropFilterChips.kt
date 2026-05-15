package com.example.raitha_varta.ui.filter

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.raitha_varta.domain.model.CropCategory

/**
 * Horizontally scrollable filter chip row with crop-specific icons.
 * Each chip shows the display name + icon for the crop category.
 * High-contrast colors for outdoor readability.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CropFilterChips(
    selectedCategory: CropCategory,
    onCategorySelected: (CropCategory) -> Unit,
    isEnglish: Boolean = false,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 12.dp)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CropCategory.entries.forEach { category ->
            val isSelected = category == selectedCategory
            val icon = getCropIcon(category)

            FilterChip(
                selected = isSelected,
                onClick = { onCategorySelected(category) },
                label = {
                    Text(
                        text = category.getDisplayName(isEnglish),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                    selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    iconColor = MaterialTheme.colorScheme.primary
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = isSelected,
                    selectedBorderColor = MaterialTheme.colorScheme.primary,
                    borderColor = MaterialTheme.colorScheme.outline,
                    selectedBorderWidth = 0.dp,
                    borderWidth = 1.5.dp
                ),
                modifier = Modifier.height(42.dp),
                shape = RoundedCornerShape(21.dp)
            )
        }
    }
}

private fun getCropIcon(category: CropCategory): ImageVector {
    return when (category) {
        CropCategory.ALL -> Icons.Default.Dashboard
        CropCategory.PADDY -> Icons.Default.Grass
        CropCategory.ARECA -> Icons.Default.Park
        CropCategory.COCONUT -> Icons.Default.Forest
        CropCategory.TOMATO -> Icons.Default.LocalFlorist
    }
}
