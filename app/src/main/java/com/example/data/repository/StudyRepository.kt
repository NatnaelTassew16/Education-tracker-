package com.example.data.repository

import com.example.data.local.DailyHabitEntity
import com.example.data.local.StudyBlockEntity
import com.example.data.local.StudyDao
import com.example.data.local.StudyPlanSeed
import com.example.data.local.SubjectMetricEntity
import com.example.data.local.SyllabusItemEntity
import com.example.data.local.WeeklyReviewEntity
import kotlinx.coroutines.flow.Flow

class StudyRepository(private val dao: StudyDao) {

    val allBlocks: Flow<List<StudyBlockEntity>> = dao.observeAllBlocks()
    val allHabits: Flow<List<DailyHabitEntity>> = dao.observeAllHabits()
    val allSyllabusItems: Flow<List<SyllabusItemEntity>> = dao.observeAllSyllabusItems()
    val allSubjectMetrics: Flow<List<SubjectMetricEntity>> = dao.observeAllSubjectMetrics()
    val weeklyReviews: Flow<List<WeeklyReviewEntity>> = dao.observeWeeklyReviews()

    suspend fun ensureSeeded() {
        if (dao.getBlockCount() == 0) {
            dao.insertBlocks(StudyPlanSeed.buildStudyBlocks())
            dao.insertHabits(StudyPlanSeed.buildDailyHabits())
            dao.insertSyllabusItems(StudyPlanSeed.buildSyllabusItems())
            dao.insertSubjectMetrics(StudyPlanSeed.buildSubjectMetrics())
            dao.insertWeeklyReviews(StudyPlanSeed.buildWeeklyReviews())
        }
    }

    suspend fun toggleBlockCompletion(block: StudyBlockEntity) {
        val nextCompleted = !block.isCompleted
        val nextLogged = if (nextCompleted) {
            if (block.loggedMinutes > 0) block.loggedMinutes else block.plannedMinutes
        } else {
            0
        }
        dao.updateBlockCompletion(block.id, nextCompleted, nextLogged)
    }

    suspend fun completeBlockFromTimer(block: StudyBlockEntity, sessionMinutes: Int) {
        val totalLogged = maxOf(block.loggedMinutes + sessionMinutes, block.plannedMinutes)
        dao.updateBlockCompletion(block.id, true, totalLogged)
    }

    suspend fun updateBlockNotes(blockId: String, notes: String) {
        dao.updateBlockNotes(blockId, notes)
    }

    suspend fun toggleHabit(habit: DailyHabitEntity) {
        dao.updateHabitCompletion(habit.id, !habit.isCompleted)
    }

    suspend fun toggleSyllabusItem(item: SyllabusItemEntity) {
        dao.updateSyllabusItemCompletion(item.id, !item.isCompleted)
    }

    suspend fun updateSubjectProgressCount(subjectId: String, count: Int) {
        dao.updateSubjectProgressCount(subjectId, count)
    }

    suspend fun updateSubjectMockScore(subjectId: String, score: Int?) {
        dao.updateSubjectMockScore(subjectId, score)
    }

    suspend fun saveWeeklyReview(review: WeeklyReviewEntity) {
        dao.upsertWeeklyReview(review)
    }
}
