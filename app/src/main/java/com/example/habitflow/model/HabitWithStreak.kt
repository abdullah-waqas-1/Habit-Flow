package com.example.habitflow.model

import com.example.habitflow.data.local.entities.HabitEntity

data class HabitWithStreak(
    val habit: HabitEntity,
    val streak: Int,
    val isCompletedToday: Boolean
)