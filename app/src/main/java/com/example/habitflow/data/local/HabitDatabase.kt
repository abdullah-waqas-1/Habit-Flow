package com.example.habitflow.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.habitflow.data.local.entities.HabitCompletionEntity
import com.example.habitflow.data.local.entities.HabitEntity

@Database(entities = [HabitEntity::class, HabitCompletionEntity::class], version = 1, exportSchema = false)
abstract class HabitDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
}