package com.example.habitflow.ui.screens.addhabit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habitflow.data.local.entities.HabitEntity
import com.example.habitflow.data.repository.HabitRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddHabitViewModel @Inject constructor(
    private val repository: HabitRepository
) : ViewModel() {

    fun saveHabit(
        title: String,
        frequency: String,
        hasReminder: Boolean,
        reminderTime: Long?
    ) {
        if (title.isBlank()) return

        viewModelScope.launch {
            val habit = HabitEntity(
                title = title.trim(),
                frequency = frequency,
                isReminderEnabled = hasReminder,
                reminderTime = if (hasReminder) reminderTime else null
            )
            repository.addHabit(habit)
        }
    }
}