package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.athkariDataStore: DataStore<Preferences> by preferencesDataStore(name = "athkari_settings")

data class UserSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val fontScale: Float = 1.0f,
    val hapticEnabled: Boolean = true,
    val showVirtueCard: Boolean = true,
    val selectedTasbeehPresetId: String = "subhanallah",
    val tasbeehSessionCount: Int = 0,
    val tasbeehTarget: Int = 33
)

class UserPreferencesDataStore(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val HAPTIC_ENABLED = booleanPreferencesKey("haptic_enabled")
        val SHOW_VIRTUE_CARD = booleanPreferencesKey("show_virtue_card")
        val TASBEEH_PRESET_ID = stringPreferencesKey("tasbeeh_preset_id")
        val TASBEEH_SESSION_COUNT = intPreferencesKey("tasbeeh_session_count")
        val TASBEEH_TARGET = intPreferencesKey("tasbeeh_target")
    }

    val settingsFlow: Flow<UserSettings> = context.athkariDataStore.data.map { prefs ->
        val themeName = prefs[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.name
        val theme = runCatching { ThemeMode.valueOf(themeName) }.getOrDefault(ThemeMode.SYSTEM)
        UserSettings(
            themeMode = theme,
            fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
            hapticEnabled = prefs[Keys.HAPTIC_ENABLED] ?: true,
            showVirtueCard = prefs[Keys.SHOW_VIRTUE_CARD] ?: true,
            selectedTasbeehPresetId = prefs[Keys.TASBEEH_PRESET_ID] ?: "subhanallah",
            tasbeehSessionCount = prefs[Keys.TASBEEH_SESSION_COUNT] ?: 0,
            tasbeehTarget = prefs[Keys.TASBEEH_TARGET] ?: 33
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.athkariDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setFontScale(scale: Float) {
        context.athkariDataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.4f) }
    }

    suspend fun setHapticEnabled(enabled: Boolean) {
        context.athkariDataStore.edit { it[Keys.HAPTIC_ENABLED] = enabled }
    }

    suspend fun setShowVirtueCard(show: Boolean) {
        context.athkariDataStore.edit { it[Keys.SHOW_VIRTUE_CARD] = show }
    }

    suspend fun setTasbeehPreset(presetId: String, target: Int, resetSession: Boolean) {
        context.athkariDataStore.edit {
            it[Keys.TASBEEH_PRESET_ID] = presetId
            it[Keys.TASBEEH_TARGET] = target
            if (resetSession) {
                it[Keys.TASBEEH_SESSION_COUNT] = 0
            }
        }
    }

    suspend fun setTasbeehSessionCount(count: Int) {
        context.athkariDataStore.edit { it[Keys.TASBEEH_SESSION_COUNT] = count.coerceAtLeast(0) }
    }

    suspend fun setTasbeehTarget(target: Int) {
        context.athkariDataStore.edit { it[Keys.TASBEEH_TARGET] = target.coerceAtLeast(1) }
    }
}
