package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Mosque
import androidx.compose.material.icons.outlined.NightsStay
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.content.AthkarCategoryId
import com.example.ui.AthkariUiState
import com.example.ui.components.AnimatedProgressRing
import com.example.ui.components.LiquidGlassCard
import com.example.ui.components.LiquidGlassPill
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldLuminance
import com.example.ui.theme.EveningIndigo
import com.example.ui.theme.GoldChampagneLight
import com.example.ui.theme.IvoryPure
import com.example.ui.theme.LocalLiquidGlassColors
import com.example.ui.theme.MorningAmber
import com.example.ui.theme.PrayerTeal
import com.example.ui.theme.SleepMidnight
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
    uiState: AthkariUiState,
    onOpenCategory: (AthkarCategoryId) -> Unit,
    onOpenTasbeeh: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val glass = LocalLiquidGlassColors.current
    val greeting = timeGreetingArabic()
    val dateLabel = SimpleDateFormat("EEEE، d MMMM", Locale("ar")).format(Date())
    val recommended = uiState.recommendedCategory
    val recSummary = uiState.categorySummaries[recommended]

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Top Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = dateLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "أذكاري",
                            style = MaterialTheme.typography.displayMedium.copy(fontSize = 34.sp),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = greeting,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LiquidGlassCard(
                            shape = CircleShape,
                            contentPadding = PaddingValues(0.dp),
                            onClick = onOpenSearch,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_search_btn")
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Search,
                                    contentDescription = "البحث في الأذكار",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        LiquidGlassCard(
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                            onClick = onOpenProgress,
                            modifier = Modifier.testTag("home_streak_pill")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.LocalFireDepartment,
                                    contentDescription = "سلسلة الأيام",
                                    tint = glass.goldAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "${uiState.streakDays}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // 2. Hero Sanctuary Liquid Glass Card
            item {
                LiquidGlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_hero_card"),
                    shape = RoundedCornerShape(30.dp),
                    elevated = true,
                    accentBorderColor = GoldChampagneLight,
                    contentPadding = PaddingValues(0.dp),
                    onClick = { onOpenCategory(recommended) }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(226.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_sanctuary),
                            contentDescription = "خلفية روحانية إسلامية",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        // Frosted Emerald Gradient Scrim
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            EmeraldDeep.copy(alpha = 0.88f),
                                            Color(0xFF0A392B).copy(alpha = 0.72f),
                                            Color(0xFF07281E).copy(alpha = 0.86f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Box(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(GoldChampagneLight.copy(alpha = 0.22f))
                                            .border(
                                                0.8.dp,
                                                GoldChampagneLight.copy(alpha = 0.55f),
                                                CircleShape
                                            )
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "الورد المقترح الآن",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = GoldChampagneLight
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = recommended.titleAr,
                                        style = MaterialTheme.typography.displayMedium.copy(fontSize = 27.sp),
                                        color = IvoryPure
                                    )
                                    Text(
                                        text = recommended.subtitleAr,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = IvoryPure.copy(alpha = 0.82f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                AnimatedProgressRing(
                                    progress = uiState.overallProgressFraction,
                                    size = 82.dp,
                                    strokeWidth = 7.dp,
                                    primaryColor = EmeraldLuminance,
                                    secondaryColor = GoldChampagneLight,
                                    trackColor = Color.White.copy(alpha = 0.16f)
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "${(uiState.overallProgressFraction * 100).toInt()}%",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = IvoryPure
                                        )
                                        Text(
                                            text = "اليوم",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = GoldChampagneLight
                                        )
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val doneCount = recSummary?.completedItems ?: 0
                                val totalCount = recSummary?.totalItems ?: 0
                                Text(
                                    text = "أتممت $doneCount من $totalCount أذكار",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = IvoryPure.copy(alpha = 0.90f)
                                )

                                Row(
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(Color.White.copy(alpha = 0.16f))
                                        .border(
                                            1.dp,
                                            GoldChampagneLight.copy(alpha = 0.50f),
                                            CircleShape
                                        )
                                        .padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "ابدأ القراءة",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = GoldChampagneLight
                                    )
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                                        contentDescription = null,
                                        tint = GoldChampagneLight,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. Section Header: Athkar Collections
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "الأذكار اليومية",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${uiState.totalCompletedToday} / ${uiState.totalAthkarCount} مكتمل",
                        style = MaterialTheme.typography.labelMedium,
                        color = glass.goldAccent
                    )
                }
            }

            // 4. 2x2 Category Bento Grid
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CategoryBentoCard(
                            categoryId = AthkarCategoryId.MORNING,
                            icon = Icons.Outlined.WbSunny,
                            accentColor = MorningAmber,
                            summary = uiState.categorySummaries[AthkarCategoryId.MORNING],
                            onClick = { onOpenCategory(AthkarCategoryId.MORNING) },
                            modifier = Modifier.weight(1f)
                        )
                        CategoryBentoCard(
                            categoryId = AthkarCategoryId.EVENING,
                            icon = Icons.Outlined.NightsStay,
                            accentColor = EveningIndigo,
                            summary = uiState.categorySummaries[AthkarCategoryId.EVENING],
                            onClick = { onOpenCategory(AthkarCategoryId.EVENING) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CategoryBentoCard(
                            categoryId = AthkarCategoryId.AFTER_PRAYER,
                            icon = Icons.Outlined.Mosque,
                            accentColor = PrayerTeal,
                            summary = uiState.categorySummaries[AthkarCategoryId.AFTER_PRAYER],
                            onClick = { onOpenCategory(AthkarCategoryId.AFTER_PRAYER) },
                            modifier = Modifier.weight(1f)
                        )
                        CategoryBentoCard(
                            categoryId = AthkarCategoryId.SLEEP,
                            icon = Icons.Outlined.Bedtime,
                            accentColor = SleepMidnight,
                            summary = uiState.categorySummaries[AthkarCategoryId.SLEEP],
                            onClick = { onOpenCategory(AthkarCategoryId.SLEEP) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 5. Digital Tasbeeh & Daily Progress Spotlight Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    LiquidGlassCard(
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tasbeeh_card"),
                        onClick = onOpenTasbeeh,
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.TouchApp,
                                        contentDescription = "المسبحة الإلكترونية",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = "${uiState.todayTasbeehTotal}",
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = glass.goldAccent
                                )
                            }
                            Text(
                                text = "المسبحة الإلكترونية",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "تسبيحات اليوم",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    LiquidGlassCard(
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_progress_card"),
                        onClick = onOpenProgress,
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(glass.goldSubtleFill),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Explore,
                                        contentDescription = "التقدم اليومي",
                                        tint = glass.goldAccent
                                    )
                                }
                                Text(
                                    text = "${(uiState.overallProgressFraction * 100).toInt()}%",
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Text(
                                text = "التقدم اليومي",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "إحصائيات الأسبوع",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // 6. Inspirational Authentic Hadith Footer Card
            item {
                LiquidGlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(18.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "«أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ»",
                            style = MaterialTheme.typography.displayMedium.copy(fontSize = 23.sp),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "سورة الرعد: ٢٨",
                            style = MaterialTheme.typography.labelMedium,
                            color = glass.goldAccent
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryBentoCard(
    categoryId: AthkarCategoryId,
    icon: ImageVector,
    accentColor: Color,
    summary: com.example.ui.CategoryProgressSummary?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val done = summary?.completedItems ?: 0
    val total = summary?.totalItems ?: 0
    val fraction = summary?.fraction ?: 0f

    LiquidGlassCard(
        modifier = modifier.testTag("category_card_${categoryId.routeKey}"),
        onClick = onClick,
        contentPadding = PaddingValues(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(accentColor.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = categoryId.titleAr,
                        tint = accentColor,
                        modifier = Modifier.size(22.dp)
                    )
                }

                AnimatedProgressRing(
                    progress = fraction,
                    size = 42.dp,
                    strokeWidth = 4.dp,
                    primaryColor = accentColor
                ) {
                    Text(
                        text = "$done/$total",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = categoryId.titleAr,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = categoryId.timeWindowAr,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

private fun timeGreetingArabic(): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 4..11 -> "طاب صباحك بذكر الله"
        in 12..15 -> "أوقاتك عامرة بالطاعة والسكينة"
        in 16..20 -> "أمسينا وأمسى الملك لله"
        else -> "ليلة هادئة مطمئنة بذكر الله"
    }
}
