package com.example.repository

import android.content.Context
import com.example.data.api.AladhanApiService
import com.example.domain.usecase.SalatTimes
import com.example.domain.usecase.SalatCalculator
import com.example.data.pref.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar
import java.text.SimpleDateFormat
import java.util.Locale

class PrayerRepository(private val context: Context) {

    private val apiService = AladhanApiService.create()
    private val userPrefs = UserPreferences(context)

    // Holds Hijri string state fetched dynamically from Aladhan
    private var cachedHijriDate: String = ""

    fun getHijriDateCached(): String {
        if (cachedHijriDate.isEmpty()) {
            // standard offline default calculation representation
            val today = Calendar.getInstance()
            // simple approximate offset
            val df = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
            return "14 Dzulqa'dah 1447 H / " + df.format(today.time)
        }
        return cachedHijriDate
    }

    suspend fun getSalatTimes(city: String, method: String, lat: Double? = null, lon: Double? = null): SalatTimes = withContext(Dispatchers.IO) {
        try {
            val response = if (lat != null && lon != null) {
                apiService.getTimingsByCoordinates(latitude = lat, longitude = lon, method = mapMethodToId(method))
            } else {
                apiService.getTimingsByCity(city = city, country = "Indonesia", method = mapMethodToId(method))
            }

            if (response.code == 200) {
                val timings = response.data.timings
                val hijri = response.data.date.hijri
                cachedHijriDate = "${hijri.day} ${hijri.month.en} ${hijri.year} H"
                
                SalatTimes(
                    subuh = timings.Fajr.substring(0, 5),
                    syuruq = timings.Sunrise.substring(0, 5),
                    dzuhur = timings.Dhuhr.substring(0, 5),
                    ashar = timings.Asr.substring(0, 5),
                    maghrib = timings.Maghrib.substring(0, 5),
                    isya = timings.Isha.substring(0, 5)
                )
            } else {
                calculateSalatTimesOffline(city, method, lat, lon)
            }
        } catch (e: Exception) {
            calculateSalatTimesOffline(city, method, lat, lon)
        }
    }

    private fun calculateSalatTimesOffline(city: String, method: String, lat: Double?, lon: Double?): SalatTimes {
        val coords = if (lat != null && lon != null) {
            Pair(lat, lon)
        } else {
            SalatCalculator.cityCoordinates[city] ?: Pair(-6.2088, 106.8456)
        }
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

    private fun mapMethodToId(method: String): Int {
        return when (method.uppercase(Locale.getDefault())) {
            "MWL" -> 3
            "ISNA" -> 2
            "EGYPT" -> 5
            "KEMENAG" -> 2 // Close mapping to ISNA / Egyptian standard defaults
            else -> 2
        }
    }
}
