package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.content.AthkarCategoryId
import com.example.content.TasbeehPreset
import com.example.content.ThikrItem
import com.example.content.VerifiedAthkarRepository
import com.example.data.AthkarUserRepository
import com.example.data.local.AthkarDatabase
import com.example.data.local.TasbeehDayEntity
import com.example.data.local.ThikrProgressEntity
import com.example.data.local.UserPreferencesDataStore
import com.example.data.local.UserSettings
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class CategoryProgressSummary(
    val categoryId: AthkarCategoryId,
    val completedItems: Int,
    val totalItems: Int,
    val completedRepetitions: Int,
    val totalRepetitions: Int
) {
    val fraction: Float
        get() = if (totalItems == 0) 0f else completedItems.toFloat() / totalItems.toFloat()
}

data class DailyHistoryPoint(
    val dateKey: String,
    val shortDayLabel: String,
    val completedAthkar: Int,
    val totalAthkar: Int,
    val tasbeehCount: Int
) {
    val ratio: Float
        get() = if (totalAthkar == 0) 0f else (completedAthkar.toFloat() / totalAthkar.toFloat()).coerceIn(0f, 1f)
}

data class AthkariUiState(
    val settings: UserSettings = UserSettings(),
    val todayCounts: Map<String, Int> = emptyMap(),
    val favoriteIds: Set<String> = emptySet(),
    val categorySummaries: Map<AthkarCategoryId, CategoryProgressSummary> = emptyMap(),
    val overallProgressFraction: Float = 0f,
    val totalCompletedToday: Int = 0,
    val totalAthkarCount: Int = VerifiedAthkarRepository.allAthkar.size,
    val todayTasbeehTotal: Int = 0,
    val allTimeTasbeehTotal: Int = 0,
    val streakDays: Int = 0,
    val weeklyHistory: List<DailyHistoryPoint> = emptyList(),
    val recommendedCategory: AthkarCategoryId = AthkarCategoryId.MORNING,
    val searchQuery: String = "",
    val searchCategoryFilter: AthkarCategoryId? = null,
    val searchResults: List<ThikrItem> = VerifiedAthkarRepository.allAthkar,
    val selectedTasbeehPreset: TasbeehPreset = VerifiedAthkarRepository.tasbeehPresets.first()
)

class AthkariViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AthkarUserRepository by lazy {
        val db = AthkarDatabase.getInstance(application)
        val prefs = UserPreferencesDataStore(application)
        AthkarUserRepository(db.athkarDao(), prefs)
    }

    private val searchQueryFlow = MutableStateFlow("")
    private val searchFilterFlow = MutableStateFlow<AthkarCategoryId?>(null)

    private data class PersistenceBundle(
        val settings: UserSettings,
        val todayProgress: List<ThikrProgressEntity>,
        val allProgress: List<ThikrProgressEntity>,
        val favoriteIds: List<String>,
        val tasbeehHistory: List<TasbeehDayEntity>
    )

    private val persistenceFlow = combine(
        repository.settingsFlow,
        repository.observeTodayProgress(),
        repository.allProgressFlow,
        repository.favoriteIdsFlow,
        repository.tasbeehHistoryFlow
    ) { settings, todayProgress, allProgress, favorites, tasbeehHistory ->
        PersistenceBundle(settings, todayProgress, allProgress, favorites, tasbeehHistory)
    }

    val uiState: StateFlow<AthkariUiState> = combine(
        persistenceFlow,
        searchQueryFlow,
        searchFilterFlow
    ) { bundle, query, filter ->
        val todayCounts = bundle.todayProgress.associate { it.thikrId to it.currentCount }
        val allAthkar = VerifiedAthkarRepository.allAthkar
        val totalAthkarCount = allAthkar.size

        val summaries = AthkarCategoryId.entries.associateWith { cat ->
            val items = VerifiedAthkarRepository.byCategory(cat)
            val completedItems = items.count { item ->
                (todayCounts[item.id] ?: 0) >= item.targetCount
            }
            val completedReps = items.sumOf { item ->
                (todayCounts[item.id] ?: 0).coerceAtMost(item.targetCount)
            }
            val totalReps = items.sumOf { it.targetCount }
            CategoryProgressSummary(
                categoryId = cat,
                completedItems = completedItems,
                totalItems = items.size,
                completedRepetitions = completedReps,
                totalRepetitions = totalReps
            )
        }

        val totalCompletedToday = summaries.values.sumOf { it.completedItems }
        val overallFraction = if (totalAthkarCount == 0) 0f else {
            totalCompletedToday.toFloat() / totalAthkarCount.toFloat()
        }

        val todayKey = repository.todayKey()
        val tasbeehMap = bundle.tasbeehHistory.associate { it.dateKey to it.totalCount }
        val todayTasbeehTotal = tasbeehMap[todayKey] ?: 0
        val allTimeTasbeehTotal = bundle.tasbeehHistory.sumOf { it.totalCount }

        val completedByDate = bundle.allProgress
            .filter { it.isCompleted }
            .groupBy { it.dateKey }
            .mapValues { it.value.size }

        val weeklyHistory = buildLast7Days(completedByDate, tasbeehMap, totalAthkarCount)
        val streakDays = calculateStreak(completedByDate, tasbeehMap)

        val trimmedQuery = query.trim()
        val filteredResults = allAthkar.filter { item ->
            val matchesCat = filter == null || item.categoryId == filter
            val matchesQuery = trimmedQuery.isEmpty() ||
                item.title.contains(trimmedQuery, ignoreCase = true) ||
                stripDiacritics(item.arabicText).contains(stripDiacritics(trimmedQuery), ignoreCase = true) ||
                item.arabicText.contains(trimmedQuery, ignoreCase = true) ||
                item.reference.contains(trimmedQuery, ignoreCase = true) ||
                item.virtue.contains(trimmedQuery, ignoreCase = true)
            matchesCat && matchesQuery
        }

        val activePreset = VerifiedAthkarRepository.tasbeehPresets
            .firstOrNull { it.id == bundle.settings.selectedTasbeehPresetId }
            ?: VerifiedAthkarRepository.tasbeehPresets.first()

        AthkariUiState(
            settings = bundle.settings,
            todayCounts = todayCounts,
            favoriteIds = bundle.favoriteIds.toSet(),
            categorySummaries = summaries,
            overallProgressFraction = overallFraction,
            totalCompletedToday = totalCompletedToday,
            totalAthkarCount = totalAthkarCount,
            todayTasbeehTotal = todayTasbeehTotal,
            allTimeTasbeehTotal = allTimeTasbeehTotal,
            streakDays = streakDays,
            weeklyHistory = weeklyHistory,
            recommendedCategory = detectRecommendedCategory(),
            searchQuery = query,
            searchCategoryFilter = filter,
            searchResults = filteredResults,
            selectedTasbeehPreset = activePreset
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AthkariUiState()
    )

    fun incrementThikr(item: ThikrItem, onCompleted: () -> Unit = {}) {
        viewModelScope.launch {
            val wasDone = (uiState.value.todayCounts[item.id] ?: 0) >= item.targetCount
            val nowDone = repository.incrementThikr(item)
            if (!wasDone && nowDone) {
                onCompleted()
            }
        }
    }

    fun resetThikr(item: ThikrItem) {
        viewModelScope.launch { repository.resetThikr(item) }
    }

    fun resetCategory(categoryId: AthkarCategoryId) {
        viewModelScope.launch { repository.resetCategoryToday(categoryId) }
    }

    fun toggleFavorite(thikrId: String) {
        viewModelScope.launch {
            val isFav = uiState.value.favoriteIds.contains(thikrId)
            repository.toggleFavorite(thikrId, isFav)
        }
    }

    fun incrementTasbeeh() {
        viewModelScope.launch {
            repository.incrementTasbeeh(uiState.value.settings.tasbeehSessionCount)
        }
    }

    fun resetTasbeehSession() {
        viewModelScope.launch { repository.resetTasbeehSession() }
    }

    fun selectTasbeehPreset(preset: TasbeehPreset) {
        viewModelScope.launch {
            repository.selectTasbeehPreset(preset.id, preset.defaultTarget)
        }
    }

    fun updateTasbeehTarget(target: Int) {
        viewModelScope.launch { repository.updateTasbeehTarget(target) }
    }

    fun updateSearchQuery(query: String) {
        searchQueryFlow.value = query
    }

    fun selectSearchCategoryFilter(categoryId: AthkarCategoryId?) {
        searchFilterFlow.value = categoryId
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setFontScale(scale: Float) {
        viewModelScope.launch { repository.setFontScale(scale) }
    }

    fun setHapticEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setHapticEnabled(enabled) }
    }

    fun setShowVirtueCard(show: Boolean) {
        viewModelScope.launch { repository.setShowVirtueCard(show) }
    }

    fun clearAllProgress() {
        viewModelScope.launch { repository.clearAllProgress() }
    }

    private fun detectRecommendedCategory(): AthkarCategoryId {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 4..11 -> AthkarCategoryId.MORNING
            in 12..15 -> AthkarCategoryId.AFTER_PRAYER
            in 16..20 -> AthkarCategoryId.EVENING
            else -> AthkarCategoryId.SLEEP
        }
    }

    private fun buildLast7Days(
        completedByDate: Map<String, Int>,
        tasbeehByDate: Map<String, Int>,
        totalAthkar: Int
    ): List<DailyHistoryPoint> {
        val keyFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val arDayFmt = SimpleDateFormat("EEE", Locale("ar"))
        val cal = Calendar.getInstance()
        val points = mutableListOf<DailyHistoryPoint>()
        for (offset in 6 downTo 0) {
            val dayCal = (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -offset) }
            val date = dayCal.time
            val key = keyFmt.format(date)
            points.add(
                DailyHistoryPoint(
                    dateKey = key,
                    shortDayLabel = if (offset == 0) "اليوم" else arDayFmt.format(date),
                    completedAthkar = completedByDate[key] ?: 0,
                    totalAthkar = totalAthkar,
                    tasbeehCount = tasbeehByDate[key] ?: 0
                )
            )
        }
        return points
    }

    private fun calculateStreak(
        completedByDate: Map<String, Int>,
        tasbeehByDate: Map<String, Int>
    ): Int {
        val keyFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val cal = Calendar.getInstance()
        var streak = 0
        for (offset in 0..365) {
            val dayCal = (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -offset) }
            val key = keyFmt.format(dayCal.time)
            val active = (completedByDate[key] ?: 0) > 0 || (tasbeehByDate[key] ?: 0) > 0
            if (active) {
                streak++
            } else if (offset > 0) {
                break
            }
        }
        return streak
    }

    private fun stripDiacritics(input: String): String {
        return input.replace(Regex("[\\u064B-\\u065F\\u0670\\u06D6-\\u06ED]"), "")
    }
}
