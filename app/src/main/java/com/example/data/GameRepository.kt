package com.example.data

import kotlinx.coroutines.flow.Flow

class GameRepository(private val sessionDao: SessionDao) {
    val allSessions: Flow<List<GameSession>> = sessionDao.getAllSessions()

    fun getSessionsByType(type: String) = sessionDao.getSessionsByType(type)

    suspend fun insertSession(session: GameSession) {
        sessionDao.insertSession(session)
    }
}
