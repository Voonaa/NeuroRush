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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.offset
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.GameCard
import com.example.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: MainViewModel,
    onNavigateToLightning: () -> Unit,
    onNavigateToColor: () -> Unit,
    onNavigateToDecision: () -> Unit,
    onNavigateToRanking: () -> Unit,
) {
    val sessions by viewModel.allSessions.collectAsStateWithLifecycle()

    val avgReaction = if (sessions.isNotEmpty()) {
        sessions.map { it.averageReactionTimeMs }.average().toLong()
    } else 0L

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                            .padding(2.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                                .background(Brush.linearGradient(listOf(Color(0xFFFFB300), Color(0xFFFFC107)))),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("JD", color = Color.Black, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                    Column {
                        Text("BRAIN RANK", color = MaterialTheme.colorScheme.onBackground.copy(alpha=0.5f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold, letterSpacing = 2.sp)
                        Text(viewModel.getUserRank(sessions.size), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha=0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = MaterialTheme.colorScheme.tertiary)
                }
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF121212).copy(alpha=0.9f))
                    .border(1.dp, Color.White.copy(alpha=0.05f))
                    .navigationBarsPadding()
                    .padding(horizontal = 32.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.GridView, contentDescription = "Dashboard", tint = MaterialTheme.colorScheme.primary)
                    Text("DASHBOARD", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top=4.dp)) {
                    Icon(Icons.Default.FitnessCenter, contentDescription = "Train", tint = Color.White.copy(alpha=0.4f))
                    Text("TRAIN", color = Color.White.copy(alpha=0.4f), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Box(
                    modifier = Modifier
                        .offset(y = (-24).dp)
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .border(4.dp, Color(0xFF0F0F0F), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.Black, modifier = Modifier.size(32.dp))
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(top=4.dp).clickable { onNavigateToRanking() }
                ) {
                    Icon(Icons.Default.Leaderboard, contentDescription = "Ranking", tint = Color.White.copy(alpha=0.4f))
                    Text("RANKING", color = Color.White.copy(alpha=0.4f), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top=4.dp)) {
                    Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White.copy(alpha=0.4f))
                    Text("PROFILE", color = Color.White.copy(alpha=0.4f), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(32.dp))
                        .background(Brush.linearGradient(listOf(Color(0xFF1E1E1E), Color(0xFF121212))))
                        .border(1.dp, Color.White.copy(alpha=0.1f), RoundedCornerShape(32.dp))
                        .padding(24.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column {
                                Text("Avg. Reaction Speed", color = Color.White.copy(alpha=0.6f), style = MaterialTheme.typography.bodySmall)
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text(if (avgReaction > 0) "$avgReaction" else "--", color = MaterialTheme.colorScheme.primary, fontSize = 48.sp, fontWeight = FontWeight.Black, letterSpacing = (-2).sp)
                                    Text("ms", color = MaterialTheme.colorScheme.primary, fontSize = 20.sp, modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha=0.2f))
                                    .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha=0.3f), RoundedCornerShape(16.dp))
                                    .padding(horizontal = 12.dp, vertical = 4.dp)
                            ) {
                                Text("+12%", color = MaterialTheme.colorScheme.primary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        
                        Spacer(Modifier.height(24.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            val heights = listOf(0.4f, 0.6f, 0.5f, 0.85f, 0.7f, 0.45f, 0.3f)
                            val colorsAlpha = listOf(0.2f, 0.3f, 0.4f, 0.6f, 1f, 0.4f, 0.2f)
                            for (i in heights.indices) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight(heights[i])
                                        .clip(RoundedCornerShape(topStart = 2.dp, topEnd = 2.dp))
                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = colorsAlpha[i]))
                                )
                            }
                        }
                    }
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Box(
                        modifier = Modifier.weight(1f).height(120.dp).clip(RoundedCornerShape(24.dp))
                            .background(Color(0xFF1E1E1E).copy(alpha=0.6f))
                            .border(1.dp, Color.White.copy(alpha=0.05f), RoundedCornerShape(24.dp)).padding(16.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                            Box(modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFF2196F3).copy(alpha=0.1f)), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Psychology, null, tint = Color(0xFF2196F3), modifier = Modifier.size(20.dp))
                            }
                            Column {
                                Text("Sessions", color = Color.White.copy(alpha=0.4f), fontSize = 12.sp)
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text("${sessions.size}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                    Text("/TOTAL", color = Color.White.copy(alpha=0.3f), fontSize = 10.sp, modifier = Modifier.padding(bottom = 3.dp, start = 2.dp))
                                }
                            }
                        }
                    }
                    
                    Box(
                        modifier = Modifier.weight(1f).height(120.dp).clip(RoundedCornerShape(24.dp))
                            .background(Color(0xFF1E1E1E).copy(alpha=0.6f))
                            .border(1.dp, Color.White.copy(alpha=0.05f), RoundedCornerShape(24.dp)).padding(16.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                            Box(modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFF4CAF50).copy(alpha=0.1f)), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.VerifiedUser, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(20.dp))
                            }
                            Column {
                                Text("Accuracy", color = Color.White.copy(alpha=0.4f), fontSize = 12.sp)
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text("98.4", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                    Text("%", color = Color.White.copy(alpha=0.3f), fontSize = 10.sp, modifier = Modifier.padding(bottom = 3.dp, start = 2.dp))
                                }
                            }
                        }
                    }
                }
            }

            item {
                Text("Training Modules", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp), color=MaterialTheme.colorScheme.onBackground)
            }

            item {
                GameCard(
                    title = "Lightning Reflex",
                    description = "Improve raw reaction time by hitting rapid targets.",
                    icon = Icons.Default.Bolt,
                    onClick = onNavigateToLightning
                )
            }
            
            item {
                GameCard(
                    title = "Color Conflict",
                    description = "Stroop test to improve cognitive control and processing speed.",
                    icon = Icons.Default.ColorLens,
                    onClick = onNavigateToColor
                )
            }

            item {
                GameCard(
                    title = "Decision Speed",
                    description = "Train fast, accurate decision making under pressure.",
                    icon = Icons.Default.Timer,
                    onClick = onNavigateToDecision
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
