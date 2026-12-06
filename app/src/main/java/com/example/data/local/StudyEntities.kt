package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_blocks")
data class StudyBlockEntity(
    @PrimaryKey val id: String, // e.g., "d01_b0"
    val dayNumber: Int,         // 1..30
    val orderIndex: Int,        // 0..4
    val timeRange: String,      // e.g., "11:30 AM - 12:45 PM"
    val subjectId: String,      // SubjectId.name
    val targetDescription: String,
    val plannedMinutes: Int,
    val loggedMinutes: Int = 0,
    val isCompleted: Boolean = false,
    val isEarlyMorning: Boolean = false,
    val notes: String = ""
)

@Entity(tableName = "daily_habits")
data class DailyHabitEntity(
    @PrimaryKey val id: String, // e.g., "d01_h0"
    val dayNumber: Int,
    val habitIndex: Int,
    val title: String,
    val isCompleted: Boolean = false
)

@Entity(tableName = "syllabus_items")
data class SyllabusItemEntity(
    @PrimaryKey val id: String, // e.g., "MATH_u1"
    val subjectId: String,
    val orderIndex: Int,
    val title: String,
    val subtitle: String,
    val isCompleted: Boolean = false
)

@Entity(tableName = "subject_metrics")
data class SubjectMetricEntity(
    @PrimaryKey val subjectId: String,
    val progressCount: Int,
    val progressTotal: Int,
    val progressUnitLabel: String, // e.g., "pages", "slides", or ""
    val latestMockScore: Int? = null
)

@Entity(tableName = "weekly_reviews")
data class WeeklyReviewEntity(
    @PrimaryKey val weekNumber: Int, // 1..4
    val targetPercent: Int,          // 65, 75, 85, 90
    val actualScore: Int? = null,
    val whatImproved: String = "",
    val whatRemainsDifficult: String = "",
    val whatWillChange: String = ""
)
