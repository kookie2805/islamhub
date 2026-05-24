package com.example.data.pref

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "muslim_daily_prefs")

class UserPreferences(private val context: Context) {

    companion object {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val SELECTED_CITY = stringPreferencesKey("selected_city")
        val CALCULATION_METHOD = stringPreferencesKey("calculation_method") // KEMENAG, MWL, ISNA, Egypt, etc.
        val NOTIFICATION_SUBUH = booleanPreferencesKey("notification_subuh")
        val NOTIFICATION_DZUHUR = booleanPreferencesKey("notification_dzuhur")
        val NOTIFICATION_ASHAR = booleanPreferencesKey("notification_ashar")
        val NOTIFICATION_MAGHRIB = booleanPreferencesKey("notification_maghrib")
        val NOTIFICATION_ISYA = booleanPreferencesKey("notification_isya")
        val REMINDER_BEFORE_PRAYER = booleanPreferencesKey("reminder_before_prayer")
        val QURAN_FONT_SIZE = floatPreferencesKey("quran_font_size") // multiplier (e.g. 1.0, 1.2, 1.5)
        val INTENTIONAL_THEME = intPreferencesKey("intentional_theme") // 0 = System, 1 = Light, 2 = Dark
    }

    val onboardingCompletedFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[ONBOARDING_COMPLETED] ?: false
    }

    val selectedCityFlow: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[SELECTED_CITY] ?: "Jakarta"
    }

    val calculationMethodFlow: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[CALCULATION_METHOD] ?: "KEMENAG"
    }

    val notificationSubuhFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[NOTIFICATION_SUBUH] ?: true
    }

    val notificationDzuhurFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[NOTIFICATION_DZUHUR] ?: true
    }

    val notificationAsharFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[NOTIFICATION_ASHAR] ?: true
    }

    val notificationMaghribFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[NOTIFICATION_MAGHRIB] ?: true
    }

    val notificationIsyaFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[NOTIFICATION_ISYA] ?: true
    }

    val reminderBeforePrayerFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[REMINDER_BEFORE_PRAYER] ?: true
    }

    val quranFontSizeFlow: Flow<Float> = context.dataStore.data.map { prefs ->
        prefs[QURAN_FONT_SIZE] ?: 1.0f
    }

    val intentionalThemeFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[INTENTIONAL_THEME] ?: 0
    }

    // Save functions
    suspend fun saveOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[ONBOARDING_COMPLETED] = completed
        }
    }

    suspend fun saveSelectedCity(city: String) {
        context.dataStore.edit { prefs ->
            prefs[SELECTED_CITY] = city
        }
    }

    suspend fun saveCalculationMethod(method: String) {
        context.dataStore.edit { prefs ->
            prefs[CALCULATION_METHOD] = method
        }
    }

    suspend fun saveNotificationSubuh(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[NOTIFICATION_SUBUH] = enabled
        }
    }

    suspend fun saveNotificationDzuhur(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[NOTIFICATION_DZUHUR] = enabled
        }
    }

    suspend fun saveNotificationAshar(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[NOTIFICATION_ASHAR] = enabled
        }
    }

    suspend fun saveNotificationMaghrib(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[NOTIFICATION_MAGHRIB] = enabled
        }
    }

    suspend fun saveNotificationIsya(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[NOTIFICATION_ISYA] = enabled
        }
    }

    suspend fun saveReminderBeforePrayer(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[REMINDER_BEFORE_PRAYER] = enabled
        }
    }

    suspend fun saveQuranFontSize(size: Float) {
        context.dataStore.edit { prefs ->
            prefs[QURAN_FONT_SIZE] = size
        }
    }

    suspend fun saveIntentionalTheme(theme: Int) {
        context.dataStore.edit { prefs ->
            prefs[INTENTIONAL_THEME] = theme
        }
    }
}
