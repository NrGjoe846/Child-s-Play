package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonStatusEntity
import com.example.ui.theme.*

// Common Bottom Navigation Bar for Candy Learn
@Composable
fun CandyBottomNavigation(
    currentScreen: Screen,
    onNavigate: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    // Make sure we explicitly apply navigationBarsPadding to respect standard gesture pills
    NavigationBar(
        containerColor = Color.White.copy(alpha = 0.85f),
        tonalElevation = 0.dp,
        modifier = modifier
            .navigationBarsPadding()
            .height(76.dp)
            .shadow(16.dp, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
            .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.6f), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
            .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
    ) {
        val items = listOf(
            Triple("Home", Icons.Default.Home, Screen.HomeDashboard),
            Triple("Learn", Icons.Default.Star, Screen.SubjectsGrid),
            Triple("Map", Icons.Default.PlayArrow, Screen.LearningPath),
            Triple("Tutor", Icons.Default.Face, Screen.AITutor),
            Triple("Profile", Icons.Default.Person, Screen.Profile)
        )

        items.forEach { (label, icon, target) ->
            val isSelected = when {
                currentScreen == target -> true
                target is Screen.SubjectsGrid && currentScreen is Screen.CourseDetail -> true
                target is Screen.SubjectsGrid && currentScreen is Screen.LessonView -> true
                else -> false
            }

            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(target) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = if (isSelected) CandyPink else Color.Gray,
                        modifier = Modifier.size(26.dp)
                    )
                },
                label = {
                    Text(
                        text = label,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Normal,
                        color = if (isSelected) CandyPink else Color.Gray
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xFFFFEBEE)
                )
            )
        }
    }
}

@Composable
fun HomeDashboardScreen(
    userProgress: com.example.data.UserProgressEntity,
    lessons: List<LessonStatusEntity>,
    challenges: List<com.example.data.DailyChallengeEntity>,
    onNavigate: (Screen) -> Unit,
    onCompleteChallenge: (String) -> Unit
) {
    val scrollState = rememberScrollState()

    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.HomeDashboard, onNavigate) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(LightCream)
                .drawBehind {
                    val width = size.width
                    val height = size.height

                    // Pink blur at top-left
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFFFF4D94).copy(alpha = 0.20f), Color.Transparent),
                            center = Offset(width * -0.1f, height * -0.1f),
                            radius = width * 1.0f
                        ),
                        center = Offset(width * -0.1f, height * -0.1f),
                        radius = width * 1.0f
                    )

                    // Sky Blue blur at bottom-right
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFF4CC9FF).copy(alpha = 0.22f), Color.Transparent),
                            center = Offset(width * 1.1f, height * 0.9f),
                            radius = width * 1.2f
                        ),
                        center = Offset(width * 1.1f, height * 0.9f),
                        radius = width * 1.2f
                    )

                    // Yellow/Orange blur top/mid-right
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFFFFD60A).copy(alpha = 0.15f), Color.Transparent),
                            center = Offset(width * 1.05f, height * 0.2f),
                            radius = width * 0.8f
                        ),
                        center = Offset(width * 1.05f, height * 0.2f),
                        radius = width * 0.8f
                    )
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Top Header row with mascot & settings trigger
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White,
                            modifier = Modifier
                                .size(52.dp)
                                .border(2.dp, SkyBlue, CircleShape)
                                .clickable { onNavigate(Screen.Profile) }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(userProgress.avatar, fontSize = 28.sp)
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                "Hello, ${userProgress.name}! 👋",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    color = TextLight,
                                    fontSize = 22.sp
                                )
                            )
                            Text(
                                "Ready to learn something sweet today?",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                    IconButton(
                        onClick = { onNavigate(Screen.Notifications) },
                        modifier = Modifier
                            .background(Color.White, CircleShape)
                            .shadow(2.dp, CircleShape)
                    ) {
                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = CandyPink
                        )
                    }
                }

                // XP Progress Level Card (Image-like representation in Compose)
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, RoundedCornerShape(28.dp))
                        .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(28.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Your Progress",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray
                                )
                                Text(
                                    text = "Level ${userProgress.level}",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Black,
                                    color = TextLight
                                )
                            }
                            Text("🏆", fontSize = 42.sp)
                        }

                        val maxLevelXp = (userProgress.level * 300) + 500
                        val progressFraction = userProgress.xp.toFloat() / maxLevelXp.coerceAtLeast(1)

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${userProgress.xp} XP",
                                    fontSize = 12.sp,
                                    color = CandyPink,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Target: $maxLevelXp XP",
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            LinearProgressIndicator(
                                progress = { progressFraction.coerceIn(0f, 1f) },
                                color = CandyPink,
                                trackColor = Color(0xFFF1ECEF),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(12.dp)
                                    .clip(RoundedCornerShape(6.dp))
                            )
                        }
                    }
                }

                // Streak & Rewards Center row widgets
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onNavigate(Screen.DailyStreak) }
                            .shadow(4.dp, RoundedCornerShape(28.dp))
                            .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(28.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🔥", fontSize = 32.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "${userProgress.streak} Days",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Black,
                                    color = CandyOrange
                                )
                                Text("Active Streak", fontSize = 11.sp, color = Color.Gray)
                            }
                        }
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onNavigate(Screen.RewardsCenter) }
                            .shadow(4.dp, RoundedCornerShape(28.dp))
                            .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(28.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🪙", fontSize = 32.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "${userProgress.coins}",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFD4AF37)
                                )
                                Text("Candy Coins", fontSize = 11.sp, color = Color.Gray)
                            }
                        }
                    }
                }

                // Continue learning card
                val continueLesson = lessons.find { !it.isCompleted && it.isUnlocked } 
                    ?: lessons.firstOrNull()
                
                if (continueLesson != null) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(8.dp, RoundedCornerShape(28.dp))
                            .background(
                                Brush.linearGradient(colors = listOf(SkyBlue, MintGreen)),
                                RoundedCornerShape(28.dp)
                            )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "CURRENT COURSE",
                                    fontSize = 11.sp,
                                    color = Color.White.copy(alpha = 0.9f),
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    continueLesson.title,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color.White
                                )
                                Text(
                                    "Subject: ${continueLesson.type}",
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.9f),
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = { onNavigate(Screen.LessonView(continueLesson.type, continueLesson)) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = SkyBlue),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.height(38.dp)
                                ) {
                                    Text("CONTINUE ⚡", fontSize = 12.sp, fontWeight = FontWeight.Black)
                                }
                            }
                            CircularProgressIndicator(
                                progress = { 0.85f },
                                color = Color.White,
                                trackColor = Color.White.copy(alpha = 0.25f),
                                strokeWidth = 6.dp,
                                modifier = Modifier.size(60.dp)
                            )
                        }
                    }
                }

                // Recommended / Popular scroll horizontally
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Recommended Courses",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Black,
                            color = TextLight
                        )
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val itemsList = listOf(
                            Triple("Coding Fun", "💻 code introductory syntax", Lavender),
                            Triple("Math Basics", "🧮 count & write divisions", PlayfulPrimary),
                            Triple("Science World", "🚀 rockets, trees & labs", MintGreen)
                        )
                        items(itemsList) { (title, info, color) ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.7f)),
                                shape = RoundedCornerShape(24.dp),
                                modifier = Modifier
                                    .width(180.dp)
                                    .shadow(4.dp, RoundedCornerShape(24.dp))
                                    .border(width = 1.2.dp, color = color.copy(alpha = 0.5f), shape = RoundedCornerShape(24.dp))
                                    .clickable { onNavigate(Screen.CourseDetail(title.split(" ")[0])) }
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = title,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = color,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        text = info,
                                        fontSize = 11.sp,
                                        color = TextLight
                                    )
                                    Text(
                                        "Start Now →",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = color
                                    )
                                }
                            }
                        }
                    }
                }

                // Daily Challenges Panel
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Daily Challenges",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Black,
                                color = TextLight
                            )
                        )
                        Text(
                            "Fresh Every Day! 🍭",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        challenges.forEach { ch ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                                shape = RoundedCornerShape(24.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .shadow(4.dp, RoundedCornerShape(24.dp))
                                    .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(24.dp))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = ch.topic,
                                            fontSize = 11.sp,
                                            color = CandyPink,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = ch.title,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (ch.isCompleted) Color.Gray else TextLight,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                        Text(
                                            text = "+${ch.xpReward} XP Reward",
                                            fontSize = 12.sp,
                                            color = Color(0xFFD4AF37),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    if (ch.isCompleted) {
                                        Text("✅ Done", color = MintGreen, fontWeight = FontWeight.Bold)
                                    } else {
                                        Button(
                                            onClick = { onCompleteChallenge(ch.id) },
                                            colors = ButtonDefaults.buttonColors(containerColor = SugarButtonActionColor()),
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier.height(36.dp)
                                        ) {
                                            Text("Play!", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Leaderboard Podium Preview Widget
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.75f)),
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(6.dp, RoundedCornerShape(28.dp))
                        .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(28.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "Leaderboard Preview 🏆",
                            fontWeight = FontWeight.Black,
                            color = TextLight,
                            fontSize = 16.sp
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            // Column 2
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🐼", fontSize = 28.sp)
                                Text("Aanya", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Box(
                                    modifier = Modifier
                                        .size(60.dp, 40.dp)
                                        .background(SkyBlue, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("2nd", color = Color.White, fontWeight = FontWeight.Black)
                                }
                            }
                            // Column 1
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("👧", fontSize = 36.sp)
                                Text("Priya", fontSize = 12.sp, fontWeight = FontWeight.Black)
                                Box(
                                    modifier = Modifier
                                        .size(70.dp, 60.dp)
                                        .background(CandyPink, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("1st", color = Color.White, fontWeight = FontWeight.Black)
                                }
                            }
                            // Column 3
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🐨", fontSize = 28.sp)
                                Text("Kabir", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Box(
                                    modifier = Modifier
                                        .size(60.dp, 30.dp)
                                        .background(SunshineYellow, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("3rd", color = Color.White, fontWeight = FontWeight.Black)
                                }
                            }
                        }

                        Button(
                            onClick = { onNavigate(Screen.Leaderboard) },
                            colors = ButtonDefaults.buttonColors(containerColor = Lavender),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(40.dp)
                        ) {
                            Text("View Full Rankings 👑", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun SubjectsGridScreen(
    onNavigate: (Screen) -> Unit
) {
    val subjects = listOf(
        Triple("Math", "Mathematics", "🔺 120 Lessons"),
        Triple("Science", "Science World", "🧪 95 Lessons"),
        Triple("Coding", "Coding Fun", "💻 80 Lessons"),
        Triple("English", "English Play", "⭐ 100 Lessons"),
        Triple("GK", "GK Adventures", "🌍 75 Lessons")
    )

    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.SubjectsGrid, onNavigate) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(LightCream)
                .drawBehind {
                    val width = size.width
                    val height = size.height
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFF4CC9FF).copy(alpha = 0.18f), Color.Transparent),
                            center = Offset(width * -0.2f, height * 0.2f),
                            radius = width * 1.1f
                        ),
                        center = Offset(width * -0.2f, height * 0.2f),
                        radius = width * 1.1f
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFFFF4D94).copy(alpha = 0.18f), Color.Transparent),
                            center = Offset(width * 1.1f, height * 0.8f),
                            radius = width * 1.1f
                        ),
                        center = Offset(width * 1.1f, height * 0.8f),
                        radius = width * 1.1f
                    )
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { onNavigate(Screen.HomeDashboard) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                    }
                    Text(
                        "Choose a Subject 🍭",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Black,
                            color = CandyPink
                        )
                    )
                }

                Text(
                    "Pick a course path to start earning sweet XP rewards, solving coding puzzles or testing your smarts!",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    subjects.forEach { (key, title, lessonsText) ->
                        val themeColor = when(key) {
                            "Math" -> SkyBlue
                            "Science" -> MintGreen
                            "Coding" -> Lavender
                            "English" -> SunshineYellow
                            else -> CandyPink
                        }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                            shape = RoundedCornerShape(28.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(95.dp)
                                .shadow(6.dp, RoundedCornerShape(28.dp))
                                .border(width = 1.2.dp, color = themeColor.copy(alpha = 0.7f), shape = RoundedCornerShape(28.dp))
                                .clickable { onNavigate(Screen.CourseDetail(key)) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(56.dp)
                                            .background(themeColor, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = when(key) {
                                                "Math" -> "📊"
                                                "Science" -> "🔬"
                                                "Coding" -> "⚡"
                                                "English" -> "📖"
                                                else -> "🎈"
                                            },
                                            fontSize = 28.sp
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column {
                                        Text(
                                            title,
                                            fontWeight = FontWeight.Black,
                                            color = TextLight,
                                            fontSize = 18.sp
                                        )
                                        Text(
                                            lessonsText,
                                            fontSize = 12.sp,
                                            color = Color.Gray,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Icon(
                                    Icons.Default.PlayArrow,
                                    contentDescription = "Start",
                                    tint = themeColor,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CourseDetailScreen(
    courseType: String,
    allLessons: List<LessonStatusEntity>,
    onNavigate: (Screen) -> Unit
) {
    val courseLessons = allLessons.filter { it.type == courseType }
    val completedCount = courseLessons.count { it.isCompleted }
    val totalCount = courseLessons.size.coerceAtLeast(1)
    val progressPercent = (completedCount.toFloat() / totalCount * 100).toInt()

    val subTitle = when(courseType) {
        "Math" -> "Addition, Subtraction & Mania!"
        "Science" -> "Planets, Trees & Lab Fun!"
        "Coding" -> "Loops, Logic & Variable Hunt!"
        "English" -> "Alphabets, Words & Spelling Star!"
        else -> "Balloons & Animal Runs!"
    }

    val themeColor = when(courseType) {
        "Math" -> SkyBlue
        "Science" -> MintGreen
        "Coding" -> Lavender
        "English" -> SunshineYellow
        else -> CandyPink
    }

    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.SubjectsGrid, onNavigate) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(LightCream)
                .drawBehind {
                    val width = size.width
                    val height = size.height
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(themeColor.copy(alpha = 0.20f), Color.Transparent),
                            center = Offset(width * 1.1f, height * -0.1f),
                            radius = width * 1.2f
                        ),
                        center = Offset(width * 1.1f, height * -0.1f),
                        radius = width * 1.2f
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0xFF4CC9FF).copy(alpha = 0.15f), Color.Transparent),
                            center = Offset(width * -0.1f, height * 0.9f),
                            radius = width * 1.1f
                        ),
                        center = Offset(width * -0.1f, height * 0.9f),
                        radius = width * 1.1f
                    )
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { onNavigate(Screen.SubjectsGrid) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                    }
                    Text(
                        "$courseType Basics",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black, color = themeColor)
                    )
                }

                // Banner Details
                Card(
                    colors = CardDefaults.cardColors(containerColor = themeColor),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(6.dp, RoundedCornerShape(24.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(courseType.uppercase(), color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                Text(subTitle, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                            }
                            Text(
                                when(courseType) {
                                    "Math" -> "🔺"
                                    "Science" -> "🔬"
                                    "Coding" -> "⚡"
                                    "English" -> "⭐"
                                    else -> "🌸"
                                },
                                fontSize = 48.sp
                            )
                        }

                        // Progress
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("$completedCount / $totalCount Lessons Done", color = Color.White, fontSize = 12.sp)
                                Text("$progressPercent%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                            LinearProgressIndicator(
                                progress = { completedCount.toFloat() / totalCount },
                                color = SunshineYellow,
                                trackColor = Color.White.copy(alpha = 0.3f),
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                            )
                        }
                    }
                }

                // Lessons list header
                Text(
                    text = "Weekly Schedule",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, color = TextLight)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    courseLessons.forEach { lesson ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (!lesson.isUnlocked) Color(0xFFF7F5F6).copy(alpha = 0.6f) else Color.White.copy(alpha = 0.82f)
                            ),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(if (lesson.isUnlocked) 4.dp else 1.dp, RoundedCornerShape(24.dp))
                                .border(
                                    width = 1.2.dp,
                                    color = if (lesson.isCompleted) MintGreen.copy(alpha = 0.7f) else if (lesson.isUnlocked) themeColor.copy(alpha = 0.7f) else Color.White.copy(alpha = 0.3f),
                                    shape = RoundedCornerShape(24.dp)
                                )
                                .clickable(enabled = lesson.isUnlocked) {
                                    onNavigate(Screen.LessonView(courseType, lesson))
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (lesson.isCompleted) Icons.Default.CheckCircle else if (lesson.isUnlocked) Icons.Default.PlayArrow else Icons.Default.Lock,
                                        contentDescription = "Status",
                                        tint = if (lesson.isCompleted) MintGreen else if (lesson.isUnlocked) themeColor else Color.Gray,
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column {
                                        Text(
                                            text = lesson.title,
                                            fontWeight = FontWeight.Bold,
                                            color = if (lesson.isUnlocked) TextLight else Color.Gray
                                        )
                                        Text(
                                            text = "Rewards: +${lesson.xpReward} XP • ${lesson.timeMinutes} mins",
                                            fontSize = 11.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                                if (lesson.isCompleted) {
                                    Text("🎯 ${lesson.score}/10", color = MintGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                } else if (lesson.isUnlocked) {
                                    Text("PLAY", color = themeColor, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                                } else {
                                    Text("LOCKED", color = Color.Gray, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LearningPathScreen(
    onNavigate: (Screen) -> Unit
) {
    val pathWorlds = listOf(
        "Candy Forest" to ("1. Math Basics" to true),
        "Chocolate Mountain" to ("2. Science World" to true),
        "Orange Valley" to ("3. Coding Fun" to true),
        "Lemon Kingdom" to ("4. English Play" to true),
        "Sky Castle" to ("5. GK Champion" to false),
        "Coding Planet" to ("6. Full Syntax Pro" to false),
        "Science Lab Island" to ("7. Chem & Stars" to false),
        "Math Galaxy" to ("8. Final Certificate" to false)
    )

    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.LearningPath, onNavigate) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Brush.verticalGradient(colors = listOf(LightCream, Color(0xFFE0F7FA))))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Text(
                    "Fantasy Path Journey Map 🍬",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black,
                        color = CandyPink
                    ),
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                // Render Map Journey using vertical scroll representing Duolingo / Candy Crush map!
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 30.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    pathWorlds.forEachIndexed { idx, (world, details) ->
                        val (subtitle, isUnlocked) = details
                        
                        // Alternate left, center, right to give a wavy map effect!
                        val startOffset = when(idx % 3) {
                            0 -> (-50).dp
                            1 -> 0.dp
                            else -> 50.dp
                        }

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isUnlocked) Color.White else Color(0xFFECEFF1)
                            ),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier
                                .offset(x = startOffset)
                                .width(230.dp)
                                .shadow(if (isUnlocked) 6.dp else 1.dp, RoundedCornerShape(24.dp))
                                .border(
                                    width = 3.dp,
                                    color = if (isUnlocked) PlayfulPrimary else Color.LightGray,
                                    shape = RoundedCornerShape(24.dp)
                                )
                                .clickable(enabled = isUnlocked) {
                                    // Navigate to appropriate subject course detail based on map
                                    val courseKey = when(idx) {
                                        0 -> "Math"
                                        1 -> "Science"
                                        2 -> "Coding"
                                        3 -> "English"
                                        else -> "GK"
                                    }
                                    onNavigate(Screen.CourseDetail(courseKey))
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = when(idx) {
                                        0, 5 -> "🌲"
                                        1 -> "🏔️"
                                        2, 6 -> "🍊"
                                        3 -> "🏰"
                                        4 -> "🛸"
                                        else -> "🌌"
                                    },
                                    fontSize = 42.sp
                                )
                                Text(
                                    world,
                                    fontWeight = FontWeight.Black,
                                    color = if (isUnlocked) TextLight else Color.Gray,
                                    fontSize = 16.sp
                                )
                                Text(
                                    subtitle,
                                    fontSize = 12.sp,
                                    color = if (isUnlocked) PlayfulSecondary else Color.Gray,
                                    fontWeight = FontWeight.Bold
                                )
                                
                                if (!isUnlocked) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Lock, contentDescription = "Locked", tint = Color.Gray, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("LOCKED", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                                    }
                                } else {
                                    Text("TAP TO EXPLORE 🚀", fontSize = 10.sp, color = PlayfulPrimary, fontWeight = FontWeight.Black)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// Visual helpers to give identical candy aesthetic styling
fun SugarThemeGradientStart() = CandyPink
fun SugarButtonActionColor() = SkyBlue
