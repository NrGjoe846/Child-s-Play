package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun CodingModuleScreen(
    viewModel: CandyLearnViewModel,
    onBack: () -> Unit
) {
    val languages = listOf("Python", "JavaScript", "Java", "C++")
    var selectedLang by viewModel.selectedLanguage
    var codeText by viewModel.userCode
    val output by viewModel.codeOutput
    val aiHint by viewModel.aiHintText
    val isCompiling by viewModel.isCompilingCode

    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.CodingModule, { viewModel.navigateTo(it) }) }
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
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                        }
                        Text(
                            "Coding Laboratory ⚙️",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = CandyPink)
                        )
                    }
                    IconButton(onClick = { viewModel.navigateTo(Screen.AITutor) }) {
                        Text("🦖 Ask AI", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = SkyBlue)
                    }
                }

                // Language selection bar row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    languages.forEach { lang ->
                        val isSelected = lang == selectedLang
                        Box(
                            modifier = Modifier
                                .weight(1.5f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSelected) SkyBlue else Color.White)
                                .clickable { selectedLang = lang }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                lang,
                                color = if (isSelected) Color.White else Color.Gray,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                // Problem Statement block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().shadow(1.dp, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("⚡ Challenge Objective:", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = SkyBlue)
                        Text(
                            "Multiply standard package sizes (candies=5) by boxes (boxes=10). Print the result using standard function formatting!",
                            fontSize = 11.sp, color = Color.Gray
                        )
                    }
                }

                // Monaco style pseudo text editor field
                OutlinedTextField(
                    value = codeText,
                    onValueChange = { codeText = it },
                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 14.sp
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1.8f)
                        .testTag("code_editor_input"),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF1E1E1E),
                        unfocusedContainerColor = Color(0xFF1E1E1E),
                        focusedTextColor = Color(0xFFD4D4D4),
                        unfocusedTextColor = Color(0xFFD4D4D4),
                        focusedBorderColor = SkyBlue
                    )
                )

                // Run/AI Hint Row buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { viewModel.getAICodeHint() },
                        colors = ButtonDefaults.buttonColors(containerColor = Lavender),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Text("💡 Ask Mascot", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }

                    Button(
                        onClick = { viewModel.runUserCode() },
                        colors = ButtonDefaults.buttonColors(containerColor = SkyBlue),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Text(if (isCompiling) "Compiling..." else "Run Code ▶", fontWeight = FontWeight.Black, fontSize = 13.sp)
                    }
                }

                // Terminal outputs console
                if (output.isNotEmpty()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().height(90.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp).verticalScroll(rememberScrollState())) {
                            Text("CONSOLE OUTPUT:", color = MintGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(output, color = Color.White, fontSize = 12.sp, fontFamily = FontFamily.Monospace)
                        }
                    }
                }

                // Mascot AI Hints panel view
                if (aiHint.isNotEmpty()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F5)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth().border(1.5.dp, CandyPink, RoundedCornerShape(16.dp))
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("🦖", fontSize = 32.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(aiHint, fontSize = 11.sp, color = TextLight, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AITutorScreen(
    viewModel: CandyLearnViewModel,
    onBack: () -> Unit
) {
    val chatHistory by viewModel.chatMessages
    var inputQuery by remember { mutableStateOf("") }
    val isChatLoading by viewModel.isChatLoading

    Scaffold(
        bottomBar = { CandyBottomNavigation(Screen.AITutor, { viewModel.navigateTo(it) }) }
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
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header mascot avatar row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                "Mascot Tutor: Candy 🦖",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = CandyPink)
                            )
                            Text("Powered by Server-Side Gemini API Engine", fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Chat scrolls history
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(vertical = 12.dp)
                ) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        reverseLayout = false
                    ) {
                        items(chatHistory) { (msg, isMe) ->
                            val bgThemeColor = if (isMe) SkyBlue else Color.White
                            val alignPos = if (isMe) Alignment.CenterEnd else Alignment.CenterStart
                            val textThemeColor = if (isMe) Color.White else TextLight
                            val bColor = if (isMe) SkyBlue else Color(0xFFECEFF1)

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                contentAlignment = alignPos
                            ) {
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                                ) {
                                    if (!isMe) {
                                        Text("🦖", fontSize = 24.sp, modifier = Modifier.padding(end = 4.dp))
                                    }
                                    Card(
                                        colors = CardDefaults.cardColors(containerColor = bgThemeColor),
                                        shape = RoundedCornerShape(
                                            topStart = 16.dp,
                                            topEnd = 16.dp,
                                            bottomStart = if (isMe) 16.dp else 4.dp,
                                            bottomEnd = if (isMe) 4.dp else 16.dp
                                        ),
                                        modifier = Modifier
                                            .widthIn(max = 240.dp)
                                            .border(
                                                width = 1.5.dp,
                                                color = bColor,
                                                shape = RoundedCornerShape(
                                                    topStart = 16.dp, topEnd = 16.dp,
                                                    bottomStart = if (isMe) 16.dp else 4.dp,
                                                    bottomEnd = if (isMe) 4.dp else 16.dp
                                                )
                                            )
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                msg,
                                                color = textThemeColor,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        
                        if (isChatLoading) {
                            item {
                                Row(modifier = Modifier.padding(start = 28.dp), verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(
                                        color = CandyPink,
                                        strokeWidth = 3.dp,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Candy is thinking... 🦖🍬", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                // Chat Input Query Field
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = inputQuery,
                        onValueChange = { inputQuery = it },
                        placeholder = { Text("Ask Candy standard maths, loop codes or planet variables!") },
                        maxLines = 1,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chat_input_text"),
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = CandyPink
                        ),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = {
                            if (inputQuery.isNotEmpty()) {
                                viewModel.sendChatMessage(inputQuery)
                                inputQuery = ""
                            }
                        })
                    )
                    IconButton(
                        onClick = {
                            if (inputQuery.isNotEmpty()) {
                                viewModel.sendChatMessage(inputQuery)
                                inputQuery = ""
                            }
                        },
                        modifier = Modifier
                            .background(CandyPink, CircleShape)
                            .size(48.dp)
                    ) {
                        Icon(Icons.Default.Send, contentDescription = "Send", tint = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun ParentDashboardScreen(
    onBack: () -> Unit
) {
    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                }
                Text(
                    "Parent Analytics 📊",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black, color = CandyPink)
                )
            }

            Text(
                "Monitor Priya's developmental strengths, weakness metrics and active speed ranges securely with cloud intelligence.",
                fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(horizontal = 8.dp)
            )

            // Weekly active analytics metrics card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth().shadow(3.dp, RoundedCornerShape(24.dp))
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Priya's Practice Time (Mins/Day)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    
                    // Simple responsive Bar Charts drawn using Compose Rectangles! Incredibly professional & visual.
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        listOf(
                            Triple("Mon", 45, SkyBlue),
                            Triple("Tue", 65, CandyPink),
                            Triple("Wed", 30, Lavender),
                            Triple("Thu", 50, MintGreen),
                            Triple("Fri", 120, SunshineYellow),
                            Triple("Sat", 85, CandyOrange)
                        ).forEach { (day, mins, col) ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp, (mins).dp)
                                        .background(col, RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(day, fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Strengths and weaknesses metrics
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth().shadow(3.dp, RoundedCornerShape(24.dp))
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Subject Mastery Rates", fontWeight = FontWeight.Bold, fontSize = 14.sp)

                    listOf(
                        Triple("Mathematics (Addition)", "92% Superb Accuracy", MintGreen),
                        Triple("Coding Python Logic", "80% Intermediate", SkyBlue),
                        Triple("English Grammar Focus", "60% Needs Practice", CandyPink)
                    ).forEach { (subject, score, col) ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(subject, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextLight)
                                Text(score, fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                            }
                            LinearProgressIndicator(
                                progress = {
                                    if (subject.contains("Math")) 0.92f else if (subject.contains("Coding")) 0.8f else 0.6f
                                },
                                color = col,
                                trackColor = Color(0xFFECEFF1),
                                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TeacherDashboardScreen(
    onBack: () -> Unit
) {
    val students = listOf(
        Triple("Priya Sharma", "Level 5 • 8/10 Quiz Score", MintGreen),
        Triple("Aarav Roy", "Level 4 • 6/10 Quiz Score", SkyBlue),
        Triple("Kabir Mehta", "Level 5 • Completed 12 Lessons", Lavender),
        Triple("Diya Gupta", "Level 3 • Streak 3 Days", CandyPink)
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                }
                Text(
                    "Teacher Portal 👩‍🏫",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black, color = CandyPink)
                )
            }

            Text(
                "Monitor standard student lists, manage homework rosters and verify quiz milestones in real time.",
                fontSize = 11.sp, color = Color.Gray
            )

            // Students list
            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(students) { (name, progress, col) ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(20.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(10.dp).background(col, CircleShape))
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(name, fontWeight = FontWeight.Bold, color = TextLight, fontSize = 15.sp)
                                    Text(progress, fontSize = 11.sp, color = Color.Gray)
                                }
                            }
                            Text("DETAILS →", fontSize = 10.sp, color = col, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PremiumSubscriptionScreen(
    viewModel: CandyLearnViewModel,
    onBack: () -> Unit
) {
    val hasPremium by viewModel.userProgress.collectAsState()

    val options = listOf(
        Triple("Monthly Plan", "₹199 / Month", "Perfect to try quizzes"),
        Triple("Quarterly Spark", "₹499 / 3 Months", "Most popular choice!"),
        Triple("Annual Stars", "₹1,499 / Year", "Best value saving 50%")
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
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
                    "Unlocking Premium 💎",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = CandyPink)
                )
            }

            Text("👑", fontSize = 72.sp)

            Text(
                "Go Premium Explorer!",
                fontWeight = FontWeight.Black,
                color = CandyPink,
                fontSize = 24.sp
            )

            // Benefits list
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    "✔ Unlimited Playful Lessons",
                    "✔ Unlimited Direct Server-Side AI Tutor",
                    "✔ Download Course Certificates PDF",
                    "✔ 100% Ad-Free Gaming Interface",
                    "✔ Exclusive Galaxy World Maps unlocked!"
                ).forEach { b ->
                    Text(b, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextLight)
                }
            }

            // Options cards
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                options.forEach { (title, cost, info) ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, SkyBlue, RoundedCornerShape(20.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(title, fontWeight = FontWeight.Bold, color = TextLight)
                                Text(info, fontSize = 11.sp, color = Color.Gray)
                            }
                            Text(cost, fontWeight = FontWeight.Black, color = SkyBlue, fontSize = 16.sp)
                        }
                    }
                }
            }

            // Upgrade Button
            PlayfulButton(
                text = if (hasPremium.isPremium) "ACTIVE: DEMOTE PREMIUM ❌" else "Upgrade Now! 🚀",
                onClick = { viewModel.toggleSubscriptionStatus() },
                backgroundColor = CandyPink
            )

            Text(
                "Cancel status anytime in account setting details securely.",
                fontSize = 10.sp, color = Color.Gray
            )
        }
    }
}

@Composable
fun SettingsScreen(
    viewModel: CandyLearnViewModel,
    onBack: () -> Unit
) {
    var notifPref by remember { mutableStateOf(true) }
    var languagePref by remember { mutableStateOf("English") }

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                    }
                    Text(
                        "Settings ⚙️",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = CandyPink)
                    )
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth().shadow(3.dp, RoundedCornerShape(24.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text("App Preferences", fontWeight = FontWeight.Bold, color = TextLight, fontSize = 15.sp)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Daily Challenge Alerts", fontSize = 13.sp)
                            Switch(checked = notifPref, onCheckedChange = { notifPref = it }, colors = SwitchDefaults.colors(checkedThumbColor = CandyPink))
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Language Instruction", fontSize = 13.sp)
                            Text(languagePref, color = SkyBlue, fontWeight = FontWeight.Bold, modifier = Modifier.clickable {
                                languagePref = if (languagePref == "English") "Hindi" else "English"
                            })
                        }
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth().shadow(3.dp, RoundedCornerShape(24.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Portal Interfaces", fontWeight = FontWeight.Bold, color = TextLight, fontSize = 15.sp)
                        Text("Parent Settings Dashboard 👨‍👩‍👧", color = SkyBlue, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { viewModel.navigateTo(Screen.ParentDashboard) })
                        Text("Teacher School Dashboard 🏫", color = Lavender, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { viewModel.navigateTo(Screen.TeacherDashboard) })
                    }
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                PlayfulButton(text = "Save Settings ✅", onClick = onBack, backgroundColor = SkyBlue)
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun NotificationsScreen(
    onBack: () -> Unit
) {
    val alerts = listOf(
        Triple("Daily Challenge Alert 🍭", "Solve today's math variables!", "1 min ago"),
        Triple("New Quiz Released! 🚀", "Unlock Python magical functions in coding panel", "2 hrs ago"),
        Triple("Streak Streak Warning! 🔥", "Maintain 7 days count, don't miss!", "Yesterday")
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                }
                Text(
                    "Announcements 🔔",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black, color = CandyPink)
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(alerts) { (title, desc, duration) ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(20.dp))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(title, fontWeight = FontWeight.ExtraBold, color = TextLight, fontSize = 14.sp)
                                Text(duration, fontSize = 10.sp, color = Color.Gray)
                            }
                            Text(desc, fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}
