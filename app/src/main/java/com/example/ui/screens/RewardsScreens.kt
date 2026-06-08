package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun RewardsCenterScreen(
    userProgress: com.example.data.UserProgressEntity,
    onBack: () -> Unit
) {
    val badges = listOf(
        Triple("First Steps", "👦 Complete 1st lesson", true),
        Triple("Quiz Master", "🏆 Score 100% in any quiz", true),
        Triple("Coding Hero", "💻 Complete a variable python task", true),
        Triple("Streak King", "🔥 Active for 7 consecutive days", true),
        Triple("Fast Learner", "🚀 Answer within time limit", false),
        Triple("Galaxy Explorer", "🌌 Unlock Lemon Kingdom", false)
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                }
                Text(
                    "Rewards Center 🎒",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black, color = CandyPink)
                )
            }

            // Wallet details
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(3.dp, RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Total Balances", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("⭐ XP", fontSize = 12.sp, color = Color.Gray)
                            Text("${userProgress.xp}", fontWeight = FontWeight.Black, color = CandyPink, fontSize = 24.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🪙 Coins", fontSize = 12.sp, color = Color.Gray)
                            Text("${userProgress.coins}", fontWeight = FontWeight.Black, color = Color(0xFFD4AF37), fontSize = 24.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("💎 Gems", fontSize = 12.sp, color = Color.Gray)
                            Text("${userProgress.gems}", fontWeight = FontWeight.Black, color = SkyBlue, fontSize = 24.sp)
                        }
                    }
                }
            }

            Text(
                "Achievement Badges",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, color = TextLight),
                modifier = Modifier.padding(top = 8.dp)
            )

            // Badges Grid simulation in list
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                badges.forEach { (title, desc, isEarned) ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isEarned) Color.White else Color(0x7FFFFFFF)
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.5.dp,
                                color = if (isEarned) MintGreen else Color.LightGray,
                                shape = RoundedCornerShape(20.dp)
                            )
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = when(title) {
                                        "First Steps" -> "🏅"
                                        "Quiz Master" -> "👑"
                                        "Coding Hero" -> "📱"
                                        "Streak King" -> "🔥"
                                        "Fast Learner" -> "⚡"
                                        else -> "🌌"
                                    },
                                    fontSize = 36.sp
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text(
                                        title,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isEarned) TextLight else Color.Gray
                                    )
                                    Text(desc, fontSize = 11.sp, color = Color.Gray)
                                }
                            }
                            if (isEarned) {
                                Icon(Icons.Default.CheckCircle, "Unlocked", tint = MintGreen)
                            } else {
                                Text("LOCKED", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DailyStreakScreen(
    userProgress: com.example.data.UserProgressEntity,
    onBack: () -> Unit
) {
    val weekDays = listOf(
        "Mon" to true,
        "Tue" to true,
        "Wed" to true,
        "Thu" to true,
        "Fri" to true,
        "Sat" to true,
        "Sun" to false
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                }
                Text(
                    "Daily Streak 📅",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = CandyPink)
                )
            }

            // Streak Fire Block
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("🔥", fontSize = 110.sp)
                Text(
                    text = "${userProgress.streak} Days Streak!",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Black,
                        color = CandyOrange,
                        fontSize = 36.sp
                    )
                )
                Text(
                    "You're doing fantastic! Keep learning daily to unlock reward chests! 🦖",
                    style = MaterialTheme.typography.bodySmall.copy(color = Color.Gray),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }

            // Weekly Check list
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .shadow(4.dp, RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("This Week's Record", fontWeight = FontWeight.Bold, color = TextLight, fontSize = 14.sp)
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        weekDays.forEach { (day, active) ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(day, fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(if (active) CandyOrange else Color(0xFFECEFF1), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        if (active) "🔥" else "💀",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Reward chest
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDF9)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, SunshineYellow, RoundedCornerShape(20.dp))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Weekly Mystery Chest 🎁", fontWeight = FontWeight.Bold, color = TextLight, fontSize = 14.sp)
                        Text("Streak 7 days to unlock free gems", fontSize = 11.sp, color = Color.Gray)
                    }
                    Button(
                        onClick = { /* Claim simulated */ },
                        colors = ButtonDefaults.buttonColors(containerColor = SunshineYellow),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text("CLAIM!", color = TextLight, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun LeaderboardScreen(
    userProgress: com.example.data.UserProgressEntity,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    onBack: () -> Unit
) {
    val friendsList = listOf(
        Triple("Aanya Sharma", "👧 2,450 XP", "Rank 1"),
        Triple("Priya Sharma", "👧 ${userProgress.xp} XP", "Rank 2 (You)"),
        Triple("Kabir Mehta", "🐨 1,200 XP", "Rank 3"),
        Triple("Aarav Roy", "🦖 950 XP", "Rank 4"),
        Triple("Diya Gupta", "🦄 810 XP", "Rank 5")
    )

    val globalList = listOf(
        Triple("Rohan Kapoor", "👨‍🚀 6,100 XP", "Rank 1"),
        Triple("Siddharth S", "🦁 4,950 XP", "Rank 2"),
        Triple("Ananya Reddy", "🦄 4,320 XP", "Rank 3"),
        Triple("Priya Sharma", "👧 ${userProgress.xp} XP", "Rank 48 (You)")
    )

    val activeList = if (selectedTab == "Friends") friendsList else globalList

    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.Leaderboard, { /* already on trace */ }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(LightCream)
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
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                    }
                    Text(
                        "Leaderboard Highlights 👑",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Black,
                            color = CandyPink
                        )
                    )
                }

                // Tabs selection row as described: Friends, School, Global
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    listOf("Friends", "Global").forEach { tab ->
                        val isSel = tab == selectedTab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSel) CandyPink else Color.Transparent)
                                .clickable { onTabSelected(tab) }
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tab,
                                color = if (isSel) Color.White else Color.Gray,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                // Inner scroll list
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(activeList) { (name, score, rank) ->
                        val isSelf = name.contains("Priya")
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelf) Color(0xFFFFEBEE) else Color.White
                            ),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(2.dp, RoundedCornerShape(20.dp))
                                .border(
                                    width = 1.5.dp,
                                    color = if (isSelf) CandyPink else Color(0x1F2DD4BF),
                                    shape = RoundedCornerShape(20.dp)
                                )
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(42.dp)
                                            .background(
                                                if (rank.contains("Rank 1")) SunshineYellow 
                                                else if (rank.contains("Rank 2")) SkyBlue 
                                                else Color.LightGray, 
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = if (rank.contains("Rank 1")) "🥇" 
                                                   else if (rank.contains("Rank 2")) "🥈" 
                                                   else if (rank.contains("Rank 3")) "🥉" 
                                                   else "⭐",
                                            fontSize = 18.sp
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column {
                                        Text(
                                            name,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = TextLight
                                        )
                                        Text(score, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                                        Text(rank, fontSize = 11.sp, color = Color.Gray)
                                    }
                                }
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Active",
                                    tint = if (isSelf) CandyPink else Color.LightGray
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
fun ProfileScreen(
    userProgress: com.example.data.UserProgressEntity,
    onNavigate: (Screen) -> Unit,
    onReset: () -> Unit
) {
    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.Profile, onNavigate) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(LightCream)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header settings gear
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    IconButton(onClick = { onNavigate(Screen.Settings) }) {
                        Text("⚙️", fontSize = 28.sp)
                    }
                }

                // Avatar Title
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .background(Color.White, CircleShape)
                        .border(3.dp, CandyPink, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(userProgress.avatar, fontSize = 64.sp)
                }

                Text(
                    userProgress.name,
                    fontWeight = FontWeight.Black,
                    fontSize = 26.sp,
                    color = TextLight
                )
                Text(
                    "Primary Goal: ${userProgress.goal} • Level ${userProgress.level}",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Stats Dashboard Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    listOf(
                        "12" to "Courses Done",
                        "55" to "Quizzes Solved",
                        "8" to "Badges Won"
                    ).forEach { (valStr, lbl) ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .shadow(2.dp, RoundedCornerShape(16.dp))
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(valStr, fontWeight = FontWeight.Black, fontSize = 22.sp, color = SkyBlue)
                                Text(lbl, fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Menu items list
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, RoundedCornerShape(24.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ProfileMenuItem("My Certificates 🎓", "View and download completed achievements") { onNavigate(Screen.Certificates) }
                        ProfileMenuItem("Daily Challenge Logs 📅", "Historical records of challenges") { onNavigate(Screen.DailyStreak) }
                        ProfileMenuItem("AI Helper Mascot 🦖", "Have educational questions with Candy") { onNavigate(Screen.AITutor) }
                        ProfileMenuItem("Go Premium Plans 💎", "Unlock total courses and remove ads") { onNavigate(Screen.PremiumSubscription) }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Reset data helper
                Button(
                    onClick = onReset,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .border(1.5.dp, Color.Red, RoundedCornerShape(16.dp))
                ) {
                    Text("Decline/Reset My Learning Progress 🔄", color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun ProfileMenuItem(
    title: String,
    desc: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(title, fontWeight = FontWeight.Bold, color = TextLight, fontSize = 15.sp)
            Text(desc, fontSize = 11.sp, color = Color.Gray)
        }
        Text("→", color = CandyPink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun CertificatesScreen(
    userProgress: com.example.data.UserProgressEntity,
    onBack: () -> Unit
) {
    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                }
                Text(
                    "My Credentials 🎓",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = CandyPink)
                )
            }

            // Beautiful Certificate Card graphic!
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.72f)
                    .shadow(12.dp, RoundedCornerShape(28.dp))
                    .border(4.dp, SunshineYellow, RoundedCornerShape(28.dp))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .background(Color(0xFFFFFDF9)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("🍭 CANDY LEARN ACADEMY 🍭", fontWeight = FontWeight.Black, fontSize = 12.sp, color = CandyPink)
                    
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("CERTIFICATE OF MATCHING EXCELLENCE", fontWeight = FontWeight.Black, fontSize = 11.sp, color = Color.Gray)
                        Text("This sweet token of honor is given to:", fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
                    }

                    Text(
                        userProgress.name,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 28.sp,
                        color = TextLight,
                        textAlign = TextAlign.Center
                    )

                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("For completing the introductory gamified curriculum in:", fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
                        Text(
                            "${userProgress.goal} Basics",
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp,
                            color = SkyBlue,
                            textAlign = TextAlign.Center
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🦖 Candy Mascot", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Text("Chancellor", fontSize = 9.sp, color = Color.Gray)
                        }
                        // Verification QR graphic code!
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.Black),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.size(56.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("QR", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black)
                            }
                        }
                    }
                }
            }

            // CTAs
            Column(modifier = Modifier.fillMaxWidth()) {
                PlayfulButton(
                    text = "Download Certificate PDF 💾",
                    onClick = { /* Simulate download popup */ },
                    backgroundColor = SkyBlue
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}
