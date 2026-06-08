package com.example.ui.screens

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class Screen {
    object Splash : Screen()
    object Welcome : Screen()
    object Login : Screen()
    object SignUp : Screen()
    object OnboardingGoal : Screen()
    object OnboardingAvatar : Screen()
    object OnboardingLevel : Screen()
    object HomeDashboard : Screen()
    object SubjectsGrid : Screen()
    data class CourseDetail(val courseType: String) : Screen()
    data class LessonView(val courseType: String, val lesson: LessonStatusEntity) : Screen()
    data class QuizView(val courseType: String, val lesson: LessonStatusEntity) : Screen()
    data class QuizResultView(val courseType: String, val score: Int, val maxQuestions: Int = 5, val xpEarned: Int, val coinsEarned: Int) : Screen()
    object LearningPath : Screen()
    object RewardsCenter : Screen()
    object DailyStreak : Screen()
    object Leaderboard : Screen()
    object Profile : Screen()
    object Certificates : Screen()
    object CodingModule : Screen()
    object AITutor : Screen()
    object ParentDashboard : Screen()
    object TeacherDashboard : Screen()
    object PremiumSubscription : Screen()
    object Settings : Screen()
    object Notifications : Screen()
}

class CandyLearnViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: GameRepository
    
    // UI states
    var currentScreen = mutableStateOf<Screen>(Screen.Splash)
    
    private val _userProgress = MutableStateFlow(UserProgressEntity())
    val userProgress: StateFlow<UserProgressEntity> = _userProgress.asStateFlow()

    private val _lessons = MutableStateFlow<List<LessonStatusEntity>>(emptyList())
    val lessons: StateFlow<List<LessonStatusEntity>> = _lessons.asStateFlow()

    private val _challenges = MutableStateFlow<List<DailyChallengeEntity>>(emptyList())
    val challenges: StateFlow<List<DailyChallengeEntity>> = _challenges.asStateFlow()

    // Coding Screen State
    var selectedLanguage = mutableStateOf("Python")
    var userCode = mutableStateOf("# Write code to multiply standard candy boxes!\ncandies = 5\nboxes = 10\nprint(candies * boxes)")
    var codeOutput = mutableStateOf("")
    var aiHintText = mutableStateOf("")
    var isCompilingCode = mutableStateOf(false)

    // Chat AI Mascot State
    var chatMessages = mutableStateOf<List<Pair<String, Boolean>>>(listOf(
        "Hi there, Priya! 🦖 I'm Candy, your sweet learning mascot! What magical topic should we learn today? 🍬" to false
    ))
    var isChatLoading = mutableStateOf(false)

    // Leaderboard selected tab
    var leaderboardTab = mutableStateOf("Friends") // "Friends", "School", "Global"

    // Quiz dynamic states
    var activeQuestionIndex = mutableStateOf(0)
    var selectedChoiceIndex = mutableStateOf<Int?>(null)
    var showHint = mutableStateOf(false)
    var quizTimer = mutableStateOf(30)
    var currentQuizScore = mutableStateOf(0)

    init {
        val db = AppDatabase.getDatabase(application)
        repository = GameRepository(db)
        
        viewModelScope.launch {
            repository.prePopulateIfEmpty()
            
            // Observe data
            launch {
                repository.userProgress.collect { progress ->
                    progress?.let { _userProgress.value = it }
                }
            }
            launch {
                repository.allLessons.collect { list ->
                    _lessons.value = list
                }
            }
            launch {
                repository.dailyChallenges.collect { list ->
                    _challenges.value = list
                }
            }
        }
    }

    // Navigation functions
    fun navigateTo(screen: Screen) {
        currentScreen.value = screen
    }

    fun completeOnboardingGoal(goal: String) {
        viewModelScope.launch {
            val updated = _userProgress.value.copy(goal = goal)
            repository.updateProgress(updated)
            navigateTo(Screen.OnboardingAvatar)
        }
    }

    fun completeOnboardingAvatar(avatar: String) {
        viewModelScope.launch {
            val updated = _userProgress.value.copy(avatar = avatar)
            repository.updateProgress(updated)
            navigateTo(Screen.OnboardingLevel)
        }
    }

    fun completeOnboardingLevel(level: String) {
        viewModelScope.launch {
            val updated = _userProgress.value.copy(skillLevel = level)
            repository.updateProgress(updated)
            navigateTo(Screen.HomeDashboard)
        }
    }

    fun earnRewards(xp: Int, coins: Int, gems: Int) {
        viewModelScope.launch {
            repository.addRewards(xp, coins, gems)
        }
    }

    fun completeDailyChallenge(challengeId: String) {
        viewModelScope.launch {
            repository.completeChallenge(challengeId)
        }
    }

    fun runUserCode() {
        viewModelScope.launch {
            isCompilingCode.value = true
            kotlinx.coroutines.delay(1000)
            isCompilingCode.value = false
            
            val code = userCode.value
            if (code.contains("print")) {
                val match = Regex("""print\((.*)\)""").find(code)
                val expression = match?.groupValues?.get(1) ?: "\"Successful execution!\""
                if (expression.contains("*") || expression.contains("candies")) {
                    codeOutput.value = ">>> Running...\n50\n🎉 Awesome! Code executed perfectly!"
                } else {
                    codeOutput.value = ">>> Running...\n$expression\n🎉 Code compilation complete!"
                }
            } else {
                codeOutput.value = ">>> Compiling...\nExecution success!"
            }
            // Give 25 coins for coding execution!
            earnRewards(10, 25, 0)
        }
    }

    fun getAICodeHint() {
        viewModelScope.launch {
            aiHintText.value = "🦖 Candy is formulating a sweet hint..."
            val prompt = "Give an extremely simple child-friendly, short hint for solving this coding task: '${userCode.value}' in language '${selectedLanguage.value}' using candy analogies. Under 2 sentences!"
            val hint = GeminiTutor.askCandy(prompt)
            aiHintText.value = hint
        }
    }

    fun sendChatMessage(msg: String) {
        if (msg.trim().isEmpty()) return
        chatMessages.value = chatMessages.value + (msg to true)
        
        viewModelScope.launch {
            isChatLoading.value = true
            val candyResponse = GeminiTutor.askCandy(msg)
            chatMessages.value = chatMessages.value + (candyResponse to false)
            isChatLoading.value = false
        }
    }

    fun completeCurrentQuiz(courseType: String, lesson: LessonStatusEntity, score: Int) {
        viewModelScope.launch {
            val maxQ = 5
            val accuracy = (score.toFloat() / maxQ * 100).toInt()
            val xpEarned = score * 10 + 10
            val coinsEarned = score * 5 + 5
            
            repository.updateLessonCompletion(courseType, lesson.lessonId, score, xpEarned, coinsEarned)
            navigateTo(Screen.QuizResultView(courseType, score, maxQ, xpEarned, coinsEarned))
        }
    }

    fun toggleSubscriptionStatus() {
        viewModelScope.launch {
            val updated = _userProgress.value.copy(isPremium = !_userProgress.value.isPremium)
            repository.updateProgress(updated)
        }
    }

    fun resetStats() {
        viewModelScope.launch {
            repository.resetAllData()
            chatMessages.value = listOf(
                "Hi there, Priya! 🦖 I'm Candy, your sweet learning mascot! What magical topic should we learn today? 🍬" to false
            )
            aiHintText.value = ""
            userCode.value = "# Write code to multiply standard candy boxes!\ncandies = 5\nboxes = 10\nprint(candies * boxes)"
            codeOutput.value = ""
        }
    }
}
