package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgressEntity(
    @PrimaryKey val id: Int = 1,
    val name: String = "Priya Sharma",
    val avatar: String = "👧", // Emoji-based or icon lookup
    val level: Int = 5,
    val xp: Int = 1350,
    val coins: Int = 420,
    val gems: Int = 15,
    val streak: Int = 7,
    val goal: String = "Coding",
    val skillLevel: String = "Beginner",
    val isPremium: Boolean = false,
    val email: String = "priya@candylearn.com"
)

@Entity(tableName = "lessons", primaryKeys = ["courseId", "lessonId"])
data class LessonStatusEntity(
    val courseId: String,
    val lessonId: String,
    val title: String,
    val type: String, // "Math", "Science", "Coding", "English", "GK"
    val xpReward: Int = 50,
    val isCompleted: Boolean = false,
    val isUnlocked: Boolean = false,
    val score: Int = 0,
    val timeMinutes: Int = 10
)

@Entity(tableName = "daily_challenges")
data class DailyChallengeEntity(
    @PrimaryKey val id: String,
    val title: String,
    val topic: String, // "Solve 10 questions", "Coding Puzzle", "Reading Challenge"
    val xpReward: Int = 90,
    val isCompleted: Boolean = false
)
