package com.example.habitflow.util

import java.time.LocalDate

object StreakCalculator {

    fun calculateStreak(completionDates: List<Long>): Int {
        if (completionDates.isEmpty()) return 0

        val sortedDates = completionDates.sortedDescending()
        val today = DateUtils.getCurrentDate()
        val yesterday = DateUtils.fromLocalDate(LocalDate.now().minusDays(1))

        val lastCompletion = sortedDates.first()
        if (lastCompletion != today && lastCompletion != yesterday) {
            return 0
        }

        var streak = 0
        var previousDate = DateUtils.toLocalDate(sortedDates[0])

        streak++

        for (i in 1 until sortedDates.size) {
            val currentDate = DateUtils.toLocalDate(sortedDates[i])

            if (currentDate.plusDays(1) == previousDate) {
                streak++
                previousDate = currentDate
            } else {
                break
            }
        }
        return streak
    }
}