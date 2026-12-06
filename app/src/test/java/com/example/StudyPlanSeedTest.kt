package com.example

import com.example.data.local.StudyPlanSeed
import com.example.model.SubjectId
import org.junit.Assert.assertEquals
import org.junit.Test

class StudyPlanSeedTest {

    @Test
    fun weeklyBlocksTotalExactly39Hours() {
        val blocks = StudyPlanSeed.buildStudyBlocks()
        for (week in 1..4) {
            val startDay = (week - 1) * 7 + 1
            val endDay = week * 7
            val weekBlocks = blocks.filter { it.dayNumber in startDay..endDay }
            val totalMinutes = weekBlocks.sumOf { it.plannedMinutes }
            assertEquals("Week $week should total 2340 minutes (39 hrs)", 2340, totalMinutes)
        }
    }

    @Test
    fun week1SubjectMinutesMatchPdfBreakdown() {
        val week1 = StudyPlanSeed.buildStudyBlocks().filter { it.dayNumber in 1..7 }
        assertEquals(405, week1.filter { it.subjectId == SubjectId.MATH.name }.sumOf { it.plannedMinutes })
        assertEquals(405, week1.filter { it.subjectId == SubjectId.PHYSICS.name }.sumOf { it.plannedMinutes })
        assertEquals(375, week1.filter { it.subjectId == SubjectId.COMPUTING.name }.sumOf { it.plannedMinutes })
        assertEquals(300, week1.filter { it.subjectId == SubjectId.CHEMISTRY.name }.sumOf { it.plannedMinutes })
        assertEquals(285, week1.filter { it.subjectId == SubjectId.CIVICS.name }.sumOf { it.plannedMinutes })
        assertEquals(330, week1.filter { it.subjectId == SubjectId.ENGLISH.name }.sumOf { it.plannedMinutes })
        assertEquals(240, week1.filter { it.subjectId == SubjectId.MOCK.name }.sumOf { it.plannedMinutes })
    }

    @Test
    fun all30DaysAndHabitsAndSyllabusAreSeeded() {
        val blocks = StudyPlanSeed.buildStudyBlocks()
        assertEquals(30, blocks.map { it.dayNumber }.distinct().size)

        val habits = StudyPlanSeed.buildDailyHabits()
        assertEquals(210, habits.size)

        val syllabus = StudyPlanSeed.buildSyllabusItems()
        assertEquals(5, syllabus.count { it.subjectId == SubjectId.MATH.name })
        assertEquals(7, syllabus.count { it.subjectId == SubjectId.PHYSICS.name })
        assertEquals(16, syllabus.count { it.subjectId == SubjectId.COMPUTING.name })
        assertEquals(5, syllabus.count { it.subjectId == SubjectId.CHEMISTRY.name })
        assertEquals(6, syllabus.count { it.subjectId == SubjectId.CIVICS.name })
        assertEquals(10, syllabus.count { it.subjectId == SubjectId.ENGLISH.name })
    }
}
