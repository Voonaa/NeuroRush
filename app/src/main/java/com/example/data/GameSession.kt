package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_sessions")
data class GameSession(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val gameType: String, // e.g. "lightning", "color", "decision"
    val score: Int, // e.g. accuracy percentage or score
    val averageReactionTimeMs: Long,
    val timestamp: Long = System.currentTimeMillis()
)
