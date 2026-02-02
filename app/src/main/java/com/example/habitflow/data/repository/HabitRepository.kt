package com.example.habitflow.data.repository

import com.example.habitflow.data.local.HabitDao
import com.example.habitflow.data.local.entities.HabitCompletionEntity
import com.example.habitflow.data.local.entities.HabitEntity
import com.example.habitflow.model.HabitWithStreak
import com.example.habitflow.util.DateUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HabitRepository @Inject constructor(
    private val dao: HabitDao
) {

    fun getAllHabitsWithStreaks(): Flow<List<HabitWithStreak>> {
        val today = DateUtils.getCurrentDate()
        return dao.getAllHabits().map { habits ->
            habits.map { habit ->

                HabitWithStreak(
                    habit = habit,
                    streak = 0,
                    isCompletedToday = false
                )
            }
        }
    }

    fun getHabits(): Flow<List<HabitEntity>> = dao.getAllHabits()

    fun getCompletionsForHabit(habitId: Int): Flow<List<HabitCompletionEntity>> =
        dao.getCompletionsForHabit(habitId)

    fun getCompletionsForDate(date: Long): Flow<List<HabitCompletionEntity>> =
        dao.getCompletionsForDate(date)

    suspend fun addHabit(habit: HabitEntity) = dao.insertHabit(habit)
    suspend fun deleteHabit(habit: HabitEntity) = dao.deleteHabit(habit)

    suspend fun toggleCompletion(habitId: Int, date: Long, isCompleted: Boolean) {
        if (isCompleted) {
            dao.insertCompletion(HabitCompletionEntity(habitId = habitId, date = date))
        } else {
            dao.deleteCompletion(habitId, date)
        }
    }

    fun getAllCompletions(): Flow<List<HabitCompletionEntity>> = dao.getAllCompletions()
}