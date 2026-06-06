package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.GameRepository
import com.example.data.GameSession
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: GameRepository

    val allSessions: StateFlow<List<GameSession>>

    init {
        val db = AppDatabase.getDatabase(application)
        repository = GameRepository(db.sessionDao())

        allSessions = repository.allSessions.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
    }

    fun saveGameResult(gameType: String, score: Int, avgReactionMs: Long) {
        viewModelScope.launch {
            val session = GameSession(
                gameType = gameType,
                score = score,
                averageReactionTimeMs = avgReactionMs
            )
            repository.insertSession(session)
        }
    }

    fun getUserRank(sessionCount: Int): String {
        return when {
            sessionCount < 5 -> "Beginner"
            sessionCount < 15 -> "Learner"
            sessionCount < 30 -> "Focused Mind"
            sessionCount < 50 -> "Quick Thinker"
            sessionCount < 75 -> "Sharp Mind"
            sessionCount < 100 -> "Fast Reactor"
            sessionCount < 150 -> "Elite Reflex"
            sessionCount < 250 -> "Mind Master"
            sessionCount < 400 -> "Brain Titan"
            else -> "Neuro Titan"
        }
    }
}
