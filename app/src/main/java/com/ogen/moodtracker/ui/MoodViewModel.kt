package com.ogen.moodtracker.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ogen.moodtracker.data.MoodDatabase
import com.ogen.moodtracker.data.MoodEntry
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class MoodViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = MoodDatabase.get(app).moodDao()

    val entries: StateFlow<List<MoodEntry>> = dao.observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val weekAverage: StateFlow<Double?> = dao.averageSince(
        System.currentTimeMillis() - TimeUnit.DAYS.toMillis(7)
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val totalCount: StateFlow<Int> = dao.count()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    fun add(level: Int, note: String) {
        viewModelScope.launch {
            dao.insert(
                MoodEntry(
                    timestamp = System.currentTimeMillis(),
                    moodLevel = level,
                    note = note.trim()
                )
            )
        }
    }

    fun delete(entry: MoodEntry) {
        viewModelScope.launch { dao.delete(entry) }
    }
}
