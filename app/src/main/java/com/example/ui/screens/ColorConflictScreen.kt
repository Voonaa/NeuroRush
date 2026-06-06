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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viewmodel.MainViewModel
import kotlin.random.Random

// Add stroke equivalent Stroop colors avoiding dark theme clashes
val colorMap = listOf(
    Pair("RED", Color(0xFFF44336)),
    Pair("BLUE", Color(0xFF2196F3)),
    Pair("GREEN", Color(0xFF4CAF50)),
    Pair("YELLOW", Color(0xFFFFC107)),
    Pair("PURPLE", Color(0xFF9C27B0))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorConflictScreen(
    viewModel: MainViewModel,
    onNavigateBack: () -> Unit
) {
    var gameState by remember { mutableStateOf(GameState.IDLE) }
    var score by remember { mutableStateOf(0) }
    var currentRound by remember { mutableStateOf(0) }
    var reactionTimes by remember { mutableStateOf(listOf<Long>()) }
    var startTime by remember { mutableStateOf(0L) }
    val maxRounds = 15

    var targetWord by remember { mutableStateOf("") }
    var targetColorHex by remember { mutableStateOf(Color.White) }
    var choices by remember { mutableStateOf(listOf<String>()) }

    fun generateRound() {
        val wordPair = colorMap.random()
        val colorPair = colorMap.random() // Intentional mismatch
        
        targetWord = wordPair.first
        targetColorHex = colorPair.second

        // Choices should be the text values of colors. The correct answer is the text of the *color* used.
        val correctChoice = colorPair.first
        val wrongChoices = colorMap.map { it.first }.shuffled().filter { it != correctChoice }.take(3)
        
        choices = (listOf(correctChoice) + wrongChoices).shuffled()
        startTime = System.currentTimeMillis()
    }

    LaunchedEffect(gameState, currentRound) {
        if (gameState == GameState.PLAYING) {
            if (currentRound >= maxRounds) {
                gameState = GameState.FINISHED
                val accuracy = (score * 100) / maxRounds
                val avgReactionMs = if(reactionTimes.isNotEmpty()) reactionTimes.average().toLong() else 0L
                viewModel.saveGameResult("ColorConflict", accuracy, avgReactionMs)
            } else {
                generateRound()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Color Conflict", color = MaterialTheme.colorScheme.onBackground) },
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
                        Text("Select the COLOR of the text, not the word.", color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(horizontal = 32.dp))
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
                                text = targetWord,
                                color = targetColorHex,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp
                            )
                        }

                        Spacer(Modifier.weight(1f))

                        // Choices grid
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { 
                                        val correct = colorMap.find { it.first == choices[0] }?.first == colorMap.find { it.second == targetColorHex }?.first
                                        if (correct) score++
                                        reactionTimes = reactionTimes + (System.currentTimeMillis() - startTime)
                                        currentRound++
                                    },
                                    modifier = Modifier.weight(1f).height(64.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                                ) { Text(choices.getOrElse(0){""}, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSecondary) }
                                
                                Button(
                                    onClick = { 
                                        val correct = colorMap.find { it.first == choices[1] }?.first == colorMap.find { it.second == targetColorHex }?.first
                                        if (correct) score++
                                        reactionTimes = reactionTimes + (System.currentTimeMillis() - startTime)
                                        currentRound++
                                    },
                                    modifier = Modifier.weight(1f).height(64.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                                ) { Text(choices.getOrElse(1){""}, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSecondary) }
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { 
                                        val correct = colorMap.find { it.first == choices[2] }?.first == colorMap.find { it.second == targetColorHex }?.first
                                        if (correct) score++
                                        reactionTimes = reactionTimes + (System.currentTimeMillis() - startTime)
                                        currentRound++
                                    },
                                    modifier = Modifier.weight(1f).height(64.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                                ) { Text(choices.getOrElse(2){""}, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSecondary) }
                                
                                Button(
                                    onClick = { 
                                        val correct = colorMap.find { it.first == choices[3] }?.first == colorMap.find { it.second == targetColorHex }?.first
                                        if (correct) score++
                                        reactionTimes = reactionTimes + (System.currentTimeMillis() - startTime)
                                        currentRound++
                                    },
                                    modifier = Modifier.weight(1f).height(64.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                                ) { Text(choices.getOrElse(3){""}, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSecondary) }
                            }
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
