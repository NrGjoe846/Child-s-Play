package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GameRepository(private val db: AppDatabase) {
    private val userDao = db.userDao()
    private val lessonDao = db.lessonDao()
    private val challengeDao = db.challengeDao()

    val userProgress: Flow<UserProgressEntity?> = userDao.getUserProgress()
    val allLessons: Flow<List<LessonStatusEntity>> = lessonDao.getAllLessons()
    val dailyChallenges: Flow<List<DailyChallengeEntity>> = challengeDao.getDailyChallenges()

    suspend fun getLessonsByCourse(courseId: String): List<LessonStatusEntity> = withContext(Dispatchers.IO) {
        lessonDao.getLessonsByCourse(courseId).firstOrNull() ?: emptyList()
    }

    suspend fun prePopulateIfEmpty() = withContext(Dispatchers.IO) {
        val currentUser = userDao.getUserProgress().firstOrNull()
        if (currentUser == null) {
            userDao.insertOrUpdate(UserProgressEntity())
        }

        val lessons = lessonDao.getAllLessons().firstOrNull() ?: emptyList()
        if (lessons.isEmpty()) {
            val initialLessons = listOf(
                LessonStatusEntity("Math", "math_1", "Addition Basics", "Math", 50, true, true, 8, 10),
                LessonStatusEntity("Math", "math_2", "Subtraction Jam", "Math", 60, true, true, 10, 12),
                LessonStatusEntity("Math", "math_3", "Multiplication Mania", "Math", 70, false, true, 0, 15),
                LessonStatusEntity("Math", "math_4", "Division Candy Quest", "Math", 80, false, false, 0, 15),
                
                LessonStatusEntity("Science", "sci_1", "Solar System Wonders", "Science", 50, true, true, 8, 8),
                LessonStatusEntity("Science", "sci_2", "Plant Life Cycles", "Science", 65, false, true, 0, 10),
                LessonStatusEntity("Science", "sci_3", "Simple Machines Rocket", "Science", 75, false, false, 0, 12),

                LessonStatusEntity("Coding", "code_1", "Intro to Python & Candy", "Coding", 50, true, true, 9, 10),
                LessonStatusEntity("Coding", "code_2", "Variables Box Store", "Coding", 60, false, true, 0, 12),
                LessonStatusEntity("Coding", "code_3", "Magical Loops Spinner", "Coding", 70, false, false, 0, 15),
                LessonStatusEntity("Coding", "code_4", "Secret Functions Gate", "Coding", 80, false, false, 0, 18),

                LessonStatusEntity("English", "eng_1", "A B C Word Play", "English", 50, true, true, 10, 8),
                LessonStatusEntity("English", "eng_2", "Spelling Matching Stars", "English", 60, false, true, 0, 10),

                LessonStatusEntity("GK", "gk_1", "Capital Cities Balloon", "GK", 50, false, true, 0, 8),
                LessonStatusEntity("GK", "gk_2", "Animal Fun Run Secrets", "GK", 60, false, false, 0, 10)
            )
            lessonDao.insertLessons(initialLessons)
        }

        val challenges = challengeDao.getDailyChallenges().firstOrNull() ?: emptyList()
        if (challenges.isEmpty()) {
            val initialChallenges = listOf(
                DailyChallengeEntity("challenge_q", "Solve 10 questions on Addition", "Math Challenge"),
                DailyChallengeEntity("challenge_coding", "Create a Python Variable", "Coding Challenge"),
                DailyChallengeEntity("challenge_reading", "Read the Solar System Guide", "Science Challenge")
            )
            challengeDao.insertChallenges(initialChallenges)
        }
    }

    suspend fun updateProgress(progress: UserProgressEntity) = withContext(Dispatchers.IO) {
        userDao.insertOrUpdate(progress)
    }

    suspend fun updateLessonCompletion(courseId: String, lessonId: String, score: Int, xpEarned: Int, coinsEarned: Int) = withContext(Dispatchers.IO) {
        val list = lessonDao.getAllLessons().firstOrNull() ?: return@withContext
        val match = list.find { it.courseId == courseId && it.lessonId == lessonId }
        if (match != null) {
            lessonDao.updateLesson(match.copy(isCompleted = true, score = score))
            
            // Unlock the next lesson in sequence
            val sequence = list.filter { it.courseId == courseId }
            val currentIndex = sequence.indexOfFirst { it.lessonId == lessonId }
            if (currentIndex != -1 && currentIndex + 1 < sequence.size) {
                val nextLesson = sequence[currentIndex + 1]
                lessonDao.updateLesson(nextLesson.copy(isUnlocked = true))
            }
        }

        // Add rewards to active student
        userDao.getUserProgress().firstOrNull()?.let { user ->
            val updatedUser = user.copy(
                xp = user.xp + xpEarned,
                coins = user.coins + coinsEarned,
                level = if (user.xp + xpEarned >= (user.level * 300) + 500) user.level + 1 else user.level
            )
            userDao.insertOrUpdate(updatedUser)
        }
    }

    suspend fun addRewards(xpEarned: Int, coinsEarned: Int, gemsEarned: Int) = withContext(Dispatchers.IO) {
        userDao.getUserProgress().firstOrNull()?.let { user ->
            val updatedUser = user.copy(
                xp = user.xp + xpEarned,
                coins = user.coins + coinsEarned,
                gems = user.gems + gemsEarned,
                level = if (user.xp + xpEarned >= (user.level * 300) + 500) user.level + 1 else user.level
            )
            userDao.insertOrUpdate(updatedUser)
        }
    }

    suspend fun completeChallenge(id: String) = withContext(Dispatchers.IO) {
        val challenges = challengeDao.getDailyChallenges().firstOrNull() ?: return@withContext
        val challenge = challenges.find { it.id == id }
        if (challenge != null && !challenge.isCompleted) {
            challengeDao.updateChallenge(challenge.copy(isCompleted = true))
            addRewards(challenge.xpReward, 50, 1)
        }
    }

    suspend fun resetAllData() = withContext(Dispatchers.IO) {
        userDao.insertOrUpdate(UserProgressEntity())
        val defaultLessons = listOf(
            LessonStatusEntity("Math", "math_1", "Addition Basics", "Math", 50, true, true, 8, 10),
            LessonStatusEntity("Math", "math_2", "Subtraction Jam", "Math", 60, true, true, 10, 12),
            LessonStatusEntity("Math", "math_3", "Multiplication Mania", "Math", 70, false, true, 0, 15),
            LessonStatusEntity("Math", "math_4", "Division Candy Quest", "Math", 80, false, false, 0, 15),
            
            LessonStatusEntity("Science", "sci_1", "Solar System Wonders", "Science", 50, true, true, 8, 8),
            LessonStatusEntity("Science", "sci_2", "Plant Life Cycles", "Science", 65, false, true, 0, 10),
            LessonStatusEntity("Science", "sci_3", "Simple Machines Rocket", "Science", 75, false, false, 0, 12),

            LessonStatusEntity("Coding", "code_1", "Intro to Python & Candy", "Coding", 50, true, true, 9, 10),
            LessonStatusEntity("Coding", "code_2", "Variables Box Store", "Coding", 60, false, true, 0, 12),
            LessonStatusEntity("Coding", "code_3", "Magical Loops Spinner", "Coding", 70, false, false, 0, 15),
            LessonStatusEntity("Coding", "code_4", "Secret Functions Gate", "Coding", 80, false, false, 0, 18),

            LessonStatusEntity("English", "eng_1", "A B C Word Play", "English", 50, true, true, 10, 8),
            LessonStatusEntity("English", "eng_2", "Spelling Matching Stars", "English", 60, false, true, 0, 10),

            LessonStatusEntity("GK", "gk_1", "Capital Cities Balloon", "GK", 50, false, true, 0, 8),
            LessonStatusEntity("GK", "gk_2", "Animal Fun Run Secrets", "GK", 60, false, false, 0, 10)
        )
        lessonDao.insertLessons(defaultLessons)
        
        val defaultChallenges = listOf(
            DailyChallengeEntity("challenge_q", "Solve 10 questions on Addition", "Math Challenge"),
            DailyChallengeEntity("challenge_coding", "Create a Python Variable", "Coding Challenge"),
            DailyChallengeEntity("challenge_reading", "Read the Solar System Guide", "Science Challenge")
        )
        challengeDao.insertChallenges(defaultChallenges)
    }
}
