package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {
    @Query("SELECT * FROM study_blocks ORDER BY dayNumber ASC, orderIndex ASC")
    fun observeAllBlocks(): Flow<List<StudyBlockEntity>>

    @Query("SELECT * FROM study_blocks WHERE dayNumber = :dayNumber ORDER BY orderIndex ASC")
    fun observeBlocksForDay(dayNumber: Int): Flow<List<StudyBlockEntity>>

    @Query("SELECT COUNT(*) FROM study_blocks")
    suspend fun getBlockCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBlocks(blocks: List<StudyBlockEntity>)

    @Query("UPDATE study_blocks SET isCompleted = :completed, loggedMinutes = :loggedMinutes WHERE id = :blockId")
    suspend fun updateBlockCompletion(blockId: String, completed: Boolean, loggedMinutes: Int)

    @Query("UPDATE study_blocks SET notes = :notes WHERE id = :blockId")
    suspend fun updateBlockNotes(blockId: String, notes: String)

    @Query("SELECT * FROM daily_habits ORDER BY dayNumber ASC, habitIndex ASC")
    fun observeAllHabits(): Flow<List<DailyHabitEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertHabits(habits: List<DailyHabitEntity>)

    @Query("UPDATE daily_habits SET isCompleted = :completed WHERE id = :habitId")
    suspend fun updateHabitCompletion(habitId: String, completed: Boolean)

    @Query("SELECT * FROM syllabus_items ORDER BY subjectId ASC, orderIndex ASC")
    fun observeAllSyllabusItems(): Flow<List<SyllabusItemEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSyllabusItems(items: List<SyllabusItemEntity>)

    @Query("UPDATE syllabus_items SET isCompleted = :completed WHERE id = :itemId")
    suspend fun updateSyllabusItemCompletion(itemId: String, completed: Boolean)

    @Query("SELECT * FROM subject_metrics")
    fun observeAllSubjectMetrics(): Flow<List<SubjectMetricEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSubjectMetrics(metrics: List<SubjectMetricEntity>)

    @Query("UPDATE subject_metrics SET progressCount = :count WHERE subjectId = :subjectId")
    suspend fun updateSubjectProgressCount(subjectId: String, count: Int)

    @Query("UPDATE subject_metrics SET latestMockScore = :score WHERE subjectId = :subjectId")
    suspend fun updateSubjectMockScore(subjectId: String, score: Int?)

    @Query("SELECT * FROM weekly_reviews ORDER BY weekNumber ASC")
    fun observeWeeklyReviews(): Flow<List<WeeklyReviewEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertWeeklyReviews(reviews: List<WeeklyReviewEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWeeklyReview(review: WeeklyReviewEntity)
}
