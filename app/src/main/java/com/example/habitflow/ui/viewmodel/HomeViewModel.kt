package com.example.habitflow.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habitflow.data.repository.HabitRepository
import com.example.habitflow.model.HabitWithStreak
import com.example.habitflow.util.DateUtils
import com.example.habitflow.util.StreakCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HabitRepository
) : ViewModel() {

    val homeUiState: StateFlow<HomeUiState> = combine(
        repository.getHabits(),
        repository.getAllCompletions()
    ) { habits, completions ->

        val today = DateUtils.getCurrentDate()

        val habitsWithStreaks = habits.map { habit ->
            val habitCompletions = completions
                .filter { it.habitId == habit.id }
                .map { it.date }

            HabitWithStreak(
                habit = habit,
                streak = StreakCalculator.calculateStreak(habitCompletions),
                isCompletedToday = habitCompletions.contains(today)
            )
        }

        if (habitsWithStreaks.isEmpty()) {
            HomeUiState.Empty
        } else {
            HomeUiState.Success(habitsWithStreaks)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState.Loading
    )

    fun toggleHabit(habitId: Int, isCompleted: Boolean) {
        viewModelScope.launch {
            val date = DateUtils.getCurrentDate()
            repository.toggleCompletion(habitId, date, isCompleted)
        }
    }

    fun deleteHabit(habitId: Int) {
        viewModelScope.launch {
        }
    }

    fun deleteHabit(habit: com.example.habitflow.data.local.entities.HabitEntity) {
        viewModelScope.launch {
            repository.deleteHabit(habit)
        }
    }

}

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data class Success(val habits: List<HabitWithStreak>) : HomeUiState
}