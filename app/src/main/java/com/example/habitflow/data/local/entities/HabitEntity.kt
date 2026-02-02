package com.example.habitflow.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val frequency: String,

    val reminderTime: Long? = null,
    val isReminderEnabled: Boolean = false,

    val createdAt: Long = System.currentTimeMillis()
)