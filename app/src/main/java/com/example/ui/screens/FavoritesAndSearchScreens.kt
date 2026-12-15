package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.content.AthkarCategoryId
import com.example.content.ThikrItem
import com.example.content.VerifiedAthkarRepository
import com.example.ui.AthkariUiState
import com.example.ui.components.LiquidGlassCard
import com.example.ui.components.LiquidGlassPill
import com.example.ui.components.ThikrCard
import com.example.ui.theme.LocalLiquidGlassColors

@Composable
fun FavoritesScreen(
    uiState: AthkariUiState,
    onIncrementThikr: (ThikrItem) -> Unit,
    onResetThikr: (ThikrItem) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCopied: () -> Unit,
    onExploreSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    val favoriteItems = remember(uiState.favoriteIds) {
        VerifiedAthkarRepository.allAthkar.filter { uiState.favoriteIds.contains(it.id) }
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
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "المفضلة",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "الأذكار التي حفظتها للوصول السريع",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (favoriteItems.isEmpty()) {
                item {
                    LiquidGlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp),
                        elevated = true,
                        contentPadding = PaddingValues(28.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FavoriteBorder,
                                contentDescription = "لا توجد أذكار مفضلة",
                                tint = LocalLiquidGlassColors.current.goldAccent,
                                modifier = Modifier.size(54.dp)
                            )
                            Text(
                                text = "قائمة المفضلة فارغة حالياً",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "اضغط على أيقونة القلب في أي ذكر لإضافته هنا وتلاوته في أي وقت.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            LiquidGlassPill(
                                text = "تصفح الأذكار",
                                icon = Icons.Outlined.Search,
                                selected = true,
                                onClick = onExploreSearch,
                                modifier = Modifier.testTag("fav_explore_btn")
                            )
                        }
                    }
                }
            } else {
                items(favoriteItems, key = { it.id }) { item ->
                    ThikrCard(
                        item = item,
                        currentCount = uiState.todayCounts[item.id] ?: 0,
                        isFavorite = true,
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

@Composable
fun SearchScreen(
    uiState: AthkariUiState,
    onQueryChange: (String) -> Unit,
    onSelectFilter: (AthkarCategoryId?) -> Unit,
    onBack: () -> Unit,
    onIncrementThikr: (ThikrItem) -> Unit,
    onResetThikr: (ThikrItem) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCopied: () -> Unit,
    modifier: Modifier = Modifier
) {
    val glass = LocalLiquidGlassColors.current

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
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    LiquidGlassCard(
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        onClick = onBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("search_back_btn")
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

                    Column {
                        Text(
                            text = "البحث في الأذكار",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "ابحث بالنص أو العنوان أو المرجع (يدعم البحث بدون تشكيل)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                LiquidGlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    elevated = true,
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onQueryChange,
                        placeholder = {
                            Text(
                                text = "مثال: الكرسي، الاستغفار، المسلم، العافية...",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = {
                            if (uiState.searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { onQueryChange("") },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Clear,
                                        contentDescription = "مسح البحث"
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_input_field")
                    )
                }
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item {
                        LiquidGlassPill(
                            text = "الكل (${VerifiedAthkarRepository.allAthkar.size})",
                            selected = uiState.searchCategoryFilter == null,
                            onClick = { onSelectFilter(null) },
                            modifier = Modifier.testTag("search_filter_all")
                        )
                    }
                    items(AthkarCategoryId.entries) { cat ->
                        LiquidGlassPill(
                            text = cat.titleAr,
                            selected = uiState.searchCategoryFilter == cat,
                            onClick = { onSelectFilter(cat) },
                            modifier = Modifier.testTag("search_filter_${cat.routeKey}")
                        )
                    }
                }
            }

            item {
                Text(
                    text = "النتائج: ${uiState.searchResults.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = glass.goldAccent
                )
            }

            if (uiState.searchResults.isEmpty()) {
                item {
                    LiquidGlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(28.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.SearchOff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(46.dp)
                            )
                            Text(
                                text = "لم يتم العثور على أذكار مطابقة",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "جرّب كلمات أبسط أو غيّر تصنيف البحث.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(uiState.searchResults, key = { it.id }) { item ->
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
