package com.example.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.ui.theme.BackgroundLight

@Composable
fun MainDisplayHost(viewModel: CandyLearnViewModel) {
    val activeScreen by viewModel.currentScreen
    val userProgress by viewModel.userProgress.collectAsState()
    val lessons by viewModel.lessons.collectAsState()
    val challenges by viewModel.challenges.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundLight
    ) {
        Crossfade(targetState = activeScreen, label = "ScreenTransition") { screen ->
            when (screen) {
                is Screen.Splash -> {
                    SplashScreen(
                        onContinue = { viewModel.navigateTo(Screen.Welcome) }
                    )
                }
                is Screen.Welcome -> {
                    WelcomeScreen(
                        onLoginClick = { viewModel.navigateTo(Screen.Login) },
                        onSignUpClick = { viewModel.navigateTo(Screen.SignUp) },
                        onGuestClick = { viewModel.navigateTo(Screen.HomeDashboard) }
                    )
                }
                is Screen.Login -> {
                    LoginScreen(
                        onLoginSuccess = { viewModel.navigateTo(Screen.HomeDashboard) },
                        onBack = { viewModel.navigateTo(Screen.Welcome) }
                    )
                }
                is Screen.SignUp -> {
                    SignUpScreen(
                        onSignUpSuccess = { viewModel.navigateTo(Screen.OnboardingGoal) },
                        onBack = { viewModel.navigateTo(Screen.Welcome) }
                    )
                }
                is Screen.OnboardingGoal -> {
                    OnboardingGoalScreen(
                        onGoalSelected = { goal -> viewModel.completeOnboardingGoal(goal) }
                    )
                }
                is Screen.OnboardingAvatar -> {
                    OnboardingAvatarScreen(
                        currentName = userProgress.name,
                        onAvatarSelected = { avatar -> viewModel.completeOnboardingAvatar(avatar) }
                    )
                }
                is Screen.OnboardingLevel -> {
                    OnboardingLevelScreen(
                        onLevelSelected = { level -> viewModel.completeOnboardingLevel(level) }
                    )
                }
                is Screen.HomeDashboard -> {
                    HomeDashboardScreen(
                        userProgress = userProgress,
                        lessons = lessons,
                        challenges = challenges,
                        onNavigate = { viewModel.navigateTo(it) },
                        onCompleteChallenge = { id -> viewModel.completeDailyChallenge(id) }
                    )
                }
                is Screen.SubjectsGrid -> {
                    SubjectsGridScreen(
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                }
                is Screen.CourseDetail -> {
                    CourseDetailScreen(
                        courseType = screen.courseType,
                        allLessons = lessons,
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                }
                is Screen.LessonView -> {
                    LessonScreen(
                        courseType = screen.courseType,
                        lesson = screen.lesson,
                        onBack = { viewModel.navigateTo(Screen.CourseDetail(screen.courseType)) },
                        onStartQuiz = { viewModel.navigateTo(Screen.QuizView(screen.courseType, screen.lesson)) }
                    )
                }
                is Screen.QuizView -> {
                    QuizScreen(
                        courseType = screen.courseType,
                        lesson = screen.lesson,
                        onBack = { viewModel.navigateTo(Screen.CourseDetail(screen.courseType)) },
                        onQuizCompleted = { score ->
                            viewModel.completeCurrentQuiz(screen.courseType, screen.lesson, score)
                        }
                    )
                }
                is Screen.QuizResultView -> {
                    QuizResultScreen(
                        courseType = screen.courseType,
                        score = screen.score,
                        maxQuestions = screen.maxQuestions,
                        xpEarned = screen.xpEarned,
                        coinsEarned = screen.coinsEarned,
                        onContinue = { viewModel.navigateTo(Screen.HomeDashboard) },
                        onRetry = {
                            val activeLesson = lessons.find { it.type == screen.courseType && !it.isCompleted } 
                                ?: lessons.first { it.type == screen.courseType }
                            viewModel.navigateTo(Screen.QuizView(screen.courseType, activeLesson))
                        }
                    )
                }
                is Screen.LearningPath -> {
                    LearningPathScreen(
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                }
                is Screen.RewardsCenter -> {
                    RewardsCenterScreen(
                        userProgress = userProgress,
                        onBack = { viewModel.navigateTo(Screen.HomeDashboard) }
                    )
                }
                is Screen.DailyStreak -> {
                    DailyStreakScreen(
                        userProgress = userProgress,
                        onBack = { viewModel.navigateTo(Screen.HomeDashboard) }
                    )
                }
                is Screen.Leaderboard -> {
                    LeaderboardScreen(
                        userProgress = userProgress,
                        selectedTab = viewModel.leaderboardTab.value,
                        onTabSelected = { viewModel.leaderboardTab.value = it },
                        onBack = { viewModel.navigateTo(Screen.HomeDashboard) }
                    )
                }
                is Screen.Profile -> {
                    ProfileScreen(
                        userProgress = userProgress,
                        onNavigate = { viewModel.navigateTo(it) },
                        onReset = { viewModel.resetStats() }
                    )
                }
                is Screen.Certificates -> {
                    CertificatesScreen(
                        userProgress = userProgress,
                        onBack = { viewModel.navigateTo(Screen.Profile) }
                    )
                }
                is Screen.CodingModule -> {
                    CodingModuleScreen(
                        viewModel = viewModel,
                        onBack = { viewModel.navigateTo(Screen.HomeDashboard) }
                    )
                }
                is Screen.AITutor -> {
                    AITutorScreen(
                        viewModel = viewModel,
                        onBack = { viewModel.navigateTo(Screen.HomeDashboard) }
                    )
                }
                is Screen.ParentDashboard -> {
                    ParentDashboardScreen(
                        onBack = { viewModel.navigateTo(Screen.Settings) }
                    )
                }
                is Screen.TeacherDashboard -> {
                    TeacherDashboardScreen(
                        onBack = { viewModel.navigateTo(Screen.Settings) }
                    )
                }
                is Screen.PremiumSubscription -> {
                    PremiumSubscriptionScreen(
                        viewModel = viewModel,
                        onBack = { viewModel.navigateTo(Screen.Profile) }
                    )
                }
                is Screen.Settings -> {
                    SettingsScreen(
                        viewModel = viewModel,
                        onBack = { viewModel.navigateTo(Screen.Profile) }
                    )
                }
                is Screen.Notifications -> {
                    NotificationsScreen(
                        onBack = { viewModel.navigateTo(Screen.HomeDashboard) }
                    )
                }
            }
        }
    }
}
