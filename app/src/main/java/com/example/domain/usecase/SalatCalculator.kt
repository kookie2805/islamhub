package com.example.domain.usecase

import java.util.Calendar
import java.util.TimeZone
import kotlin.math.*

data class SalatTimes(
    val subuh: String,
    val syuruq: String,
    val dzuhur: String,
    val ashar: String,
    val maghrib: String,
    val isya: String
)

object SalatCalculator {

    // Preset coordinates for manual Indonesian city fallback
    val cityCoordinates = mapOf(
        "Jakarta" to Pair(-6.2088, 106.8456),
        "Surabaya" to Pair(-7.2575, 112.7521),
        "Bandung" to Pair(-6.9175, 107.6191),
        "Medan" to Pair(3.5952, 98.6722),
        "Yogyakarta" to Pair(-7.7956, 110.3695),
        "Makassar" to Pair(-5.1477, 119.4327),
        "Semarang" to Pair(-7.0051, 110.4381),
        "Palembang" to Pair(-2.9761, 104.7754),
        "Denpasar" to Pair(-8.6705, 115.2126),
        "Balikpapan" to Pair(-1.2654, 116.8253)
    )

    fun calculateTimesForDate(
        latitude: Double,
        longitude: Double,
        timezoneOffsetHours: Double = 7.0, // Default Western Indonesia Time (WIB)
        date: Calendar = Calendar.getInstance(),
        method: String = "KEMENAG" // KEMENAG: Subuh=20.0, Isya=18.0
    ): SalatTimes {
        val julianDate = getJulianDate(date)
        val d = julianDate - 2451545.0

        // Mean anomaly of the Sun
        val g = fixAngle(357.529 + 0.98560028 * d)
        // Mean longitude of the Sun
        val q = fixAngle(280.459 + 0.98564736 * d)
        // Geocentric apparent ecliptic longitude
        val L = fixAngle(q + 1.915 * sin(rad(g)) + 0.020 * sin(rad(2 * g)))

        // Obliquity of the ecliptic
        val e = 23.439 - 0.00000036 * d
        // Right Ascension of the Sun
        var RA = deg(atan2(cos(rad(e)) * sin(rad(L)), cos(rad(L)))) / 15.0
        RA = fixHour(RA)

        // Declination of the Sun
        val declination = deg(asin(sin(rad(e)) * sin(rad(L))))

        // Equation of Time (in hours)
        val qHour = q / 15.0
        val EqT = qHour - RA

        // Base noon in timezone-relative hours
        val midDay = fixHour(12.0 + timezoneOffsetHours - (longitude / 15.0) - EqT)

        // Salat Angles based on calculation method
        val (subuhAngle, isyaAngle) = when (method) {
            "MWL" -> Pair(18.0, 17.0)
            "ISNA" -> Pair(15.0, 15.0)
            "Egypt" -> Pair(19.5, 17.5)
            "KEMENAG" -> Pair(20.0, 18.0) // Indonesian Standard
            else -> Pair(20.0, 18.0)
        }

        val subuhHour = midDay - calculateHourAngle(-subuhAngle, latitude, declination)
        val syuruqHour = midDay - calculateHourAngle(-0.833, latitude, declination)
        
        // Ashar calculation (Shafi'i/Maliki/Hanbali: shadow multiplier = 1)
        val asharMultiplier = 1.0
        val asharAngle = deg(atan(1.0 / (asharMultiplier + abs(tan(rad(latitude - declination))))))
        val asharHour = midDay + calculateHourAngle(asharAngle, latitude, declination)

        val maghribHour = midDay + calculateHourAngle(-0.833, latitude, declination)
        val isyaHour = midDay + calculateHourAngle(-isyaAngle, latitude, declination)

        return SalatTimes(
            subuh = formatTime(subuhHour),
            syuruq = formatTime(syuruqHour),
            dzuhur = formatTime(midDay),
            ashar = formatTime(asharHour),
            maghrib = formatTime(maghribHour),
            isya = formatTime(isyaHour)
        )
    }

    private fun calculateHourAngle(angle: Double, latitude: Double, declination: Double): Double {
        val rAngle = rad(angle)
        val rLat = rad(latitude)
        val rDecl = rad(declination)
        val cosH = (sin(rAngle) - sin(rLat) * sin(rDecl)) / (cos(rLat) * cos(rDecl))
        if (cosH < -1 || cosH > 1) {
            return 0.0 // Fail safe
        }
        return deg(acos(cosH)) / 15.0
    }

    private fun getJulianDate(calendar: Calendar): Double {
        var year = calendar.get(Calendar.YEAR)
        var month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH) + 
                  (calendar.get(Calendar.HOUR_OF_DAY) + calendar.get(Calendar.MINUTE) / 60.0) / 24.0

        if (month <= 2) {
            year -= 1
            month += 12
        }
        val A = floor(year / 100.0)
        val B = 2 - A + floor(A / 4.0)
        return floor(365.25 * (year + 4716)) + floor(30.6001 * (month + 1)) + day + B - 1524.5
    }

    private fun rad(deg: Double) = deg * PI / 180.0
    private fun deg(rad: Double) = rad * 180.0 / PI

    private fun fixAngle(deg: Double): Double {
        var angle = deg % 360.0
        if (angle < 0) angle += 360.0
        return angle
    }

    private fun fixHour(hour: Double): Double {
        var h = hour % 24.0
        if (h < 0) h += 24.0
        return h
    }

    private fun formatTime(hour: Double): String {
        val totalMinutes = (hour * 60 + 0.5).toInt()
        val h = (totalMinutes / 60) % 24
        val m = totalMinutes % 60
        return String.format("%02d:%02d", h, m)
    }
}
