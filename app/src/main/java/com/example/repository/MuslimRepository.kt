package com.example.repository

import android.content.Context
import com.example.data.local.AppDatabase
import com.example.data.local.dao.AppDao
import com.example.data.local.entity.Bookmark
import com.example.data.local.entity.Note
import com.example.data.local.entity.Tracker
import com.example.data.pref.UserPreferences
import com.example.domain.usecase.SalatCalculator
import com.example.domain.usecase.SalatTimes
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import java.util.Calendar

class MuslimRepository(private val context: Context) {

    private val database = AppDatabase.getDatabase(context)
    private val appDao: AppDao = database.appDao()
    private val userPrefs = UserPreferences(context)

    // Exposed Flows from Room Database
    val allBookmarks: Flow<List<Bookmark>> = appDao.getAllBookmarks()
    val allTrackers: Flow<List<Tracker>> = appDao.getAllTrackers()
    val allNotes: Flow<List<Note>> = appDao.getAllNotes()

    // Exposed Settings Flows from DataStore Preferences
    val onboardingCompleted: Flow<Boolean> = userPrefs.onboardingCompletedFlow
    val selectedCity: Flow<String> = userPrefs.selectedCityFlow
    val calculationMethod: Flow<String> = userPrefs.calculationMethodFlow
    val quranFontSize: Flow<Float> = userPrefs.quranFontSizeFlow
    val intentionalTheme: Flow<Int> = userPrefs.intentionalThemeFlow

    val notificationSubuh: Flow<Boolean> = userPrefs.notificationSubuhFlow
    val notificationDzuhur: Flow<Boolean> = userPrefs.notificationDzuhurFlow
    val notificationAshar: Flow<Boolean> = userPrefs.notificationAsharFlow
    val notificationMaghrib: Flow<Boolean> = userPrefs.notificationMaghribFlow
    val notificationIsya: Flow<Boolean> = userPrefs.notificationIsyaFlow
    val reminderBeforePrayer: Flow<Boolean> = userPrefs.reminderBeforePrayerFlow

    // Reactive streams combining city & calculation method to yield today's salat times
    val todaySalatTimes: Flow<SalatTimes> = combine(
        selectedCity,
        calculationMethod
    ) { city, method ->
        calculateSalatTimesOffline(city, method)
    }

    // Bookmarks Business Logic
    suspend fun addBookmark(bookmark: Bookmark) {
        appDao.insertBookmark(bookmark)
    }

    suspend fun removeBookmark(bookmark: Bookmark) {
        appDao.deleteBookmark(bookmark)
    }

    suspend fun removeBookmarkByVerse(surahNum: Int, verseNum: Int) {
        appDao.deleteBookmarkByVerse(surahNum, verseNum)
    }

    fun isBookmarked(surahNum: Int, verseNum: Int): Flow<Boolean> {
        return appDao.isBookmarked(surahNum, verseNum)
    }

    // Spiritual Habit trackers
    fun getTrackerForDate(date: String): Flow<Tracker?> {
        return appDao.getTrackerForDate(date)
    }

    suspend fun toggleHabitForDate(date: String, habitType: String) {
        val existing = appDao.getTrackerForDateDirect(date) ?: Tracker(date = date)
        val updated = when (habitType) {
            "dhuha" -> existing.copy(sholatDhuha = !existing.sholatDhuha)
            "tahajud" -> existing.copy(tahajud = !existing.tahajud)
            "quran" -> existing.copy(bacaQuran = !existing.bacaQuran)
            "sedekah" -> existing.copy(sedekah = !existing.sedekah)
            "istighfar" -> existing.copy(istighfar = !existing.istighfar)
            else -> existing
        }
        appDao.insertTracker(updated)
    }

    // Physical reflections journal
    suspend fun saveNote(note: Note) {
        appDao.insertNote(note)
    }

    suspend fun deleteNoteById(noteId: Int) {
        appDao.deleteNoteById(noteId)
    }

    // Sholat Time helper calculations
    fun calculateSalatTimesOffline(city: String, method: String): SalatTimes {
        val coords = SalatCalculator.cityCoordinates[city] ?: Pair(-6.2088, 106.8456)
        // Adjust timezone offsets based on Indonesian islands
        val timezoneOffset = when (city) {
            "Makassar", "Denpasar" -> 8.0 // WITA
            "Balikpapan" -> 8.0 // WITA
            else -> 7.0 // WIB (default)
        }
        return SalatCalculator.calculateTimesForDate(
            latitude = coords.first,
            longitude = coords.second,
            timezoneOffsetHours = timezoneOffset,
            date = Calendar.getInstance(),
            method = method
        )
    }

    // Preferences Modification
    suspend fun saveOnboardingCompleted(completed: Boolean) = userPrefs.saveOnboardingCompleted(completed)
    suspend fun saveSelectedCity(city: String) = userPrefs.saveSelectedCity(city)
    suspend fun saveCalculationMethod(method: String) = userPrefs.saveCalculationMethod(method)
    
    suspend fun saveNotificationSubuh(enabled: Boolean) = userPrefs.saveNotificationSubuh(enabled)
    suspend fun saveNotificationDzuhur(enabled: Boolean) = userPrefs.saveNotificationDzuhur(enabled)
    suspend fun saveNotificationAshar(enabled: Boolean) = userPrefs.saveNotificationAshar(enabled)
    suspend fun saveNotificationMaghrib(enabled: Boolean) = userPrefs.saveNotificationMaghrib(enabled)
    suspend fun saveNotificationIsya(enabled: Boolean) = userPrefs.saveNotificationIsya(enabled)
    suspend fun saveReminderBeforePrayer(enabled: Boolean) = userPrefs.saveReminderBeforePrayer(enabled)
    suspend fun saveQuranFontSize(size: Float) = userPrefs.saveQuranFontSize(size)
    suspend fun saveIntentionalTheme(theme: Int) = userPrefs.saveIntentionalTheme(theme)
}
