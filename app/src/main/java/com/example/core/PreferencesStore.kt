package com.example.core

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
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
}
