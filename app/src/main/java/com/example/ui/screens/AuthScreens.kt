package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

// Reusable Background Gradient with whimsical circles or floating candy-like decor
@Composable
fun CandyBackground(content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightCream)
    ) {
        // Draw the background glow mesh balls beautifully
        Canvas(modifier = Modifier.fillMaxSize()) {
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
                    colors = listOf(Color(0xFF4CC9FF).copy(alpha = 0.20f), Color.Transparent),
                    center = Offset(width * 1.1f, height * 0.9f),
                    radius = width * 1.2f
                ),
                center = Offset(width * 1.1f, height * 0.9f),
                radius = width * 1.2f
            )

            // Yellow blur top/mid-right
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

        Box(modifier = Modifier.fillMaxSize()) {
            content()
        }
    }
}

@Composable
fun PlayfulButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = CandyPink,
    contentColor: Color = Color.White,
    icon: @Composable (() -> Unit)? = null
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = contentColor
        ),
        shape = RoundedCornerShape(24.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .shadow(
                elevation = 6.dp, 
                shape = RoundedCornerShape(24.dp), 
                ambientColor = backgroundColor, 
                spotColor = backgroundColor
            )
            .border(
                width = 3.dp,
                color = backgroundColor.copy(alpha = 0.5f),
                shape = RoundedCornerShape(24.dp)
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (icon != null) {
                icon()
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    letterSpacing = 0.5.sp
                )
            )
        }
    }
}

@Composable
fun SplashScreen(onContinue: () -> Unit) {
    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(30.dp))
            
            // Large Candy Mascot & Title Shield
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.85f)),
                shape = RoundedCornerShape(32.dp),
                modifier = Modifier
                    .size(260.dp)
                    .shadow(12.dp, RoundedCornerShape(32.dp))
                    .border(4.dp, BubblegumPink, RoundedCornerShape(32.dp))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🦖",
                        fontSize = 90.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Candy Learn",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Black,
                            color = CandyPink,
                            fontSize = 32.sp
                        )
                    )
                    Text(
                        text = "Learn • Play • Grow",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = SkyBlue
                        )
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Text(
                text = "Discover the Sweetest Way to Learn! 🍭",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextLight,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "Join over 10,000+ kids playing quizzes, coding challenges & gaining certifications under standard guides!",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            PlayfulButton(
                text = "Get Started! 🎉",
                onClick = onContinue,
                backgroundColor = CandyPink,
                modifier = Modifier.testTag("get_started_button")
            )
        }
    }
}

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit,
    onGuestClick: () -> Unit
) {
    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            
            // Cute Kingdom Illustration
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🏰", fontSize = 110.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Welcome to the Candy Kingdom!",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Black,
                        color = CandyPink,
                        textAlign = TextAlign.Center
                    )
                )
                Text(
                    text = "Unlocking knowledge one yummy treat at a time!",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
            }
            
            // Buttons list
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PlayfulButton(
                    text = "Create Account 🎈",
                    onClick = onSignUpClick,
                    backgroundColor = SkyBlue,
                    modifier = Modifier.testTag("welcome_signup_button")
                )
                
                PlayfulButton(
                    text = "Log In 🔑",
                    onClick = onLoginClick,
                    backgroundColor = CandyPink,
                    modifier = Modifier.testTag("welcome_login_button")
                )
                
                Text(
                    text = "Continue as Guest 🦖",
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = SkyBlue,
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier
                        .clickable { onGuestClick() }
                        .padding(8.dp)
                        .testTag("guest_button")
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var email by remember { mutableStateOf("priya@candylearn.com") }
    var password by remember { mutableStateOf("lollipop") }
    var rememberMe by remember { mutableStateOf(true) }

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
                    text = "Log Into Candy Learn",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = CandyPink
                    )
                )
            }

            // Central Form
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                shape = RoundedCornerShape(32.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .shadow(12.dp, RoundedCornerShape(32.dp))
                    .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(32.dp))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Enter Your Details 🍭",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = TextLight),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email Address") },
                        modifier = Modifier.fillMaxWidth().testTag("email_input"),
                        shape = RoundedCornerShape(16.dp)
                    )
                    
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Secret Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth().testTag("password_input"),
                        shape = RoundedCornerShape(16.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it })
                            Text("Remember Me", style = MaterialTheme.typography.bodySmall)
                        }
                        Text(
                            "Forgot Password?",
                            style = MaterialTheme.typography.bodySmall.copy(color = SkyBlue, fontWeight = FontWeight.Bold),
                            modifier = Modifier.clickable { /* Simulate reset */ }
                        )
                    }
                }
            }

            // Footer / Third Party
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PlayfulButton(
                    text = "Log In 🚀",
                    onClick = onLoginSuccess,
                    backgroundColor = CandyPink,
                    modifier = Modifier.testTag("submit_login_button")
                )

                Text("Or log in with", style = MaterialTheme.typography.bodySmall, color = Color.Gray)

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = onLoginSuccess,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.weight(1f).border(1.dp, Color.LightGray, RoundedCornerShape(16.dp))
                    ) {
                        Text("🌐 Google", color = Color.DarkGray, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = onLoginSuccess,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🍎 Apple", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var parentEmail by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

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
                    text = "Sign Up For Adventures",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = CandyPink
                    )
                )
            }

            // Outer Card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                shape = RoundedCornerShape(32.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .shadow(12.dp, RoundedCornerShape(32.dp))
                    .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(32.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Gamified Onboarding Progress",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, color = PlayfulSecondary)
                    )
                    LinearProgressIndicator(
                        progress = { 0.25f },
                        color = CandyPink,
                        trackColor = Color(0xFFFFEBF0),
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                    )
                    
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Your Cute Name") },
                        placeholder = { Text("Priya Sharma") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    )
                    OutlinedTextField(
                        value = age,
                        onValueChange = { age = it },
                        label = { Text("How Old Are You? (Years)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    )
                    OutlinedTextField(
                        value = parentEmail,
                        onValueChange = { parentEmail = it },
                        label = { Text("Parent's Verification Email") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Set Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    )
                }
            }

            // BTN
            Column(modifier = Modifier.fillMaxWidth()) {
                PlayfulButton(
                    text = "Continue to Goals 🎯",
                    onClick = {
                        if (name.isNotEmpty()) {
                            onSignUpSuccess()
                        } else {
                            onSignUpSuccess() // allow bypass for accessibility ease
                        }
                    },
                    backgroundColor = SkyBlue,
                    modifier = Modifier.testTag("signup_submit_button")
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun OnboardingGoalScreen(
    onGoalSelected: (String) -> Unit
) {
    val goals = listOf(
        "Math" to "🧮 Learn to count, add & play with sizes!",
        "Coding" to "💻 Code cute python variables & print candies!",
        "English" to "📚 Learn rich words, verbs & spell with stars!",
        "Science" to "🔬 Explore solar planets, rockets & green plants!",
        "GK" to "🌍 Fun facts, national values & animal runs!"
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Pick Your Learning Goal! 💡",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black,
                        color = CandyPink,
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "You can unlocked them progressively in any order!",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = { 0.5f },
                    color = CandyPink,
                    trackColor = Color(0xFFFFEBF0),
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                goals.forEach { (name, desc) ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onGoalSelected(name) }
                            .shadow(6.dp, RoundedCornerShape(24.dp))
                            .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(24.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = when(name) {
                                    "Math" -> "🔺"
                                    "Coding" -> "⚡"
                                    "English" -> "⭐"
                                    "Science" -> "🍃"
                                    else -> "🌸"
                                },
                                fontSize = 32.sp
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = TextLight)
                                )
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }

            // Small skip helper info
            Text(
                "Pick one to unlock Priya's standard path!",
                style = MaterialTheme.typography.bodySmall,
                color = Color.LightGray
            )
        }
    }
}

@Composable
fun OnboardingAvatarScreen(
    currentName: String,
    onAvatarSelected: (String) -> Unit
) {
    val avatars = listOf(
        "👧", "👦", "🦕", "🦄", "🐼", "🦊", "🦁", "🦖", 
        "🐱", "🐶", "🦉", "🐨", "🐸", "🐰", "🐯", "🐵",
        "🦸", "🥷", "🧙", "👩‍🚀"
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Choose Your Avatar! 🎭",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black,
                        color = CandyPink,
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Pick from 20 playful cute characters, $currentName!",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = { 0.75f },
                    color = CandyPink,
                    trackColor = Color(0xFFFFEBF0),
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                )
            }

            // Grid
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 16.dp)
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(avatars) { avatar ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier
                                .clickable { onAvatarSelected(avatar) }
                                .aspectRatio(1f)
                                .shadow(4.dp, RoundedCornerShape(24.dp))
                                .border(width = 1.2.dp, color = Color.White.copy(alpha = 0.6f), shape = RoundedCornerShape(24.dp))
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(avatar, fontSize = 42.sp)
                            }
                        }
                    }
                }
            }

            Text(
                "Click any avatar to select and lock it down!",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun OnboardingLevelScreen(
    onLevelSelected: (String) -> Unit
) {
    val levels = listOf(
        Triple("Beginner", "👶 Little Gumdrop", "New to this goal! Let's start with basic counts and colorful visual examples!"),
        Triple("Intermediate", "🚀 Clever Cadet", "Have some knowledge! Practice with challenges, standard quizzes and speed runs!"),
        Triple("Advanced", "👑 Galaxy King", "Pro master! Write real python code, tackle hard math and complete badges!")
    )

    CandyBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Select Your Skill Level! 📈",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black,
                        color = CandyPink,
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "We adapt your quizzes to make learning extra fun!",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = { 1.0f },
                    color = CandyPink,
                    trackColor = Color(0xFFFFEBF0),
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                levels.forEach { (key, title, info) ->
                    val borderColor = when(key) {
                        "Beginner" -> SunshineYellow
                        "Intermediate" -> SkyBlue
                        else -> CandyPink
                    }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f)),
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onLevelSelected(key) }
                            .shadow(6.dp, RoundedCornerShape(28.dp))
                            .border(width = 1.5.dp, color = borderColor.copy(alpha = 0.7f), shape = RoundedCornerShape(28.dp))
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TextLight
                                )
                            )
                            Text(
                                text = info,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }

            Text(
                "You can change this anytime from your settings gear! ⚙️",
                style = MaterialTheme.typography.bodySmall,
                color = Color.LightGray
            )
        }
    }
}
