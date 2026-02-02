package com.example.habitflow.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter

object DateUtils {
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd")

    fun getCurrentDate(): Long {
        return LocalDate.now().format(dateFormatter).toLong()
    }

    fun fromLocalDate(date: LocalDate): Long {
        return date.format(dateFormatter).toLong()
    }

    fun toLocalDate(date: Long): LocalDate {
        return LocalDate.parse(date.toString(), dateFormatter)
    }
}