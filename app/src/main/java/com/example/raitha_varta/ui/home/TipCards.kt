package com.example.raitha_varta.ui.home

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.raitha_varta.R
import com.example.raitha_varta.domain.model.DailyTip
import com.example.raitha_varta.domain.model.PriorityLevel
import com.example.raitha_varta.domain.model.TipType
import com.example.raitha_varta.ui.theme.*
import com.example.raitha_varta.utils.DrawableResolver
import com.example.raitha_varta.utils.stringResourceLocalized

/**
 * Enhanced Flash-card for agricultural tips.
 * High-contrast, outdoor-optimized design with rich visual hierarchy.
 */
@Composable
fun TipCard(
    tip: DailyTip,
    isEnglish: Boolean = false,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(28.dp)
    
    // Dynamic styling based on TipType
    val (accentColor, icon) = when (tip.tipType) {
        TipType.WARNING -> MaterialTheme.colorScheme.error to Icons.Default.Warning
        TipType.ORGANIC -> LeafGreen to Icons.Default.Eco
        TipType.GOVT -> MaterialTheme.colorScheme.tertiary to Icons.Default.Verified
        else -> MaterialTheme.colorScheme.primary to Icons.Default.Lightbulb
    }

    Card(
        modifier = modifier
            .shadow(
                elevation = 16.dp,
                shape = cardShape,
                ambientColor = accentColor.copy(alpha = 0.25f),
                spotColor = accentColor.copy(alpha = 0.35f)
            ),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            
            // ── TOP SECTION: Image + Badges ──────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.45f)
            ) {
                AsyncImage(
                    model = DrawableResolver.resolve(tip.imageResName),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Stronger overlay gradient for readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0f to Color.Black.copy(alpha = 0.5f),
                                0.4f to Color.Transparent,
                                0.7f to Color.Transparent,
                                1f to Color.Black.copy(alpha = 0.6f)
                            )
                        )
                )

                // Priority Badge (Top Left)
                if (tip.priorityLevel != PriorityLevel.NORMAL) {
                    InfoBadge(
                        text = if (isEnglish) tip.priorityLevel.name else if (tip.priorityLevel == PriorityLevel.URGENT) "ತುರ್ತು" else "ಮುಖ್ಯ",
                        containerColor = if (tip.priorityLevel == PriorityLevel.URGENT) MaterialTheme.colorScheme.error else HarvestOrange,
                        modifier = Modifier.padding(14.dp).align(Alignment.TopStart)
                    )
                }

                // Type Badge (Top Right)
                InfoBadge(
                    text = getTipTypeLabel(tip.tipType, isEnglish),
                    containerColor = accentColor,
                    icon = icon,
                    modifier = Modifier.padding(14.dp).align(Alignment.TopEnd)
                )

                // Season Tag (Bottom Left) — Larger, more readable
                tip.seasonTag?.let {
                    Surface(
                        modifier = Modifier.padding(14.dp).align(Alignment.BottomStart),
                        shape = RoundedCornerShape(10.dp),
                        color = Color.Black.copy(alpha = 0.7f)
                    ) {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            // ── BOTTOM SECTION: Content ──────────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Accent strip at top of content area
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(3.dp)
                        .clip(RoundedCornerShape(1.5.dp))
                        .background(accentColor)
                )

                // Title — Bold, high contrast
                Text(
                    text = tip.getDisplayTitle(isEnglish),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp
                    ),
                    color = accentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Main Action Text — Larger for outdoor reading
                Text(
                    text = tip.getDisplayAction(isEnglish),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        lineHeight = 26.sp,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )

                // Warning Note if present
                tip.warningNote?.let {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                MaterialTheme.colorScheme.error.copy(alpha = 0.1f),
                                RoundedCornerShape(10.dp)
                            )
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.error.copy(alpha = 0.3f),
                                RoundedCornerShape(10.dp)
                            )
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.Error,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = it,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Cost/Benefit Row — More prominent
                if (tip.estimatedCost != null || tip.estimatedBenefit != null) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        tip.estimatedCost?.let {
                            MetadataChip(
                                label = if(isEnglish) "Cost" else "ವೆಚ್ಚ",
                                value = it,
                                icon = Icons.Default.Payments,
                                color = EarthBrown
                            )
                        }
                        tip.estimatedBenefit?.let {
                            MetadataChip(
                                label = if(isEnglish) "Benefit" else "ಲಾಭ",
                                value = it,
                                icon = Icons.Default.TrendingUp,
                                color = LeafGreen
                            )
                        }
                    }
                }

                // Footer: Expert Source — with divider accent
                HorizontalDivider(
                    color = accentColor.copy(alpha = 0.2f),
                    thickness = 1.5.dp
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                        Text(
                            text = tip.getDisplayExpertSource(isEnglish) ?: "",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        )
                    }
                    
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = tip.cropCategory.getDisplayName(isEnglish),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SuccessStoryCard(
    tip: DailyTip,
    isEnglish: Boolean = false,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(28.dp)

    Card(
        modifier = modifier
            .shadow(
                elevation = 16.dp,
                shape = cardShape,
                ambientColor = GoldenWheat.copy(alpha = 0.25f),
                spotColor = GoldenWheat.copy(alpha = 0.4f)
            ),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            
            // Header: Farmer Profile with rich gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                SplashGradientStart,
                                SplashGradientMid,
                                SplashGradientEnd
                            )
                        )
                    )
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Trophy badge
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = GoldenWheat.copy(alpha = 0.2f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = GoldenWheat,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResourceLocalized(R.string.success_story, isEnglish),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                            Icon(
                                Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = GoldenWheat,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(14.dp))
                    
                    Box {
                        AsyncImage(
                            model = DrawableResolver.resolve(tip.imageResName),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .border(3.dp, GoldenWheat, CircleShape)
                                .shadow(6.dp, CircleShape)
                        )
                        Surface(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .offset(x = 2.dp, y = 2.dp),
                            shape = CircleShape,
                            color = GoldenWheat,
                            shadowElevation = 4.dp
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                modifier = Modifier.size(22.dp).padding(3.dp),
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 22.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Accent strip
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(3.dp)
                        .clip(RoundedCornerShape(1.5.dp))
                        .background(GoldenWheat)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = tip.farmerName ?: "",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 20.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = tip.getDisplayDistrict(isEnglish) ?: "",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        )
                    ) {
                        Text(
                            text = tip.cropCategory.getDisplayName(isEnglish),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                HorizontalDivider(color = GoldenWheat.copy(alpha = 0.3f), thickness = 1.dp)

                // Followed Tip Reference
                tip.getDisplayFollowedTip(isEnglish)?.let {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            Icons.Default.TipsAndUpdates,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isEnglish) "By following: $it" else "ಅಳವಡಿಸಿಕೊಂಡ ತಂತ್ರ: $it",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
                        )
                    }
                }

                Text(
                    text = tip.getDisplayResult(isEnglish) ?: "",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        lineHeight = 26.sp,
                        fontSize = 16.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.weight(1f))

                // Impact Note — upgraded
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = LeafGreen.copy(alpha = 0.08f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        LeafGreen.copy(alpha = 0.2f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = LeafGreen
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (isEnglish) "Proved technique for ${tip.cropCategory.displayNameEnglish}" else "${tip.cropCategory.getDisplayName(false)} ಬೆಳೆಗೆ ಸಾಬೀತಾದ ತಂತ್ರ",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = LeafGreen
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoBadge(
    text: String,
    containerColor: Color,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            icon?.let {
                Icon(
                    it,
                    contentDescription = null,
                    modifier = Modifier.size(15.dp),
                    tint = Color.White
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = Color.White
            )
        }
    }
}

@Composable
fun MetadataChip(label: String, value: String, icon: ImageVector, color: Color) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = color.copy(alpha = 0.08f),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(14.dp), tint = color)
            Text(
                text = "$label: $value",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = color
            )
        }
    }
}

private fun getTipTypeLabel(type: TipType, isEnglish: Boolean): String {
    return if (isEnglish) {
        when (type) {
            TipType.WARNING -> "Warning"
            TipType.ORGANIC -> "Organic"
            TipType.GOVT -> "Govt Rec"
            else -> "Daily Tip"
        }
    } else {
        when (type) {
            TipType.WARNING -> "ಎಚ್ಚರಿಕೆ"
            TipType.ORGANIC -> "ಸಾವಯವ"
            TipType.GOVT -> "ಸರ್ಕಾರಿ ಸಲಹೆ"
            else -> "ಇಂದಿನ ಸಲಹೆ"
        }
    }
}

/**
 * Page indicator dots — active dot is wider with animated width transition.
 */
@Composable
fun PageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(minOf(pageCount, 12)) { index ->
            val isActive = index == currentPage
            val width by animateFloatAsState(
                targetValue = if (isActive) 20f else 8f,
                animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
                label = "dot_width"
            )

            Box(
                modifier = Modifier
                    .width(width.dp)
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(
                        if (isActive) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outline
                    )
            )
        }
        if (pageCount > 12) {
            Text(text = "…", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.outline)
        }
    }
}