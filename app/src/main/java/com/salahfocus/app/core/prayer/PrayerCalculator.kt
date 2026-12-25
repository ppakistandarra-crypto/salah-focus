package com.salahfocus.app.core.prayer

import java.time.LocalTime

data class PrayerTimes(
    val fajr: LocalTime,
    val dhuhr: LocalTime,
    val asr: LocalTime,
    val maghrib: LocalTime,
    val isha: LocalTime
)

object PrayerCalculator {
    fun calculateDailyTimes(): PrayerTimes {
        return PrayerTimes(
            fajr = LocalTime.of(5, 15),
            dhuhr = LocalTime.of(12, 10),
            asr = LocalTime.of(15, 30),
            maghrib = LocalTime.of(17, 30),
            isha = LocalTime.of(19, 0)
        )
    }
}

