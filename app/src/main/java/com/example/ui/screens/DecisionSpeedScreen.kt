package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viewmodel.MainViewModel
import kotlin.math.abs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DecisionSpeedScreen(
    viewModel: MainViewModel,
    onNavigateBack: () -> Unit
) {
    var gameState by remember { mutableStateOf(GameState.IDLE) }
    var score by remember { mutableStateOf(0) }
    var currentRound by remember { mutableStateOf(0) }
    var reactionTimes by remember { mutableStateOf(listOf<Long>()) }
    var startTime by remember { mutableStateOf(0L) }
    val maxRounds = 12

    var equation by remember { mutableStateOf("") }
    var isCorrect by remember { mutableStateOf(true) }

    fun generateEquation() {
        val op = listOf("+", "-", "*").random()
        val a = (1..15).random()
        val b = (1..15).random()
        
        val actualAns = when(op) {
            "+" -> a + b
            "-" -> a - b
            else -> Math.min(a, 9) * Math.min(b, 9) // Keep multiplication easy
        }

        isCorrect = Math.random() > 0.5
        val displayAns = if (isCorrect) {
            actualAns
        } else {
            actualAns + listOf(-2, -1, 1, 2).random()
        }

        equation = "$a $op $b = $displayAns"
        startTime = System.currentTimeMillis()
    }

    LaunchedEffect(gameState, currentRound) {
        if (gameState == GameState.PLAYING) {
            if (currentRound >= maxRounds) {
                gameState = GameState.FINISHED
                val accuracy = (score * 100) / maxRounds
                val avgReactionMs = if(reactionTimes.isNotEmpty()) reactionTimes.average().toLong() else 0L
                viewModel.saveGameResult("DecisionSpeed", accuracy, avgReactionMs)
            } else {
                generateEquation()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Decision Speed", color = MaterialTheme.colorScheme.onBackground) },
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
                        Text("Decide if the equation is True or False.", color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(32.dp))
                        Button(
                            onClick = { gameState = GameState.PLAYING; currentRound = 0; score = 0; reactionTimes = emptyList() },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("Start Game", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                GameState.PLAYING -> {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Round: $currentRound/$maxRounds", color = MaterialTheme.colorScheme.onBackground)
                            Text("Score: $score", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        }
                        
                        Spacer(Modifier.weight(1f))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(MaterialTheme.colorScheme.surface),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = equation,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(Modifier.weight(1f))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Button(
                                onClick = { 
                                    if (!isCorrect) score++
                                    reactionTimes = reactionTimes + (System.currentTimeMillis() - startTime)
                                    currentRound++
                                },
                                modifier = Modifier.weight(1f).height(72.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                            ) { Text("FALSE", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onError) }
                            
                            Button(
                                onClick = { 
                                    if (isCorrect) score++
                                    reactionTimes = reactionTimes + (System.currentTimeMillis() - startTime)
                                    currentRound++
                                },
                                modifier = Modifier.weight(1f).height(72.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                            ) { Text("TRUE", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White) }
                        }
                        Spacer(Modifier.height(32.dp))
                    }
                }
                GameState.FINISHED -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("Session Complete!", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(16.dp))
                        Text("Accuracy: ${(score*100)/maxRounds}%", color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.titleLarge)
                        Text("Avg Reaction: ${reactionTimes.average().toLong()}ms", color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.titleMedium)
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
