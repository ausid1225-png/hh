package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material.icons.outlined.NightsStay
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.content.AthkarCategoryId
import com.example.content.ThikrItem
import com.example.content.VerifiedAthkarRepository
import com.example.ui.AthkariUiState
import com.example.ui.components.AnimatedProgressRing
import com.example.ui.components.LiquidGlassCard
import com.example.ui.components.LiquidGlassPill
import com.example.ui.components.ThikrCard
import com.example.ui.theme.EveningIndigo
import com.example.ui.theme.LocalLiquidGlassColors
import com.example.ui.theme.MorningAmber
import com.example.ui.theme.PrayerTeal
import com.example.ui.theme.SleepMidnight

@Composable
fun AthkarListScreen(
    categoryId: AthkarCategoryId,
    uiState: AthkariUiState,
    onSwitchCategory: (AthkarCategoryId) -> Unit,
    onBack: () -> Unit,
    onIncrementThikr: (ThikrItem) -> Unit,
    onResetThikr: (ThikrItem) -> Unit,
    onResetCategory: (AthkarCategoryId) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCopied: () -> Unit,
    modifier: Modifier = Modifier
) {
    val glass = LocalLiquidGlassColors.current
    var showRemainingOnly by remember { mutableStateOf(false) }

    val allInCategory = remember(categoryId) {
        VerifiedAthkarRepository.byCategory(categoryId)
    }
    val displayedItems = remember(allInCategory, uiState.todayCounts, showRemainingOnly) {
        if (!showRemainingOnly) {
            allInCategory
        } else {
            allInCategory.filter { (uiState.todayCounts[it.id] ?: 0) < it.targetCount }
        }
    }
    val summary = uiState.categorySummaries[categoryId]
    val accent = when (categoryId) {
        AthkarCategoryId.MORNING -> MorningAmber
        AthkarCategoryId.EVENING -> EveningIndigo
        AthkarCategoryId.AFTER_PRAYER -> PrayerTeal
        AthkarCategoryId.SLEEP -> SleepMidnight
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 12.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Nav Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    LiquidGlassCard(
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        onClick = onBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("category_back_btn")
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                                contentDescription = "رجوع",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Text(
                        text = categoryId.titleAr,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    LiquidGlassCard(
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        onClick = { onResetCategory(categoryId) },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("category_reset_btn")
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Refresh,
                                contentDescription = "إعادة ضبط أذكار القسم",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Quick Category Switcher Pills
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(AthkarCategoryId.entries) { cat ->
                        val catIcon = when (cat) {
                            AthkarCategoryId.MORNING -> Icons.Outlined.WbSunny
                            AthkarCategoryId.EVENING -> Icons.Outlined.NightsStay
                            AthkarCategoryId.AFTER_PRAYER -> Icons.Outlined.Mosque
                            AthkarCategoryId.SLEEP -> Icons.Outlined.Bedtime
                        }
                        LiquidGlassPill(
                            text = cat.titleAr,
                            icon = catIcon,
                            selected = cat == categoryId,
                            accentColor = accent,
                            onClick = { onSwitchCategory(cat) },
                            modifier = Modifier.testTag("switch_cat_${cat.routeKey}")
                        )
                    }
                }
            }

            // Category Summary Glass Header Card
            item {
                LiquidGlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    elevated = true,
                    accentBorderColor = accent,
                    contentPadding = PaddingValues(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = categoryId.subtitleAr,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = categoryId.timeWindowAr,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            LiquidGlassPill(
                                text = if (showRemainingOnly) "عرض الكل" else "المتبقي فقط",
                                icon = Icons.Outlined.FilterList,
                                selected = showRemainingOnly,
                                accentColor = accent,
                                onClick = { showRemainingOnly = !showRemainingOnly },
                                modifier = Modifier.testTag("filter_remaining_pill")
                            )
                        }

                        AnimatedProgressRing(
                            progress = summary?.fraction ?: 0f,
                            size = 80.dp,
                            strokeWidth = 7.dp,
                            primaryColor = accent,
                            secondaryColor = glass.goldAccent
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${summary?.completedItems ?: 0}/${summary?.totalItems ?: 0}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "أذكار",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Completion celebration card when all done
            item {
                AnimatedVisibility(visible = (summary?.completedItems ?: 0) == allInCategory.size && allInCategory.isNotEmpty()) {
                    LiquidGlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        accentBorderColor = glass.goldAccent,
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = "اكتمال الأذكار",
                                tint = glass.goldAccent,
                                modifier = Modifier.size(30.dp)
                            )
                            Column {
                                Text(
                                    text = "تقبل الله طاعتك",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = glass.goldAccent
                                )
                                Text(
                                    text = "لقد أتممت جميع ${categoryId.titleAr} لهذا اليوم.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Empty state when filter hides all
            if (displayedItems.isEmpty()) {
                item {
                    LiquidGlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(28.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = "لا توجد أذكار متبقية في هذا القسم",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            } else {
                items(displayedItems, key = { it.id }) { item ->
                    ThikrCard(
                        item = item,
                        currentCount = uiState.todayCounts[item.id] ?: 0,
                        isFavorite = uiState.favoriteIds.contains(item.id),
                        fontScale = uiState.settings.fontScale,
                        hapticEnabled = uiState.settings.hapticEnabled,
                        showVirtue = uiState.settings.showVirtueCard,
                        onIncrement = { onIncrementThikr(item) },
                        onReset = { onResetThikr(item) },
                        onToggleFavorite = { onToggleFavorite(item.id) },
                        onCopied = onCopied
                    )
                }
            }
        }
    }
}
