package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.SubjectChemistryDark
import com.example.ui.theme.SubjectChemistryLight
import com.example.ui.theme.SubjectCivicsDark
import com.example.ui.theme.SubjectCivicsLight
import com.example.ui.theme.SubjectComputingDark
import com.example.ui.theme.SubjectComputingLight
import com.example.ui.theme.SubjectEnglishDark
import com.example.ui.theme.SubjectEnglishLight
import com.example.ui.theme.SubjectMathDark
import com.example.ui.theme.SubjectMathLight
import com.example.ui.theme.SubjectMockDark
import com.example.ui.theme.SubjectMockLight
import com.example.ui.theme.SubjectPhysicsDark
import com.example.ui.theme.SubjectPhysicsLight

enum class SubjectId(
    val displayName: String,
    val shortName: String,
    val credits: Int,
    val creditSharePercent: Int,
    val weeklyTargetHours: Float,
    val studyMethod: String,
    val syllabusSummary: String,
    val lightColor: Color,
    val darkColor: Color
) {
    MATH(
        displayName = "Mathematics",
        shortName = "Math",
        credits = 4,
        creditSharePercent = 20,
        weeklyTargetHours = 6.75f,
        studyMethod = "20% theory / 80% problem-solving",
        syllabusSummary = "5 units",
        lightColor = SubjectMathLight,
        darkColor = SubjectMathDark
    ),
    PHYSICS(
        displayName = "Physics",
        shortName = "Physics",
        credits = 4,
        creditSharePercent = 20,
        weeklyTargetHours = 6.75f,
        studyMethod = "30% concepts / 70% calculations",
        syllabusSummary = "7 units / 200 pages",
        lightColor = SubjectPhysicsLight,
        darkColor = SubjectPhysicsDark
    ),
    COMPUTING(
        displayName = "Computer Science",
        shortName = "Computing",
        credits = 3,
        creditSharePercent = 15,
        weeklyTargetHours = 6.25f,
        studyMethod = "30% theory / 70% coding and tracing",
        syllabusSummary = "16 units",
        lightColor = SubjectComputingLight,
        darkColor = SubjectComputingDark
    ),
    CHEMISTRY(
        displayName = "Chemistry",
        shortName = "Chemistry",
        credits = 3,
        creditSharePercent = 15,
        weeklyTargetHours = 5.0f,
        studyMethod = "40% theory / 60% calculations & reactions",
        syllabusSummary = "5 units",
        lightColor = SubjectChemistryLight,
        darkColor = SubjectChemistryDark
    ),
    CIVICS(
        displayName = "Civics",
        shortName = "Civics",
        credits = 3,
        creditSharePercent = 15,
        weeklyTargetHours = 4.75f,
        studyMethod = "40% reading / 60% recall and questions",
        syllabusSummary = "6 units / 185 slides",
        lightColor = SubjectCivicsLight,
        darkColor = SubjectCivicsDark
    ),
    ENGLISH(
        displayName = "English",
        shortName = "English",
        credits = 3,
        creditSharePercent = 15,
        weeklyTargetHours = 5.5f,
        studyMethod = "30% grammar & vocab / 70% exercises",
        syllabusSummary = "All assigned grammar topics",
        lightColor = SubjectEnglishLight,
        darkColor = SubjectEnglishDark
    ),
    MOCK(
        displayName = "Mock & Error Review",
        shortName = "Mock",
        credits = 0,
        creditSharePercent = 0,
        weeklyTargetHours = 4.0f,
        studyMethod = "3 hrs flexible practice + 1 hr error correction",
        syllabusSummary = "Rotating Sunday mocks",
        lightColor = SubjectMockLight,
        darkColor = SubjectMockDark
    );

    fun accentColor(isDarkTheme: Boolean): Color = if (isDarkTheme) darkColor else lightColor

    companion object {
        val coreSubjects: List<SubjectId> = listOf(MATH, PHYSICS, COMPUTING, CHEMISTRY, CIVICS, ENGLISH)
    }
}

enum class CycleStage(
    val title: String,
    val minutes: Int,
    val prompt: String
) {
    RECALL(
        title = "Recall",
        minutes = 10,
        prompt = "Write down key formulas, definitions, or concepts from memory before opening notes."
    ),
    REVISE(
        title = "Revise",
        minutes = 20,
        prompt = "Review the unit concepts, fill memory gaps, and clarify weak points."
    ),
    PRACTICE(
        title = "Practice",
        minutes = 35,
        prompt = "Solve problems, trace code, or answer drills without looking at solutions."
    ),
    CORRECT(
        title = "Correct",
        minutes = 10,
        prompt = "Check answers carefully and log every mistake in your error notebook."
    )
}

data class RoadmapPhase(
    val number: Int,
    val dateRange: String,
    val dayRange: String,
    val title: String,
    val description: String,
    val ratioLabel: String,
    val startDay: Int,
    val endDay: Int
)

data class DayMetadata(
    val dayNumber: Int,
    val dateLabel: String,
    val fullDateLabel: String,
    val dayOfWeekShort: String,
    val dayOfWeekFull: String,
    val weekNumber: Int,
    val plannedHoursLabel: String
)
