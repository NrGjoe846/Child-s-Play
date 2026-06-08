package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonStatusEntity
import com.example.ui.theme.*

// Simple Question Data Model
data class QuizQuestion(
    val id: Int,
    val text: String,
    val choices: List<String>,
    val correctIdx: Int,
    val hint: String
)

@Composable
fun LessonScreen(
    courseType: String,
    lesson: LessonStatusEntity,
    onBack: () -> Unit,
    onStartQuiz: () -> Unit
) {
    val themeColor = when(courseType) {
        "Math" -> SkyBlue
        "Science" -> MintGreen
        "Coding" -> Lavender
        "English" -> SunshineYellow
        else -> CandyPink
    }

    val explanation = when(courseType) {
        "Math" -> "Adding numbers is like putting candy boxes together! 📦 If you have 3 pink gumdrops in one hand, and 2 blue gumdrops in the other, counting them all together gives you 5 delicious gumdrops! Subtraction is simply eating some of them! 🦖"
        "Science" -> "Our solar system has 8 planets! 🪐 Mercury is closest, and Jupiter is the absolute biggest! Planets rotate around our glittering sun. All green plants use solar light with photosynthesis to grow big and tall! 🍃"
        "Coding" -> "Variables are like magical candy jars! 🍯 You can put a sticker label on the outside (e.g. 'candies_count') and specify how many sweets are inside (e.g. 5). In Python, you write: labels = 5, print(labels)!"
        "English" -> "Verbs are active doing words! 🏃 When Priya runs, cooks, or eats sweets, these active actions represent Verbs! Words like 'eats', 'drinks', 'smiles' represent verbs. Let's practice finding letters!"
        else -> "Fun GK contains general wonders! 🌍 Explore capital cities connected by balloon flights, animal speed secrets, and global maps. Let's learn to name symbols!"
    }

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = CandyPink)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = themeColor)
                )
            }

            // Body content
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 12.dp)
                    .shadow(4.dp, RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = when(courseType) {
                            "Math" -> "🍕"
                            "Science" -> "🪐"
                            "Coding" -> "💻"
                            "English" -> "⭐"
                            else -> "🐱"
                        },
                        fontSize = 72.sp
                    )

                    Text(
                        text = "Interactive Lesson!",
                        fontWeight = FontWeight.Black,
                        color = themeColor,
                        fontSize = 20.sp
                    )

                    Text(
                        text = explanation,
                        textAlign = TextAlign.Center,
                        lineHeight = 24.sp,
                        color = TextLight,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9FB)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🔊 Narrator:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = themeColor)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Hey little learner! Tap to play audio reading of this lesson!",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }

            // CTAs
            Column(modifier = Modifier.fillMaxWidth()) {
                PlayfulButton(
                    text = "Unlock Practice Quiz! 🎯",
                    onClick = onStartQuiz,
                    backgroundColor = themeColor,
                    modifier = Modifier.testTag("start_quiz_button")
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun QuizScreen(
    courseType: String,
    lesson: LessonStatusEntity,
    onBack: () -> Unit,
    onQuizCompleted: (score: Int) -> Unit
) {
    // Exact mathematical questions matching design image!
    // Question 1 for Math on image is 25 + 17 results in 42! Let's verify: Yes! 25+17=42! Options A: 42, B: 32, C: 52, D: 22. Correct: 0.
    val mathQuestions = listOf(
        QuizQuestion(1, "What is the result of 25 + 17?", listOf("A  42", "B  32", "C  52", "D  22"), 0, "Try rounding: 25+10 is 35, then add 7!"),
        QuizQuestion(2, "Priya has 15 gumdrops and shares 5 with Candy. How many are left?", listOf("A  8", "B  10", "C  12", "D  5"), 1, "Simply take away: subtract 5 from 15!"),
        QuizQuestion(3, "Identify the shape that has exactly 3 sides:", listOf("A  Square", "B  Circle", "C  Triangle", "D  Rectangle"), 2, "Tri means three!"),
        QuizQuestion(4, "Count the dots on 2 standard dice rolling double 5s:", listOf("A  10", "B  12", "C  8", "D  15"), 0, "Double is multiplication or adding twice!"),
        QuizQuestion(5, "What is half of 20 candies?", listOf("A  5", "B  8", "C  10", "D  15"), 2, "Sharing 20 candies evenly into 2 jars!")
    )

    val codingQuestions = listOf(
        QuizQuestion(1, "Which keyword in Python prints text onto the display?", listOf("A  show", "B  print", "C  display", "D  shout"), 1, "It is lowercase 'print' with parentheses!"),
        QuizQuestion(2, "What will be stored inside inside variable 'candy = 5 * 2'?", listOf("A  5", "B  2", "C  10", "D  15"), 2, "Just multiply five times two!"),
        QuizQuestion(3, "Which symbol is used in programming for assigning secrets?", listOf("A  +", "B  -", "C  =", "D  *"), 2, "The builder equal sign assigns fields!"),
        QuizQuestion(4, "To loop code 5 times in Python, which function do we use?", listOf("A  loop()", "B  range(5)", "C  repeat()", "D  times(5)"), 1, "We pair range(5) with our 'for' loops!"),
        QuizQuestion(5, "Is 'Python' a compiled language or a sweet snake mascot?", listOf("A  Masot Only", "B  Compiled only", "C  A popular programming language", "D  A web browser"), 2, "Python teaches kids real commands!")
    )

    val defaultQuestions = listOf(
        QuizQuestion(1, "Which planet in our solar system is closest to the hot Sun?", listOf("A  Earth", "B  Mars", "C  Mercury", "D  Venus"), 2, "It starts indeed with 'Mer'!"),
        QuizQuestion(2, "How many planets rotate around the Sun currently?", listOf("A  7", "B  8", "C  9", "D  10"), 1, "Pluto is called a dwarf planet now, making it 8!"),
        QuizQuestion(3, "Choose the ACTION Verb: 'Priya runs to class.'", listOf("A  Priya", "B  runs", "C  class", "D  to"), 1, "Find the active doing motion!"),
        QuizQuestion(4, "What is the plural form of standard word 'child'?", listOf("A  children", "B  childs", "C  childrens", "D  childies"), 0, "It shifts vocabulary: children!"),
        QuizQuestion(5, "Which animal is universally called the King of the Jungle?", listOf("A  Elephant", "B  Lion", "C  Tiger", "D  Giraffe"), 1, "The wild cat with a golden mane!")
    )

    val questions = when(courseType) {
        "Math" -> mathQuestions
        "Coding" -> codingQuestions
        else -> defaultQuestions
    }

    var currentQIndex by remember { mutableStateOf(0) }
    var selectedChoice by remember { mutableStateOf<Int?>(null) }
    var runningScore by remember { mutableStateOf(0) }
    var showHintDialog by remember { mutableStateOf(false) }

    val currentQ = questions[currentQIndex]
    val isAnswered = selectedChoice != null

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header with Progress Bar indicator
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Exit", tint = CandyPink)
                    }
                    Text(
                        text = "Quiz Time! 🍭",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = TextLight)
                    )
                    Text(
                        text = "${currentQIndex + 1}/${questions.size}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                }

                // Progress Bar
                val fraction = (currentQIndex + 1).toFloat() / questions.size
                LinearProgressIndicator(
                    progress = { fraction },
                    color = CandyPink,
                    trackColor = Color(0xFFFFECEF),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
            }

            // Question Card layout matching Mock Image!
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 12.dp)
                    .shadow(6.dp, RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Question ${currentQIndex + 1}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = SkyBlue)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { showHintDialog = true }
                        ) {
                            Icon(Icons.Default.Info, contentDescription = "Hint", tint = SunshineYellow, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("HINT", style = MaterialTheme.typography.bodySmall.copy(color = SunshineYellow, fontWeight = FontWeight.Black))
                        }
                    }

                    // Question text shield
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(CandyPink)
                            .padding(20.dp)
                    ) {
                        Text(
                            text = currentQ.text,
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Answer Choices list
                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        currentQ.choices.forEachIndexed { idx, choice ->
                            val isThisSelected = selectedChoice == idx
                            val borderThemeColor = if (isThisSelected) SkyBlue else Color(0xFFECEFF1)
                            val bgThemeColor = if (isThisSelected) Color(0xFFE1F5FE) else Color.White

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(bgThemeColor)
                                    .border(2.dp, borderThemeColor, RoundedCornerShape(16.dp))
                                    .clickable { selectedChoice = idx }
                                    .padding(vertical = 14.dp, horizontal = 16.dp)
                                    .testTag("quiz_choice_$idx"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = choice,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isThisSelected) SkyBlue else TextLight
                                )
                                if (isThisSelected) {
                                    Text("✔", color = SkyBlue, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            // Hint Dialog Popup
            if (showHintDialog) {
                AlertDialog(
                    onDismissRequest = { showHintDialog = false },
                    title = { Text("🦖 Candy's Hint Guide!") },
                    text = { Text(currentQ.hint) },
                    confirmButton = {
                        TextButton(onClick = { showHintDialog = false }) {
                            Text("Got it! 🍬", fontWeight = FontWeight.Bold, color = CandyPink)
                        }
                    }
                )
            }

            // CTAs
            Column(modifier = Modifier.fillMaxWidth()) {
                PlayfulButton(
                    text = "Submit Answer 🚀",
                    onClick = {
                        if (isAnswered) {
                            if (selectedChoice == currentQ.correctIdx) {
                                runningScore += 1
                            }
                            // Move to next or trigger completion
                            if (currentQIndex + 1 < questions.size) {
                                currentQIndex += 1
                                selectedChoice = null
                            } else {
                                onQuizCompleted(runningScore)
                            }
                        }
                    },
                    backgroundColor = if (isAnswered) CandyPink else Color.LightGray,
                    modifier = Modifier.testTag("submit_answer_button")
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun QuizResultScreen(
    courseType: String,
    score: Int,
    maxQuestions: Int,
    xpEarned: Int,
    coinsEarned: Int,
    onContinue: () -> Unit,
    onRetry: () -> Unit
) {
    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Trophy celebration visuals
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🏆", fontSize = 110.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Great Job! 🎉",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        color = CandyPink,
                        fontWeight = FontWeight.Black
                    )
                )
                Text(
                    text = "You completed the $courseType quiz!",
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray)
                )
            }

            // Score details
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .shadow(6.dp, RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        "Scoreboard Analytics",
                        fontWeight = FontWeight.Bold,
                        color = TextLight,
                        fontSize = 11.sp
                    )

                    Text(
                        text = "$score / $maxQuestions",
                        fontWeight = FontWeight.ExtraBold,
                        color = SkyBlue,
                        fontSize = 54.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Accuracy", fontSize = 12.sp, color = Color.Gray)
                            Text("${(score * 100 / maxQuestions)}%", fontWeight = FontWeight.Bold, color = TextLight, fontSize = 20.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("XP Earned", fontSize = 12.sp, color = Color.Gray)
                            Text("+$xpEarned XP", fontWeight = FontWeight.Bold, color = CandyPink, fontSize = 20.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Coins", fontSize = 12.sp, color = Color.Gray)
                            Text("+$coinsEarned 🪙", fontWeight = FontWeight.Bold, color = SunshineYellow, fontSize = 20.sp)
                        }
                    }
                }
            }

            // Dialog actions
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PlayfulButton(
                    text = "Continue to Dashboard 🚀",
                    onClick = onContinue,
                    backgroundColor = SkyBlue,
                    modifier = Modifier.testTag("result_continue_button")
                )

                Button(
                    onClick = onRetry,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .border(1.5.dp, CandyPink, RoundedCornerShape(20.dp))
                ) {
                    Text("Retry Quiz 🔄", color = CandyPink, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}
