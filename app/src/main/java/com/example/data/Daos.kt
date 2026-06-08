package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM user_progress WHERE id = 1")
    fun getUserProgress(): Flow<UserProgressEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(progress: UserProgressEntity)
}

@Dao
interface LessonDao {
    @Query("SELECT * FROM lessons")
    fun getAllLessons(): Flow<List<LessonStatusEntity>>

    @Query("SELECT * FROM lessons WHERE courseId = :courseId")
    fun getLessonsByCourse(courseId: String): Flow<List<LessonStatusEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLessons(lessons: List<LessonStatusEntity>)

    @Update
    suspend fun updateLesson(lesson: LessonStatusEntity)
}

@Dao
interface ChallengeDao {
    @Query("SELECT * FROM daily_challenges")
    fun getDailyChallenges(): Flow<List<DailyChallengeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenges(challenges: List<DailyChallengeEntity>)

    @Update
    suspend fun updateChallenge(challenge: DailyChallengeEntity)
}
