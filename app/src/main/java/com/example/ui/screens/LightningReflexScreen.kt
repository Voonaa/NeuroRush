package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.viewmodel.MainViewModel
import kotlinx.coroutines.delay
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LightningReflexScreen(
    viewModel: MainViewModel,
    onNavigateBack: () -> Unit
) {
    var gameState by remember { mutableStateOf(GameState.IDLE) }
    var targetX by remember { mutableStateOf(0) }
    var targetY by remember { mutableStateOf(0) }
    var reactionTimes by remember { mutableStateOf(listOf<Long>()) }
    var startTime by remember { mutableStateOf(0L) }
    val maxRounds = 10

    val config = LocalConfiguration.current
    val screenWidth = config.screenWidthDp
    val screenHeight = config.screenHeightDp

    fun spawnTarget() {
        targetX = Random.nextInt(40, screenWidth - 80)
        targetY = Random.nextInt(100, screenHeight - 200)
        startTime = System.currentTimeMillis()
    }

    LaunchedEffect(gameState, reactionTimes.size) {
        if (gameState == GameState.PLAYING) {
            if (reactionTimes.size >= maxRounds) {
                gameState = GameState.FINISHED
                val avg = reactionTimes.average().toLong()
                viewModel.saveGameResult("Lightning", 100, avg) // Example: score is 100% since no misses tracked in this simple version
            } else {
                // Random delay before spawning next target to prevent anticipation
                delay(Random.nextLong(400, 1500))
                spawnTarget()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lightning Reflex", color = MaterialTheme.colorScheme.onBackground) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onBackground)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (gameState) {
                GameState.IDLE -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("Tap the targets as fast as you can.", color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(32.dp))
                        Button(
                            onClick = { gameState = GameState.PLAYING; reactionTimes = emptyList() },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("Start Game", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                GameState.PLAYING -> {
                    // Score hud
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Round: ${reactionTimes.size}/$maxRounds", color = MaterialTheme.colorScheme.onBackground)
                        val avg = if(reactionTimes.isNotEmpty()) reactionTimes.average().toInt() else 0
                        Text("Avg: ${avg}ms", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }

                    if (startTime > 0L) {
                        Box(
                            modifier = Modifier
                                .offset { IntOffset(targetX.dp.roundToPx(), targetY.dp.roundToPx()) }
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.tertiary)
                                .clickable {
                                    val reactionTime = System.currentTimeMillis() - startTime
                                    reactionTimes = reactionTimes + reactionTime
                                    startTime = 0L // Hide until next spawn
                                }
                        )
                    }
                }
                GameState.FINISHED -> {
                    val averageMs = reactionTimes.average().toLong()
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("Session Complete!", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(16.dp))
                        Text("Average Reaction: ${averageMs}ms", color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(32.dp))
                        Button(
                            onClick = { gameState = GameState.IDLE },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                        ) {
                            Text("Play Again", color = MaterialTheme.colorScheme.onSecondary)
                        }
                    }
                }
            }
        }
    }
}

enum class GameState { IDLE, PLAYING, FINISHED }
