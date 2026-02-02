package com.example.habitflow.ui.screens.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habitflow.data.repository.HabitRepository
import com.example.habitflow.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import javax.inject.Inject

data class DayStat(
    val dayName: String,
    val totalHabits: Int,
    val completedHabits: Int
) {
    val progress: Float
        get() = if (totalHabits == 0) 0f else completedHabits.toFloat() / totalHabits
}

@HiltViewModel
class StatsViewModel @Inject constructor(
    repository: HabitRepository
) : ViewModel() {

    val statsUiState: StateFlow<List<DayStat>> = combine(
        repository.getHabits(),
        repository.getAllCompletions()
    ) { habits, completions ->

        val last7Days = (0..6).map { i ->
            LocalDate.now().minusDays(i.toLong())
        }.reversed()

        last7Days.map { date ->
            val dateLong = DateUtils.fromLocalDate(date)

            val totalHabits = habits.size

            val completedCount = completions.count { it.date == dateLong }

            DayStat(
                dayName = date.dayOfWeek.name.take(3),
                totalHabits = totalHabits,
                completedHabits = completedCount
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
}