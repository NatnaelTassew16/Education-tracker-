package com.example.data.local

import com.example.model.DayMetadata
import com.example.model.RoadmapPhase
import com.example.model.SubjectId

object StudyPlanSeed {

    val roadmapPhases: List<RoadmapPhase> = listOf(
        RoadmapPhase(
            number = 1,
            dateRange = "Dec 7–13",
            dayRange = "Days 1–7",
            title = "Build your foundation",
            description = "Identify weak chapters, review fundamentals, prepare formula sheets and cover the first half of the syllabus.",
            ratioLabel = "60% learning / 40% practice",
            startDay = 1,
            endDay = 7
        ),
        RoadmapPhase(
            number = 2,
            dateRange = "Dec 14–20",
            dayRange = "Days 8–14",
            title = "Complete the syllabus",
            description = "Finish remaining chapters, solve worksheets, practice programming and create short notes.",
            ratioLabel = "40% learning / 60% practice",
            startDay = 8,
            endDay = 14
        ),
        RoadmapPhase(
            number = 3,
            dateRange = "Dec 21–27",
            dayRange = "Days 15–21",
            title = "Intensive practice",
            description = "Solve past exams and difficult questions without notes; improve speed and fix recurring mistakes.",
            ratioLabel = "20% revision / 80% practice",
            startDay = 15,
            endDay = 21
        ),
        RoadmapPhase(
            number = 4,
            dateRange = "Dec 28–Jan 3",
            dayRange = "Days 22–28",
            title = "Exam simulation",
            description = "Complete a timed mock exam in each subject, correct errors and target weak topics.",
            ratioLabel = "80% mock exams / 20% targeted revision",
            startDay = 22,
            endDay = 28
        ),
        RoadmapPhase(
            number = 5,
            dateRange = "Jan 4–5",
            dayRange = "Days 29–30",
            title = "Refresh your memory",
            description = "Review formulas, definitions, syntax and your mistake notebook. Avoid new chapters; prioritize sleep.",
            ratioLabel = "Light revision and rest",
            startDay = 29,
            endDay = 30
        )
    )

    val weeklyGoals: Map<Int, String> = mapOf(
        1 to "Math & Chemistry: Units 1–2 + start Unit 3 • Physics: 100 pages • Civics: 93 slides • Computing: 8 units • English: 5 grammar topics.",
        2 to "Math & Chemistry: finish Units 3–5 • Physics: remaining 100 pages • Civics: remaining 92 slides • Computing: remaining 8 units • English: 5 more grammar topics.",
        3 to "Intensive revision: Math Units 1–5 (8–12 mixed Qs/block), Physics Units 1–7 (6–10 problems), Computing Units 1–16 (3–5 coding problems), Chemistry Units 1–5 (6–10 problems), Civics Units 1–6 (15–20 key points), English (20–30 drills).",
        4 to "Timed exam simulation: Mon Math & Computing, Tue Physics & Chemistry, Wed English, Thu Civics. Use remaining blocks and Sunday mocks to correct mistakes and retest weak subjects.",
        5 to "Days 29–30 Light Final Revision: Jan 4 (Math, Computing, Civics) • Jan 5 (Physics, Chemistry, English). Review formula sheets, syntax, definitions & grammar errors. Finish early and sleep."
    )

    val dailyHabitTitles: List<String> = listOf(
        "Get 7–9 hours of sleep.",
        "Keep my phone away during study sessions.",
        "Complete all scheduled study blocks.",
        "Practice questions without looking at answers.",
        "Record mistakes in a separate notebook.",
        "Review yesterday's lessons.",
        "Prepare tomorrow's study materials."
    )

    val dayMetadataList: List<DayMetadata> = listOf(
        DayMetadata(1, "07 Dec", "Mon, Dec 7", "MON", "Monday", 1, "3 hr 45 min"),
        DayMetadata(2, "08 Dec", "Tue, Dec 8", "TUE", "Tuesday", 1, "3 hr 45 min"),
        DayMetadata(3, "09 Dec", "Wed, Dec 9", "WED", "Wednesday", 1, "6 hr 30 min"),
        DayMetadata(4, "10 Dec", "Thu, Dec 10", "THU", "Thursday", 1, "6 hr 15 min"),
        DayMetadata(5, "11 Dec", "Fri, Dec 11", "FRI", "Friday", 1, "6 hr 15 min"),
        DayMetadata(6, "12 Dec", "Sat, Dec 12", "SAT", "Saturday", 1, "6 hr 30 min"),
        DayMetadata(7, "13 Dec", "Sun, Dec 13", "SUN", "Sunday", 1, "6 hrs"),
        DayMetadata(8, "14 Dec", "Mon, Dec 14", "MON", "Monday", 2, "3 hr 45 min"),
        DayMetadata(9, "15 Dec", "Tue, Dec 15", "TUE", "Tuesday", 2, "3 hr 45 min"),
        DayMetadata(10, "16 Dec", "Wed, Dec 16", "WED", "Wednesday", 2, "6 hr 30 min"),
        DayMetadata(11, "17 Dec", "Thu, Dec 17", "THU", "Thursday", 2, "6 hr 15 min"),
        DayMetadata(12, "18 Dec", "Fri, Dec 18", "FRI", "Friday", 2, "6 hr 15 min"),
        DayMetadata(13, "19 Dec", "Sat, Dec 19", "SAT", "Saturday", 2, "6 hr 30 min"),
        DayMetadata(14, "20 Dec", "Sun, Dec 20", "SUN", "Sunday", 2, "6 hrs"),
        DayMetadata(15, "21 Dec", "Mon, Dec 21", "MON", "Monday", 3, "3 hr 45 min"),
        DayMetadata(16, "22 Dec", "Tue, Dec 22", "TUE", "Tuesday", 3, "3 hr 45 min"),
        DayMetadata(17, "23 Dec", "Wed, Dec 23", "WED", "Wednesday", 3, "6 hr 30 min"),
        DayMetadata(18, "24 Dec", "Thu, Dec 24", "THU", "Thursday", 3, "6 hr 15 min"),
        DayMetadata(19, "25 Dec", "Fri, Dec 25", "FRI", "Friday", 3, "6 hr 15 min"),
        DayMetadata(20, "26 Dec", "Sat, Dec 26", "SAT", "Saturday", 3, "6 hr 30 min"),
        DayMetadata(21, "27 Dec", "Sun, Dec 27", "SUN", "Sunday", 3, "6 hrs"),
        DayMetadata(22, "28 Dec", "Mon, Dec 28", "MON", "Monday", 4, "3 hr 45 min"),
        DayMetadata(23, "29 Dec", "Tue, Dec 29", "TUE", "Tuesday", 4, "3 hr 45 min"),
        DayMetadata(24, "30 Dec", "Wed, Dec 30", "WED", "Wednesday", 4, "6 hr 30 min"),
        DayMetadata(25, "31 Dec", "Thu, Dec 31", "THU", "Thursday", 4, "6 hr 15 min"),
        DayMetadata(26, "01 Jan", "Fri, Jan 1", "FRI", "Friday", 4, "6 hr 15 min"),
        DayMetadata(27, "02 Jan", "Sat, Jan 2", "SAT", "Saturday", 4, "6 hr 30 min"),
        DayMetadata(28, "03 Jan", "Sun, Jan 3", "SUN", "Sunday", 4, "6 hrs"),
        DayMetadata(29, "04 Jan", "Mon, Jan 4", "MON", "Monday", 5, "3 hr 45 min"),
        DayMetadata(30, "05 Jan", "Tue, Jan 5", "TUE", "Tuesday", 5, "3 hr 45 min")
    )

    fun phaseForDay(dayNumber: Int): RoadmapPhase {
        return roadmapPhases.firstOrNull { dayNumber in it.startDay..it.endDay } ?: roadmapPhases.first()
    }

    fun metadataForDay(dayNumber: Int): DayMetadata {
        return dayMetadataList.getOrElse((dayNumber - 1).coerceIn(0, 29)) { dayMetadataList.first() }
    }

    private data class SlotTemplate(
        val timeRange: String,
        val subject: SubjectId,
        val minutes: Int,
        val isEarly: Boolean = false
    )

    private fun slotsForWeekday(dayOfWeekShort: String): List<SlotTemplate> = when (dayOfWeekShort) {
        "MON" -> listOf(
            SlotTemplate("11:30 AM - 12:45 PM", SubjectId.MATH, 75),
            SlotTemplate("1:00 - 2:15 PM", SubjectId.COMPUTING, 75),
            SlotTemplate("2:30 - 3:45 PM", SubjectId.CIVICS, 75)
        )
        "TUE" -> listOf(
            SlotTemplate("11:30 AM - 12:45 PM", SubjectId.PHYSICS, 75),
            SlotTemplate("1:00 - 2:15 PM", SubjectId.CHEMISTRY, 75),
            SlotTemplate("2:30 - 3:45 PM", SubjectId.ENGLISH, 75)
        )
        "WED" -> listOf(
            SlotTemplate("8:00 - 9:30 AM", SubjectId.MATH, 90),
            SlotTemplate("9:45 - 11:15 AM", SubjectId.PHYSICS, 90),
            SlotTemplate("12:00 - 1:15 PM", SubjectId.COMPUTING, 75),
            SlotTemplate("1:30 - 2:45 PM", SubjectId.CHEMISTRY, 75),
            SlotTemplate("3:00 - 4:00 PM", SubjectId.ENGLISH, 60)
        )
        "THU" -> listOf(
            SlotTemplate("3:00 - 4:15 AM", SubjectId.PHYSICS, 75, isEarly = true),
            SlotTemplate("4:30 - 5:45 AM", SubjectId.MATH, 75),
            SlotTemplate("11:30 AM - 12:45 PM", SubjectId.CHEMISTRY, 75),
            SlotTemplate("1:00 - 2:15 PM", SubjectId.CIVICS, 75),
            SlotTemplate("2:30 - 3:45 PM", SubjectId.COMPUTING, 75)
        )
        "FRI" -> listOf(
            SlotTemplate("3:00 - 4:15 AM", SubjectId.MATH, 75, isEarly = true),
            SlotTemplate("4:30 - 5:45 AM", SubjectId.PHYSICS, 75),
            SlotTemplate("11:30 AM - 12:45 PM", SubjectId.ENGLISH, 75),
            SlotTemplate("1:00 - 2:15 PM", SubjectId.CIVICS, 75),
            SlotTemplate("2:30 - 3:45 PM", SubjectId.COMPUTING, 75)
        )
        "SAT" -> listOf(
            SlotTemplate("8:00 - 9:30 AM", SubjectId.MATH, 90),
            SlotTemplate("9:45 - 11:15 AM", SubjectId.PHYSICS, 90),
            SlotTemplate("12:00 - 1:15 PM", SubjectId.CHEMISTRY, 75),
            SlotTemplate("1:30 - 2:45 PM", SubjectId.COMPUTING, 75),
            SlotTemplate("3:00 - 4:00 PM", SubjectId.ENGLISH, 60)
        )
        else -> listOf(
            SlotTemplate("8:00 - 9:30 AM", SubjectId.MOCK, 90),
            SlotTemplate("9:45 - 11:15 AM", SubjectId.MOCK, 90),
            SlotTemplate("12:00 - 1:00 PM", SubjectId.MOCK, 60),
            SlotTemplate("1:15 - 2:15 PM", SubjectId.CIVICS, 60),
            SlotTemplate("2:30 - 3:30 PM", SubjectId.ENGLISH, 60)
        )
    }

    private fun targetsForDay(dayNumber: Int): List<Pair<SubjectId, String>> = when (dayNumber) {
        // Week 1 (Page 5)
        1 -> listOf(
            SubjectId.MATH to "Unit 1 concepts + examples",
            SubjectId.COMPUTING to "Units 1–2; solve 2–3 coding problems per unit",
            SubjectId.CIVICS to "Slides 1–24"
        )
        2 -> listOf(
            SubjectId.PHYSICS to "Pages 1–20 + practice",
            SubjectId.CHEMISTRY to "Unit 1 concepts",
            SubjectId.ENGLISH to "Parts of speech + exercises"
        )
        3 -> listOf(
            SubjectId.MATH to "Unit 1 problem-solving",
            SubjectId.PHYSICS to "Pages 21–40 + practice",
            SubjectId.COMPUTING to "Units 3–4; code and trace",
            SubjectId.CHEMISTRY to "Unit 1 practice",
            SubjectId.ENGLISH to "Tenses"
        )
        4 -> listOf(
            SubjectId.PHYSICS to "Pages 41–60 + practice",
            SubjectId.MATH to "Unit 2 concepts",
            SubjectId.CHEMISTRY to "Unit 2 concepts + exercises",
            SubjectId.CIVICS to "Slides 25–47",
            SubjectId.COMPUTING to "Unit 5 coding"
        )
        5 -> listOf(
            SubjectId.MATH to "Unit 2 problem-solving",
            SubjectId.PHYSICS to "Pages 61–80 + practice",
            SubjectId.ENGLISH to "Subject-verb agreement",
            SubjectId.CIVICS to "Slides 48–70",
            SubjectId.COMPUTING to "Unit 6 coding"
        )
        6 -> listOf(
            SubjectId.MATH to "Unit 3 first half",
            SubjectId.PHYSICS to "Pages 81–100 + practice",
            SubjectId.CHEMISTRY to "Unit 3 first half",
            SubjectId.COMPUTING to "Units 7–8; code and trace",
            SubjectId.ENGLISH to "Articles and determiners"
        )
        7 -> listOf(
            SubjectId.MOCK to "Mock: Math (Units 1–2) flexible practice",
            SubjectId.MOCK to "Mock: Computing (Units 1–8) flexible practice",
            SubjectId.MOCK to "Review mistakes & correct errors",
            SubjectId.CIVICS to "Slides 71–93 + recall",
            SubjectId.ENGLISH to "Prepositions + mixed quiz"
        )

        // Week 2 (Page 6)
        8 -> listOf(
            SubjectId.MATH to "Unit 3 second half + exercises",
            SubjectId.COMPUTING to "Units 9–10; code and trace",
            SubjectId.CIVICS to "Slides 94–117"
        )
        9 -> listOf(
            SubjectId.PHYSICS to "Pages 101–120 + practice",
            SubjectId.CHEMISTRY to "Unit 3 second half + exercises",
            SubjectId.ENGLISH to "Modal verbs"
        )
        10 -> listOf(
            SubjectId.MATH to "Unit 4 concepts",
            SubjectId.PHYSICS to "Pages 121–140 + practice",
            SubjectId.COMPUTING to "Units 11–12; code and trace",
            SubjectId.CHEMISTRY to "Unit 4 concepts + exercises",
            SubjectId.ENGLISH to "Active and passive voice"
        )
        11 -> listOf(
            SubjectId.PHYSICS to "Pages 141–160 + practice",
            SubjectId.MATH to "Unit 4 problem-solving",
            SubjectId.CHEMISTRY to "Unit 5 concepts + exercises",
            SubjectId.CIVICS to "Slides 118–140",
            SubjectId.COMPUTING to "Unit 13 coding"
        )
        12 -> listOf(
            SubjectId.MATH to "Unit 5 concepts",
            SubjectId.PHYSICS to "Pages 161–180 + practice",
            SubjectId.ENGLISH to "Reported speech",
            SubjectId.CIVICS to "Slides 141–163",
            SubjectId.COMPUTING to "Unit 14 coding"
        )
        13 -> listOf(
            SubjectId.MATH to "Unit 5 problem-solving",
            SubjectId.PHYSICS to "Pages 181–200 + practice",
            SubjectId.CHEMISTRY to "Units 4–5 mixed practice",
            SubjectId.COMPUTING to "Units 15–16; code and trace",
            SubjectId.ENGLISH to "Conditionals"
        )
        14 -> listOf(
            SubjectId.MOCK to "Mock: Physics (Pages 1–200) flexible practice",
            SubjectId.MOCK to "Mock: Chemistry (Units 1–5) flexible practice",
            SubjectId.MOCK to "Review mistakes & correct errors",
            SubjectId.CIVICS to "Slides 164–185 + recall",
            SubjectId.ENGLISH to "Clauses, conjunctions + mixed quiz"
        )

        // Week 3: Intensive Revision (Page 7)
        15 -> listOf(
            SubjectId.MATH to "Units 1–3 intensive; solve 8–12 mixed questions",
            SubjectId.COMPUTING to "Units 1–8 review; solve 3–5 coding problems",
            SubjectId.CIVICS to "Units 1–3; recall 15–20 key points"
        )
        16 -> listOf(
            SubjectId.PHYSICS to "Units 1–4 difficult pages; solve 6–10 problems",
            SubjectId.CHEMISTRY to "Units 1–3; solve 6–10 problems",
            SubjectId.ENGLISH to "Mixed grammar drills: 20–30 questions"
        )
        17 -> listOf(
            SubjectId.MATH to "Units 1–3 speed drills; 8–12 mixed questions",
            SubjectId.PHYSICS to "Units 4–7 difficult pages; 6–10 problems",
            SubjectId.COMPUTING to "Units 1–8 tracing; 3–5 coding problems",
            SubjectId.CHEMISTRY to "Units 1–3 calculations & reactions; 6–10 problems",
            SubjectId.ENGLISH to "Mixed grammar drills: 20–30 questions"
        )
        18 -> listOf(
            SubjectId.PHYSICS to "Units 1–7 mixed calculations; 6–10 problems",
            SubjectId.MATH to "Units 4–5; solve 8–12 mixed questions",
            SubjectId.CHEMISTRY to "Units 4–5; solve 6–10 problems",
            SubjectId.CIVICS to "Units 4–6; recall 15–20 key points",
            SubjectId.COMPUTING to "Units 9–12; 3–5 coding problems"
        )
        19 -> listOf(
            SubjectId.MATH to "Units 4–5 past exam Qs; 8–12 mixed questions",
            SubjectId.PHYSICS to "Units 1–7 past exam Qs; 6–10 problems",
            SubjectId.ENGLISH to "Mixed grammar drills: 20–30 questions",
            SubjectId.CIVICS to "Units 4–6; recall 15–20 key points",
            SubjectId.COMPUTING to "Units 13–16; 3–5 coding problems"
        )
        20 -> listOf(
            SubjectId.MATH to "Units 1–5 cumulative problem-solving without notes",
            SubjectId.PHYSICS to "Units 1–7 cumulative calculations without notes",
            SubjectId.CHEMISTRY to "Units 4–5 reactions & equations; 6–10 problems",
            SubjectId.COMPUTING to "Units 9–16 full trace & coding practice",
            SubjectId.ENGLISH to "Mixed grammar drills: 20–30 questions"
        )
        21 -> listOf(
            SubjectId.MOCK to "Rotating Practice: Math / Physics past exam set",
            SubjectId.MOCK to "Rotating Practice: Computing / Chemistry past exam set",
            SubjectId.MOCK to "Review mistakes & log recurring errors",
            SubjectId.CIVICS to "Units 1–6 rapid recall (15–20 key points)",
            SubjectId.ENGLISH to "Timed mixed grammar drill (20–30 questions)"
        )

        // Week 4: Timed Exams (Page 7 - Week 4 mock exam order)
        22 -> listOf(
            SubjectId.MATH to "Timed Mock Exam: Mathematics + redo missed questions",
            SubjectId.COMPUTING to "Timed Mock Exam: Computing coding/theory + debug",
            SubjectId.CIVICS to "Targeted revision: weak definitions & confusing concepts"
        )
        23 -> listOf(
            SubjectId.PHYSICS to "Timed Mock Exam: Physics + review formulas & errors",
            SubjectId.CHEMISTRY to "Timed Mock Exam: Chemistry + calculations & reactions",
            SubjectId.ENGLISH to "Targeted grammar error review"
        )
        24 -> listOf(
            SubjectId.MATH to "Redo missed mock questions & weak topics",
            SubjectId.PHYSICS to "Rework missed calculations & formula gaps",
            SubjectId.COMPUTING to "Debug & rewrite mock coding mistakes",
            SubjectId.CHEMISTRY to "Retest weak reactions & stoichiometry",
            SubjectId.ENGLISH to "Timed Mock Exam: English grammar + error review"
        )
        25 -> listOf(
            SubjectId.PHYSICS to "Targeted weak-topic drill",
            SubjectId.MATH to "Targeted weak-topic problem set",
            SubjectId.CHEMISTRY to "Targeted equation & calculation review",
            SubjectId.CIVICS to "Timed Mock Exam: Civics + definitions & concepts",
            SubjectId.COMPUTING to "Timed trace & complexity review"
        )
        26 -> listOf(
            SubjectId.MATH to "Second timed problem set on weak units",
            SubjectId.PHYSICS to "Formula & derivation speed test",
            SubjectId.ENGLISH to "Grammar trap & error log review",
            SubjectId.CIVICS to "Review missed Civics mock questions",
            SubjectId.COMPUTING to "Debug tricky algorithms & code traces"
        )
        27 -> listOf(
            SubjectId.MATH to "Full-syllabus mixed timed drill",
            SubjectId.PHYSICS to "Full-syllabus calculation timed drill",
            SubjectId.CHEMISTRY to "Full-syllabus mixed calculations & reactions",
            SubjectId.COMPUTING to "Full-syllabus coding & theory check",
            SubjectId.ENGLISH to "High-frequency grammar drill"
        )
        28 -> listOf(
            SubjectId.MOCK to "Sunday Retest: Weakest of Math / Physics",
            SubjectId.MOCK to "Sunday Retest: Weakest of Computing / Chemistry",
            SubjectId.MOCK to "Final mistake notebook consolidation",
            SubjectId.CIVICS to "Final Civics recall check",
            SubjectId.ENGLISH to "Final English error check"
        )

        // Days 29-30: Light final revision (Page 7)
        29 -> listOf(
            SubjectId.MATH to "Light revision: review formula sheets & mistake notebook (no new units)",
            SubjectId.COMPUTING to "Light revision: review syntax, key code patterns & error log",
            SubjectId.CIVICS to "Light revision: review definitions & key concepts; finish early & sleep"
        )
        else -> listOf(
            SubjectId.PHYSICS to "Light revision: review formula sheets & key concepts (no new units)",
            SubjectId.CHEMISTRY to "Light revision: review reactions, constants & mistake notebook",
            SubjectId.ENGLISH to "Light revision: review grammar errors & rules; finish early & sleep"
        )
    }

    fun buildStudyBlocks(): List<StudyBlockEntity> {
        val result = mutableListOf<StudyBlockEntity>()
        for (meta in dayMetadataList) {
            val slots = slotsForWeekday(meta.dayOfWeekShort)
            val targets = targetsForDay(meta.dayNumber)
            slots.forEachIndexed { index, slot ->
                val targetPair = targets.getOrNull(index)
                val subject = targetPair?.first ?: slot.subject
                val desc = targetPair?.second ?: "Focused study block"
                result.add(
                    StudyBlockEntity(
                        id = "d%02d_b%d".format(meta.dayNumber, index),
                        dayNumber = meta.dayNumber,
                        orderIndex = index,
                        timeRange = slot.timeRange,
                        subjectId = subject.name,
                        targetDescription = desc,
                        plannedMinutes = slot.minutes,
                        loggedMinutes = 0,
                        isCompleted = false,
                        isEarlyMorning = slot.isEarly,
                        notes = ""
                    )
                )
            }
        }
        return result
    }

    fun buildDailyHabits(): List<DailyHabitEntity> {
        val result = mutableListOf<DailyHabitEntity>()
        for (day in 1..30) {
            dailyHabitTitles.forEachIndexed { idx, title ->
                result.add(
                    DailyHabitEntity(
                        id = "d%02d_h%d".format(day, idx),
                        dayNumber = day,
                        habitIndex = idx,
                        title = title,
                        isCompleted = false
                    )
                )
            }
        }
        return result
    }

    fun buildSyllabusItems(): List<SyllabusItemEntity> {
        val items = mutableListOf<SyllabusItemEntity>()

        // Mathematics: 5 units
        val mathUnits = listOf(
            "Unit 1" to "Concepts, examples & problem-solving (Week 1)",
            "Unit 2" to "Concepts & problem-solving (Week 1)",
            "Unit 3" to "First & second half + exercises (Weeks 1–2)",
            "Unit 4" to "Concepts & problem-solving (Week 2)",
            "Unit 5" to "Concepts & problem-solving (Week 2)"
        )
        mathUnits.forEachIndexed { i, (t, sub) ->
            items.add(SyllabusItemEntity("MATH_u${i + 1}", SubjectId.MATH.name, i, t, sub))
        }

        // Physics: 7 units / 200 pages
        for (i in 1..7) {
            items.add(
                SyllabusItemEntity(
                    id = "PHYSICS_u$i",
                    subjectId = SubjectId.PHYSICS.name,
                    orderIndex = i - 1,
                    title = "Unit $i",
                    subtitle = "Core concepts, formulas & calculation practice"
                )
            )
        }

        // Computing: 16 units
        for (i in 1..16) {
            val weekHint = if (i <= 8) "Week 1 target • coding & tracing" else "Week 2 target • coding & tracing"
            items.add(
                SyllabusItemEntity(
                    id = "COMPUTING_u$i",
                    subjectId = SubjectId.COMPUTING.name,
                    orderIndex = i - 1,
                    title = "Unit $i",
                    subtitle = weekHint
                )
            )
        }

        // Chemistry: 5 units
        val chemUnits = listOf(
            "Unit 1" to "Concepts & practice (Week 1)",
            "Unit 2" to "Concepts + exercises (Week 1)",
            "Unit 3" to "First & second half + exercises (Weeks 1–2)",
            "Unit 4" to "Concepts + mixed practice (Week 2)",
            "Unit 5" to "Concepts + mixed practice (Week 2)"
        )
        chemUnits.forEachIndexed { i, (t, sub) ->
            items.add(SyllabusItemEntity("CHEMISTRY_u${i + 1}", SubjectId.CHEMISTRY.name, i, t, sub))
        }

        // Civics: 6 units / 185 slides
        for (i in 1..6) {
            items.add(
                SyllabusItemEntity(
                    id = "CIVICS_u$i",
                    subjectId = SubjectId.CIVICS.name,
                    orderIndex = i - 1,
                    title = "Unit $i",
                    subtitle = "Reading, key points & active recall"
                )
            )
        }

        // English: All assigned grammar topics (10 topics from Weeks 1 & 2)
        val englishTopics = listOf(
            "Parts of speech + exercises" to "Week 1 (Tue 08 Dec)",
            "Tenses" to "Week 1 (Wed 09 Dec)",
            "Subject-verb agreement" to "Week 1 (Fri 11 Dec)",
            "Articles and determiners" to "Week 1 (Sat 12 Dec)",
            "Prepositions + mixed quiz" to "Week 1 (Sun 13 Dec)",
            "Modal verbs" to "Week 2 (Tue 15 Dec)",
            "Active and passive voice" to "Week 2 (Wed 16 Dec)",
            "Reported speech" to "Week 2 (Fri 18 Dec)",
            "Conditionals" to "Week 2 (Sat 19 Dec)",
            "Clauses, conjunctions + mixed quiz" to "Week 2 (Sun 20 Dec)"
        )
        englishTopics.forEachIndexed { i, (t, sub) ->
            items.add(SyllabusItemEntity("ENGLISH_t${i + 1}", SubjectId.ENGLISH.name, i, t, sub))
        }

        return items
    }

    fun buildSubjectMetrics(): List<SubjectMetricEntity> = listOf(
        SubjectMetricEntity(SubjectId.MATH.name, progressCount = 0, progressTotal = 5, progressUnitLabel = "units"),
        SubjectMetricEntity(SubjectId.PHYSICS.name, progressCount = 0, progressTotal = 200, progressUnitLabel = "pages"),
        SubjectMetricEntity(SubjectId.COMPUTING.name, progressCount = 0, progressTotal = 16, progressUnitLabel = "units"),
        SubjectMetricEntity(SubjectId.CHEMISTRY.name, progressCount = 0, progressTotal = 5, progressUnitLabel = "units"),
        SubjectMetricEntity(SubjectId.CIVICS.name, progressCount = 0, progressTotal = 185, progressUnitLabel = "slides"),
        SubjectMetricEntity(SubjectId.ENGLISH.name, progressCount = 0, progressTotal = 10, progressUnitLabel = "topics")
    )

    fun buildWeeklyReviews(): List<WeeklyReviewEntity> = listOf(
        WeeklyReviewEntity(weekNumber = 1, targetPercent = 65),
        WeeklyReviewEntity(weekNumber = 2, targetPercent = 75),
        WeeklyReviewEntity(weekNumber = 3, targetPercent = 85),
        WeeklyReviewEntity(weekNumber = 4, targetPercent = 90)
    )
}
