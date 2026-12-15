package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.content.ThikrItem
import com.example.ui.theme.LocalLiquidGlassColors
import com.example.ui.theme.RoseCoral

@Composable
fun ThikrCard(
    item: ThikrItem,
    currentCount: Int,
    isFavorite: Boolean,
    fontScale: Float,
    hapticEnabled: Boolean,
    showVirtue: Boolean,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onToggleFavorite: () -> Unit,
    onCopied: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val glass = LocalLiquidGlassColors.current
    val isCompleted = currentCount >= item.targetCount
    val progress = (currentCount.toFloat() / item.targetCount.toFloat()).coerceIn(0f, 1f)

    val favScale by animateFloatAsState(
        targetValue = if (isFavorite) 1.15f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "fav_bounce"
    )

    LiquidGlassCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("thikr_card_${item.id}"),
        elevated = !isCompleted,
        accentBorderColor = if (isCompleted) glass.goldAccent else null,
        contentPadding = PaddingValues(18.dp),
        onClick = {
            if (!isCompleted) {
                if (hapticEnabled) {
                    haptic.performHapticFeedback(
                        if (currentCount + 1 >= item.targetCount) {
                            HapticFeedbackType.LongPress
                        } else {
                            HapticFeedbackType.TextHandleMove
                        }
                    )
                }
                onIncrement()
            }
        }
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Top bar: Title + Favorite/Copy/Share
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(
                                if (isCompleted) glass.goldAccent else MaterialTheme.colorScheme.primary
                            )
                    )
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isCompleted) glass.goldAccent else MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onToggleFavorite()
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("fav_btn_${item.id}")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = if (isFavorite) "إزالة من المفضلة" else "إضافة للمفضلة",
                            tint = if (isFavorite) RoseCoral else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.graphicsLayer {
                                scaleX = favScale
                                scaleY = favScale
                            }
                        )
                    }

                    IconButton(
                        onClick = {
                            copyThikrToClipboard(context, item)
                            onCopied()
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("copy_btn_${item.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ContentCopy,
                            contentDescription = "نسخ الذكر",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    IconButton(
                        onClick = { shareThikr(context, item) },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("share_btn_${item.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Share,
                            contentDescription = "مشاركة الذكر",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Arabic Thikr text in Amiri font
            Text(
                text = item.arabicText,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = (22f * fontScale).sp,
                    lineHeight = (38f * fontScale).sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )

            // Virtue callout (if enabled)
            if (showVirtue && item.virtue.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(glass.goldSubtleFill)
                        .border(
                            width = 0.8.dp,
                            color = glass.goldAccent.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = glass.goldAccent,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(16.dp)
                    )
                    Text(
                        text = item.virtue,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Reference badge
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = item.reference,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Interactive counter bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Interactive Ring + Tap Action
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(
                            if (isCompleted) {
                                glass.goldAccent.copy(alpha = 0.20f)
                            } else {
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            }
                        )
                        .border(
                            width = 1.dp,
                            color = if (isCompleted) {
                                glass.goldAccent.copy(alpha = 0.55f)
                            } else {
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                            },
                            shape = CircleShape
                        )
                        .minimumInteractiveComponentSize()
                        .clickable {
                            if (!isCompleted) {
                                if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onIncrement()
                            }
                        }
                        .padding(start = 6.dp, end = 16.dp, top = 6.dp, bottom = 6.dp)
                        .testTag("count_btn_${item.id}"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AnimatedProgressRing(
                        progress = progress,
                        size = 42.dp,
                        strokeWidth = 4.5.dp,
                        primaryColor = if (isCompleted) glass.goldAccent else MaterialTheme.colorScheme.primary
                    ) {
                        if (isCompleted) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = "مكتمل",
                                tint = glass.goldAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        } else {
                            Text(
                                text = "${item.targetCount - currentCount}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Column {
                        Text(
                            text = if (isCompleted) "تم الذكر بحمد الله" else "اضغط للتسبيح",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isCompleted) glass.goldAccent else MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "$currentCount / ${item.targetCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                AnimatedVisibility(
                    visible = currentCount > 0,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    IconButton(
                        onClick = onReset,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("reset_btn_${item.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = "إعادة العداد",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

private fun copyThikrToClipboard(context: Context, item: ThikrItem) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    val text = "${item.title}\n\n${item.arabicText}\n\n(${item.reference})"
    clipboard?.setPrimaryClip(ClipData.newPlainText("أذكاري", text))
}

private fun shareThikr(context: Context, item: ThikrItem) {
    val text = "${item.title}\n\n${item.arabicText}\n\nالمرجع: ${item.reference}\n— عبر تطبيق أذكاري"
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, "مشاركة الذكر"))
}
