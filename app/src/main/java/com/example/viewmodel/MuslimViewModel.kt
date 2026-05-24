package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Vibrator
import android.os.VibrationEffect
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.entity.Bookmark
import com.example.data.local.entity.Note
import com.example.data.local.entity.Tracker
import com.example.domain.model.*
import com.example.domain.usecase.SalatTimes
import com.example.domain.usecase.SalatCalculator
import com.example.repository.MuslimRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.*

class MuslimViewModel(application: Application) : AndroidViewModel(application), SensorEventListener {

    private val repository = MuslimRepository(application)
    private val sensorManager = application.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    // UI States from Repository
    val onboardingCompleted = repository.onboardingCompleted.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val selectedCity = repository.selectedCity.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Jakarta")
    val calculationMethod = repository.calculationMethod.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "KEMENAG")
    val quranFontSize = repository.quranFontSize.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 1.0f)
    val intentionalTheme = repository.intentionalTheme.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val notificationSubuh = repository.notificationSubuh.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val notificationDzuhur = repository.notificationDzuhur.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val notificationAshar = repository.notificationAshar.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val notificationMaghrib = repository.notificationMaghrib.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val notificationIsya = repository.notificationIsya.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val reminderBeforePrayer = repository.reminderBeforePrayer.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val allBookmarks = repository.allBookmarks.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allTrackers = repository.allTrackers.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allNotes = repository.allNotes.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val salatTimes = repository.todaySalatTimes.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SalatTimes("04:30", "05:45", "12:00", "15:15", "18:00", "19:15"))

    // Countdown and Clock states
    private val _countdownText = MutableStateFlow("Subuh dalam --:--:--")
    val countdownText: StateFlow<String> = _countdownText.asStateFlow()

    private val _nextSalatName = MutableStateFlow("Subuh")
    val nextSalatName: StateFlow<String> = _nextSalatName.asStateFlow()

    private val _currentTimeText = MutableStateFlow("12:00")
    val currentTimeText: StateFlow<String> = _currentTimeText.asStateFlow()

    // Quran Screens states
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val filteredSurahs = combine(_searchQuery, flow { emit(QuranData.surahs) }) { query, list ->
        if (query.isBlank()) {
            list
        } else {
            list.filter { it.latinName.contains(query, ignoreCase = true) || it.translation.contains(query, ignoreCase = true) }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), QuranData.surahs)

    private val _selectedSurah = MutableStateFlow<Surah?>(null)
    val selectedSurah: StateFlow<Surah?> = _selectedSurah.asStateFlow()

    private val _selectedSurahVerses = MutableStateFlow<List<Verse>>(emptyList())
    val selectedSurahVerses: StateFlow<List<Verse>> = _selectedSurahVerses.asStateFlow()

    // Murottal Simulator
    private val _isAudioPlaying = MutableStateFlow(false)
    val isAudioPlaying: StateFlow<Boolean> = _isAudioPlaying.asStateFlow()

    private val _audioVerseIndex = MutableStateFlow(0)
    val audioVerseIndex: StateFlow<Int> = _audioVerseIndex.asStateFlow()

    private var audioJob: Job? = null

    // Daily habit tracker matching today's date
    val todayDateString: String
        get() = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    val todayTracker = repository.getTrackerForDate(todayDateString)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), Tracker(date = todayDateString))

    // Electronic Tasbih & Dhikr Counters
    private val _activeDhikrIndex = MutableStateFlow(0)
    val activeDhikrIndex: StateFlow<Int> = _activeDhikrIndex.asStateFlow()

    private val _tasbihCount = MutableStateFlow(0)
    val tasbihCount: StateFlow<Int> = _tasbihCount.asStateFlow()

    private val _dhikrType = MutableStateFlow("Pagi") // "Pagi", "Petang", "Mandiri"
    val dhikrType: StateFlow<String> = _dhikrType.asStateFlow()

    // Magnetic Compass Hardware States
    private val _azimuth = MutableStateFlow(0f)
    val azimuth: StateFlow<Float> = _azimuth.asStateFlow()

    private val _qiblaAngle = MutableStateFlow(295f) // Qibla angle from Indonesia is approx 295 degrees (West-North-West)
    val qiblaAngle: StateFlow<Float> = _qiblaAngle.asStateFlow()

    private var gravityValues = FloatArray(3)
    private var geomagneticValues = FloatArray(3)
    private var hasGravity = false
    private var hasGeomagnetic = false

    init {
        // Start live clock and countdown timer loop
        startClockAndTimerLoop()
        
        // Register magnetic sensors
        val magnSensor = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)
        val accelSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        sensorManager.registerListener(this, magnSensor, SensorManager.SENSOR_DELAY_UI)
        sensorManager.registerListener(this, accelSensor, SensorManager.SENSOR_DELAY_UI)
    }

    private fun startClockAndTimerLoop() {
        viewModelScope.launch {
            while (true) {
                // Update time display
                val fullFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                val clockFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
                val now = Date()
                _currentTimeText.value = clockFormat.format(now)

                // Calculate Salat countdown
                updateSalatCountdown()

                delay(1000)
            }
        }
    }

    private fun updateSalatCountdown() {
        val schedule = salatTimes.value
        val now = Calendar.getInstance()
        val currHour = now.get(Calendar.HOUR_OF_DAY)
        val currMin = now.get(Calendar.MINUTE)
        val currSec = now.get(Calendar.SECOND)
        val currentInSeconds = currHour * 3600 + currMin * 60 + currSec

        // Convert times to seconds
        val subuhSec = timeToSeconds(schedule.subuh)
        val syuruqSec = timeToSeconds(schedule.syuruq)
        val dzuhurSec = timeToSeconds(schedule.dzuhur)
        val asharSec = timeToSeconds(schedule.ashar)
        val maghribSec = timeToSeconds(schedule.maghrib)
        val isyaSec = timeToSeconds(schedule.isya)

        val nextSec: Int
        val label: String

        when {
            currentInSeconds < subuhSec -> {
                nextSec = subuhSec
                label = "Subuh"
            }
            currentInSeconds < dzuhurSec -> {
                nextSec = dzuhurSec
                label = "Dzuhur"
            }
            currentInSeconds < asharSec -> {
                nextSec = asharSec
                label = "Ashar"
            }
            currentInSeconds < maghribSec -> {
                nextSec = maghribSec
                label = "Maghrib"
            }
            currentInSeconds < isyaSec -> {
                nextSec = isyaSec
                label = "Isya"
            }
            else -> {
                // Next salat is tomorrow's Subuh
                nextSec = subuhSec + 24 * 3600
                label = "Subuh (Esok)"
            }
        }

        val diff = nextSec - currentInSeconds
        val hours = diff / 3600
        val mins = (diff % 3600) / 60
        val secs = diff % 60

        _nextSalatName.value = label.replace(" (Esok)", "")
        _countdownText.value = String.format("%s %02d:%02d:%02d lagi", label, hours, mins, secs)
    }

    private fun timeToSeconds(timeStr: String): Int {
        return try {
            val parts = timeStr.split(":")
            val h = parts[0].toInt()
            val m = parts[1].toInt()
            h * 3600 + m * 60
        } catch (e: Exception) {
            12 * 3600 // fallback
        }
    }

    // Settings modifiers
    fun setCity(city: String) {
        viewModelScope.launch {
            repository.saveSelectedCity(city)
            // recalculate bearing relative to Mekkah for compass
            val (lat, lon) = SalatCalculator.cityCoordinates[city] ?: Pair(-6.2088, 106.8456)
            calculateQiblaBearing(lat, lon)
        }
    }

    fun setCalculationMethod(method: String) {
        viewModelScope.launch {
            repository.saveCalculationMethod(method)
        }
    }

    fun completeOnboarding(city: String, method: String) {
        viewModelScope.launch {
            repository.saveSelectedCity(city)
            repository.saveCalculationMethod(method)
            repository.saveOnboardingCompleted(true)
        }
    }

    fun updateFontSize(scaler: Float) {
        viewModelScope.launch { repository.saveQuranFontSize(scaler) }
    }

    fun updateTheme(themeValue: Int) {
        viewModelScope.launch { repository.saveIntentionalTheme(themeValue) }
    }

    // Toggle specific prayers notification adhan configurations
    fun toggleNotification(prayerName: String, isEnabled: Boolean) {
        viewModelScope.launch {
            when (prayerName.lowercase(Locale.getDefault())) {
                "subuh" -> repository.saveNotificationSubuh(isEnabled)
                "dzuhur" -> repository.saveNotificationDzuhur(isEnabled)
                "ashar" -> repository.saveNotificationAshar(isEnabled)
                "maghrib" -> repository.saveNotificationMaghrib(isEnabled)
                "isya" -> repository.saveNotificationIsya(isEnabled)
            }
        }
    }

    // Bookmarks Business Logic
    fun toggleBookmark(surahNum: Int, surahName: String, verse: Verse) {
        viewModelScope.launch {
            val bookmarkedList = allBookmarks.value
            val match = bookmarkedList.find { it.surahNumber == surahNum && it.verseNumber == verse.number }
            if (match != null) {
                repository.removeBookmark(match)
            } else {
                val item = Bookmark(
                    surahNumber = surahNum,
                    surahName = surahName,
                    verseNumber = verse.number,
                    arabicText = verse.text,
                    translation = verse.translation
                )
                repository.addBookmark(item)
            }
        }
    }

    // Notes Diary Reflections
    fun addReflection(title: String, content: String) {
        viewModelScope.launch {
            if (title.isBlank() || content.isBlank()) return@launch
            val note = Note(
                title = title,
                content = content,
                dateString = todayDateString
            )
            repository.saveNote(note)
        }
    }

    fun deleteReflection(id: Int) {
        viewModelScope.launch {
            repository.deleteNoteById(id)
        }
    }

    // Checkbox Trackers
    fun toggleHabit(habitType: String) {
        viewModelScope.launch {
            repository.toggleHabitForDate(todayDateString, habitType)
            vibrateDevice(50)
        }
    }

    // Quran view management
    fun selectSurah(surah: Surah?) {
        _selectedSurah.value = surah
        if (surah != null) {
            _selectedSurahVerses.value = QuranData.getVersesForSurah(surah.number)
            stopAudio()
            _audioVerseIndex.value = 0
        } else {
            _selectedSurahVerses.value = emptyList()
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Audio murottal simulator looping through verses
    fun toggleAudio() {
        if (_isAudioPlaying.value) {
            stopAudio()
        } else {
            startAudioSimulation()
        }
    }

    private fun startAudioSimulation() {
        _isAudioPlaying.value = true
        audioJob = viewModelScope.launch {
            val verseCount = _selectedSurahVerses.value.size
            if (verseCount == 0) {
                _isAudioPlaying.value = false
                return@launch
            }
            while (true) {
                // simulate playing of a single verse
                delay(6000) // approx 6 seconds per verse
                if (!_isAudioPlaying.value) break
                val nextIndex = _audioVerseIndex.value + 1
                if (nextIndex < verseCount) {
                    _audioVerseIndex.value = nextIndex
                    vibrateDevice(30)
                } else {
                    stopAudio()
                    break
                }
            }
        }
    }

    fun playSpecificVerse(index: Int) {
        stopAudio()
        _audioVerseIndex.value = index
        startAudioSimulation()
    }

    private fun stopAudio() {
        _isAudioPlaying.value = false
        audioJob?.cancel()
        audioJob = null
    }

    // Tasbih operations
    fun setDhikrCategory(type: String) {
        _dhikrType.value = type
        _activeDhikrIndex.value = 0
        _tasbihCount.value = 0
    }

    fun incrementTasbih() {
        val list = when (_dhikrType.value) {
            "Pagi" -> IslamicSupplications.morningDhikr
            "Petang" -> IslamicSupplications.eveningDhikr
            else -> null
        }
        val target = list?.getOrNull(_activeDhikrIndex.value)?.target ?: 33
        
        val nextCount = _tasbihCount.value + 1
        if (nextCount <= target) {
            _tasbihCount.value = nextCount
            vibrateDevice(60)
            if (nextCount == target) {
                vibrateDevice(200) // Long vibrate on meeting goal
                // auto jump to next dhikr after 1.5s delay
                viewModelScope.launch {
                    delay(1200)
                    if (list != null && _activeDhikrIndex.value + 1 < list.size) {
                        _activeDhikrIndex.value = _activeDhikrIndex.value + 1
                        _tasbihCount.value = 0
                    }
                }
            }
        } else {
            // cycle or overflow
            _tasbihCount.value = 1
            vibrateDevice(60)
        }
    }

    fun resetTasbih() {
        _tasbihCount.value = 0
    }

    fun prevDhikr() {
        if (_activeDhikrIndex.value > 0) {
            _activeDhikrIndex.value = _activeDhikrIndex.value - 1
            _tasbihCount.value = 0
        }
    }

    fun nextDhikr() {
        val list = when (_dhikrType.value) {
            "Pagi" -> IslamicSupplications.morningDhikr
            "Petang" -> IslamicSupplications.eveningDhikr
            else -> emptyList()
        }
        if (_activeDhikrIndex.value + 1 < list.size) {
            _activeDhikrIndex.value = _activeDhikrIndex.value + 1
            _tasbihCount.value = 0
        }
    }

    // Helper vibrations triggering
    private fun vibrateDevice(durationMs: Long) {
        val vibrator = getApplication<Application>().getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(durationMs)
        }
    }

    // Qibla Bearing Calculation From Lat & Lon to Kaaba (Lat: 21.4225, Lon: 39.8262)
    private fun calculateQiblaBearing(lat: Double, lon: Double) {
        val kaabaLat = 21.4225
        val kaabaLon = 39.8262

        val phi1 = lat * PI / 180.0
        val phi2 = kaabaLat * PI / 180.0
        val lambda1 = lon * PI / 180.0
        val lambda2 = kaabaLon * PI / 180.0

        val y = sin(lambda2 - lambda1)
        val x = cos(phi1) * sin(phi2) - sin(phi1) * cos(phi2) * cos(lambda2 - lambda1)
        var qHeading = atan2(y, x) * 180.0 / PI
        qHeading = (qHeading + 360.0) % 360.0
        _qiblaAngle.value = qHeading.toFloat()
    }

    // Sensor handling overrides
    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(event.values, 0, gravityValues, 0, event.values.size)
            hasGravity = true
        } else if (event.sensor.type == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(event.values, 0, geomagneticValues, 0, event.values.size)
            hasGeomagnetic = true
        }

        if (hasGravity && hasGeomagnetic) {
            val R = FloatArray(9)
            val I = FloatArray(9)
            if (SensorManager.getRotationMatrix(R, I, gravityValues, geomagneticValues)) {
                val orientation = FloatArray(3)
                SensorManager.getOrientation(R, orientation)
                var azDeg = (orientation[0] * 180f / PI.toFloat())
                azDeg = (azDeg + 360f) % 360f
                _azimuth.value = azDeg
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onCleared() {
        super.onCleared()
        sensorManager.unregisterListener(this)
        stopAudio()
    }
}
