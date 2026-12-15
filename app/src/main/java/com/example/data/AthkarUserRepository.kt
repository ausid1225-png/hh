package com.example.data

import com.example.content.AthkarCategoryId
import com.example.content.ThikrItem
import com.example.content.VerifiedAthkarRepository
import com.example.data.local.AthkarDao
import com.example.data.local.FavoriteThikrEntity
import com.example.data.local.TasbeehDayEntity
import com.example.data.local.ThikrProgressEntity
import com.example.data.local.UserPreferencesDataStore
import com.example.data.local.UserSettings
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AthkarUserRepository(
    private val dao: AthkarDao,
    private val prefs: UserPreferencesDataStore
) {
    val settingsFlow: Flow<UserSettings> = prefs.settingsFlow
    val favoriteIdsFlow: Flow<List<String>> = dao.observeFavoriteIds()
    val allProgressFlow: Flow<List<ThikrProgressEntity>> = dao.observeAllProgress()
    val tasbeehHistoryFlow: Flow<List<TasbeehDayEntity>> = dao.observeTasbeehHistory()

    fun todayKey(): String {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return formatter.format(Date())
    }

    fun observeTodayProgress(): Flow<List<ThikrProgressEntity>> {
        return dao.observeProgressForDate(todayKey())
    }

    suspend fun incrementThikr(item: ThikrItem): Boolean {
        val dateKey = todayKey()
        val compositeId = "$dateKey::${item.id}"
        val existing = dao.getProgressById(compositeId)
        val current = existing?.currentCount ?: 0
        if (current >= item.targetCount) {
            return true
        }
        val next = (current + 1).coerceAtMost(item.targetCount)
        val completed = next >= item.targetCount
        dao.upsertProgress(
            ThikrProgressEntity(
                compositeId = compositeId,
                dateKey = dateKey,
                thikrId = item.id,
                categoryKey = item.categoryId.routeKey,
                currentCount = next,
                targetCount = item.targetCount,
                isCompleted = completed
            )
        )
        return completed
    }

    suspend fun resetThikr(item: ThikrItem) {
        val compositeId = "${todayKey()}::${item.id}"
        dao.deleteProgressById(compositeId)
    }

    suspend fun resetCategoryToday(categoryId: AthkarCategoryId) {
        dao.resetCategoryForDate(todayKey(), categoryId.routeKey)
    }

    suspend fun toggleFavorite(thikrId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.deleteFavorite(thikrId)
        } else {
            dao.insertFavorite(FavoriteThikrEntity(thikrId = thikrId))
        }
    }

    suspend fun incrementTasbeeh(currentSessionCount: Int) {
        val dateKey = todayKey()
        val day = dao.getTasbeehDay(dateKey)
        val newTotal = (day?.totalCount ?: 0) + 1
        dao.upsertTasbeehDay(TasbeehDayEntity(dateKey = dateKey, totalCount = newTotal))
        prefs.setTasbeehSessionCount(currentSessionCount + 1)
    }

    suspend fun resetTasbeehSession() {
        prefs.setTasbeehSessionCount(0)
    }

    suspend fun selectTasbeehPreset(presetId: String, defaultTarget: Int) {
        prefs.setTasbeehPreset(presetId, defaultTarget, resetSession = true)
    }

    suspend fun updateTasbeehTarget(target: Int) {
        prefs.setTasbeehTarget(target)
    }

    suspend fun setThemeMode(mode: ThemeMode) = prefs.setThemeMode(mode)
    suspend fun setFontScale(scale: Float) = prefs.setFontScale(scale)
    suspend fun setHapticEnabled(enabled: Boolean) = prefs.setHapticEnabled(enabled)
    suspend fun setShowVirtueCard(show: Boolean) = prefs.setShowVirtueCard(show)

    suspend fun clearAllProgress() {
        dao.clearAllProgress()
        dao.clearTasbeehHistory()
        prefs.setTasbeehSessionCount(0)
    }

    fun getAllAthkar(): List<ThikrItem> = VerifiedAthkarRepository.allAthkar
}
