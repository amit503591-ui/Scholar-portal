package com.example.core

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.ContentLanguage
import com.example.data.model.CitationStyle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.scholarDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "scholar_desk_prefs"
)

class PreferencesStore(private val context: Context) {
    private object Keys {
        val DARK_MODE = booleanPreferencesKey("dark_mode_override")
        val USE_SYSTEM_THEME = booleanPreferencesKey("use_system_theme")
        val STUDENT_NAME = stringPreferencesKey("student_name")
        val CITATION_STYLE = stringPreferencesKey("citation_style")
        val BIRTH_DATE_ISO = stringPreferencesKey("birth_date_iso")
        val EXAM_CATEGORY = stringPreferencesKey("exam_category")
        val BOOKMARKED_IDS = stringPreferencesKey("bookmarked_ids_csv")
        val HINDI_MODE = booleanPreferencesKey("hindi_mode_enabled")
        val CONTENT_LANGUAGE = stringPreferencesKey("content_language_mode")
        val TARGET_EXAM_NAME = stringPreferencesKey("target_exam_name")
        val TARGET_EXAM_DATE_ISO = stringPreferencesKey("target_exam_date_iso")
        val CONTENT_ZOOM_SCALE = floatPreferencesKey("content_zoom_scale")
    }

    val darkModeFlow: Flow<Boolean?> = context.scholarDataStore.data.map { prefs ->
        val useSystem = prefs[Keys.USE_SYSTEM_THEME] ?: false
        if (useSystem) null else (prefs[Keys.DARK_MODE] ?: false)
    }

    val studentNameFlow: Flow<String> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.STUDENT_NAME].orEmpty()
    }

    val citationStyleFlow: Flow<CitationStyle> = context.scholarDataStore.data.map { prefs ->
        val raw = prefs[Keys.CITATION_STYLE]
        CitationStyle.entries.find { it.name == raw } ?: CitationStyle.APA
    }

    val birthDateIsoFlow: Flow<String> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.BIRTH_DATE_ISO].orEmpty()
    }

    val examCategoryFlow: Flow<String> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.EXAM_CATEGORY] ?: "General"
    }

    val bookmarkedIdsFlow: Flow<Set<String>> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.BOOKMARKED_IDS]
            .orEmpty()
            .split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toSet()
    }

    val hindiModeFlow: Flow<Boolean> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.HINDI_MODE] ?: false
    }

    val contentLanguageFlow: Flow<ContentLanguage> = context.scholarDataStore.data.map { prefs ->
        val raw = prefs[Keys.CONTENT_LANGUAGE]
        val parsed = ContentLanguage.entries.find { it.name == raw }
        parsed ?: if (prefs[Keys.HINDI_MODE] == true) ContentLanguage.HINDI else ContentLanguage.BOTH
    }

    val targetExamNameFlow: Flow<String> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.TARGET_EXAM_NAME] ?: "RSSB CET Grad / RRB NTPC"
    }

    val targetExamDateIsoFlow: Flow<String> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.TARGET_EXAM_DATE_ISO] ?: "2027-02-15"
    }

    val contentZoomFlow: Flow<Float> = context.scholarDataStore.data.map { prefs ->
        prefs[Keys.CONTENT_ZOOM_SCALE]?.coerceIn(0.80f, 1.85f) ?: 1.0f
    }

    suspend fun setThemeMode(darkModeOverride: Boolean?) {
        context.scholarDataStore.edit { prefs ->
            if (darkModeOverride == null) {
                prefs[Keys.USE_SYSTEM_THEME] = true
            } else {
                prefs[Keys.USE_SYSTEM_THEME] = false
                prefs[Keys.DARK_MODE] = darkModeOverride
            }
        }
    }

    suspend fun setStudentName(name: String) {
        context.scholarDataStore.edit { prefs ->
            prefs[Keys.STUDENT_NAME] = name.trim()
        }
    }

    suspend fun setCitationStyle(style: CitationStyle) {
        context.scholarDataStore.edit { prefs ->
            prefs[Keys.CITATION_STYLE] = style.name
        }
    }

    suspend fun setEligibilityProfile(birthDateIso: String, category: String) {
        context.scholarDataStore.edit { prefs ->
            prefs[Keys.BIRTH_DATE_ISO] = birthDateIso.trim()
            prefs[Keys.EXAM_CATEGORY] = category.trim().ifBlank { "General" }
        }
    }

    suspend fun toggleBookmark(id: String) {
        val clean = id.trim()
        if (clean.isEmpty()) return
        context.scholarDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_IDS]
                .orEmpty()
                .split(",")
                .map { it.trim() }
                .filter { it.isNotEmpty() }
                .toMutableSet()
            if (!current.add(clean)) current.remove(clean)
            prefs[Keys.BOOKMARKED_IDS] = current.joinToString(",")
        }
    }

    suspend fun setHindiMode(enabled: Boolean) {
        context.scholarDataStore.edit { prefs ->
            prefs[Keys.HINDI_MODE] = enabled
            if (enabled) prefs[Keys.CONTENT_LANGUAGE] = ContentLanguage.HINDI.name
            else if (prefs[Keys.CONTENT_LANGUAGE] == ContentLanguage.HINDI.name) {
                prefs[Keys.CONTENT_LANGUAGE] = ContentLanguage.BOTH.name
            }
        }
    }

    suspend fun setContentLanguage(language: ContentLanguage) {
        context.scholarDataStore.edit { prefs ->
            prefs[Keys.CONTENT_LANGUAGE] = language.name
            prefs[Keys.HINDI_MODE] = (language == ContentLanguage.HINDI)
        }
    }

    suspend fun setTargetExamCountdown(name: String, dateIso: String) {
        context.scholarDataStore.edit { prefs ->
            prefs[Keys.TARGET_EXAM_NAME] = name.trim().ifBlank { "Target Exam" }
            prefs[Keys.TARGET_EXAM_DATE_ISO] = dateIso.trim()
        }
    }

    suspend fun setContentZoom(scale: Float) {
        context.scholarDataStore.edit { prefs ->
            prefs[Keys.CONTENT_ZOOM_SCALE] = scale.coerceIn(0.80f, 1.85f)
        }
    }
}
