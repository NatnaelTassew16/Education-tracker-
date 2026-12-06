package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.DailyHabitEntity
import com.example.data.local.StudyBlockEntity
import com.example.data.local.StudyPlanSeed
import com.example.data.local.SubjectMetricEntity
import com.example.data.local.SyllabusItemEntity
import com.example.data.local.WeeklyReviewEntity
import com.example.data.repository.StudyRepository
import com.example.model.CycleStage
import com.example.model.DayMetadata
import com.example.model.RoadmapPhase
import com.example.model.SubjectId
import java.util.Calendar
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CycleTimerState(
    val activeBlockId: String? = null,
    val subject: SubjectId = SubjectId.MATH,
    val sessionLabel: String = "Unit 1 concepts + examples",
    val currentStage: CycleStage = CycleStage.RECALL,
    val remainingSecondsInStage: Int = CycleStage.RECALL.minutes * 60,
    val isRunning: Boolean = false,
    val totalElapsedSeconds: Int = 0,
    val isCompleted: Boolean = false
) {
    val totalStageSeconds: Int get() = currentStage.minutes * 60
    val totalCycleMinutes: Int get() = 75
    val stageProgress: Float
        get() = if (totalStageSeconds == 0) 0f
        else 1f - (remainingSecondsInStage.toFloat() / totalStageSeconds.toFloat())
}

data class SubjectProgressSummary(
    val subject: SubjectId,
    val totalPlannedMinutes: Int,
    val totalLoggedMinutes: Int,
    val weekPlannedMinutes: Int,
    val weekLoggedMinutes: Int,
    val completedBlocks: Int,
    val totalBlocks: Int,
    val latestMockScore: Int?
) {
    val isBelow70: Boolean get() = latestMockScore != null && latestMockScore < 70
}

data class StudyUiState(
    val isLoading: Boolean = true,
    val selectedDayNumber: Int = 1,
    val selectedDayMeta: DayMetadata = StudyPlanSeed.metadataForDay(1),
    val currentPhase: RoadmapPhase = StudyPlanSeed.phaseForDay(1),
    val allBlocks: List<StudyBlockEntity> = emptyList(),
    val selectedDayBlocks: List<StudyBlockEntity> = emptyList(),
    val selectedDayHabits: List<DailyHabitEntity> = emptyList(),
    val dayCompletionFractions: Map<Int, Float> = emptyMap(),
    val syllabusItemsBySubject: Map<SubjectId, List<SyllabusItemEntity>> = emptyMap(),
    val subjectMetrics: Map<SubjectId, SubjectMetricEntity> = emptyMap(),
    val weeklyReviews: List<WeeklyReviewEntity> = emptyList(),
    val subjectSummaries: List<SubjectProgressSummary> = emptyList(),
    val totalLoggedMinutes: Int = 0,
    val currentWeekLoggedMinutes: Int = 0,
    val completedDaysCount: Int = 0,
    val totalCompletedBlocks: Int = 0,
    val totalBlocksCount: Int = 0,
    val timerState: CycleTimerState = CycleTimerState()
)

class StudyViewModel(private val repository: StudyRepository) : ViewModel() {

    private val selectedDay = MutableStateFlow(computeInitialStudyDay())
    private val timerState = MutableStateFlow(CycleTimerState())
    private var timerJob: Job? = null

    private data class CoreFlows(
        val blocks: List<StudyBlockEntity>,
        val habits: List<DailyHabitEntity>,
        val syllabus: List<SyllabusItemEntity>,
        val metrics: List<SubjectMetricEntity>,
        val reviews: List<WeeklyReviewEntity>
    )

    private val coreDataFlow = combine(
        repository.allBlocks,
        repository.allHabits,
        repository.allSyllabusItems,
        repository.allSubjectMetrics,
        repository.weeklyReviews
    ) { blocks, habits, syllabus, metrics, reviews ->
        CoreFlows(blocks, habits, syllabus, metrics, reviews)
    }

    val uiState: StateFlow<StudyUiState> = combine(
        coreDataFlow,
        selectedDay,
        timerState
    ) { data, dayNum, timer ->
        val dayMeta = StudyPlanSeed.metadataForDay(dayNum)
        val phase = StudyPlanSeed.phaseForDay(dayNum)
        val dayBlocks = data.blocks.filter { it.dayNumber == dayNum }
        val dayHabits = data.habits.filter { it.dayNumber == dayNum }

        val blocksByDay = data.blocks.groupBy { it.dayNumber }
        val dayFractions = (1..30).associateWith { d ->
            val list = blocksByDay[d].orEmpty()
            if (list.isEmpty()) 0f
            else list.count { it.isCompleted }.toFloat() / list.size.toFloat()
        }
        val completedDays = (1..30).count { d ->
            val list = blocksByDay[d].orEmpty()
            list.isNotEmpty() && list.all { it.isCompleted }
        }

        val syllabusGrouped = data.syllabus.groupBy { item ->
            SubjectId.entries.firstOrNull { it.name == item.subjectId } ?: SubjectId.MATH
        }
        val metricsMap = data.metrics.associateBy { metric ->
            SubjectId.entries.firstOrNull { it.name == metric.subjectId } ?: SubjectId.MATH
        }

        val activeWeekNum = dayMeta.weekNumber.coerceAtMost(4)
        val weekStartDay = (activeWeekNum - 1) * 7 + 1
        val weekEndDay = activeWeekNum * 7

        val summaries = SubjectId.entries.map { subject ->
            val subBlocks = data.blocks.filter { it.subjectId == subject.name }
            val weekBlocks = subBlocks.filter { it.dayNumber in weekStartDay..weekEndDay }
            SubjectProgressSummary(
                subject = subject,
                totalPlannedMinutes = subBlocks.sumOf { it.plannedMinutes },
                totalLoggedMinutes = subBlocks.sumOf { it.loggedMinutes },
                weekPlannedMinutes = weekBlocks.sumOf { it.plannedMinutes },
                weekLoggedMinutes = weekBlocks.sumOf { it.loggedMinutes },
                completedBlocks = subBlocks.count { it.isCompleted },
                totalBlocks = subBlocks.size,
                latestMockScore = metricsMap[subject]?.latestMockScore
            )
        }

        val currentWeekLogged = data.blocks
            .filter { it.dayNumber in weekStartDay..weekEndDay }
            .sumOf { it.loggedMinutes }

        StudyUiState(
            isLoading = data.blocks.isEmpty(),
            selectedDayNumber = dayNum,
            selectedDayMeta = dayMeta,
            currentPhase = phase,
            allBlocks = data.blocks,
            selectedDayBlocks = dayBlocks,
            selectedDayHabits = dayHabits,
            dayCompletionFractions = dayFractions,
            syllabusItemsBySubject = syllabusGrouped,
            subjectMetrics = metricsMap,
            weeklyReviews = data.reviews,
            subjectSummaries = summaries,
            totalLoggedMinutes = data.blocks.sumOf { it.loggedMinutes },
            currentWeekLoggedMinutes = currentWeekLogged,
            completedDaysCount = completedDays,
            totalCompletedBlocks = data.blocks.count { it.isCompleted },
            totalBlocksCount = data.blocks.size,
            timerState = timer
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StudyUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun selectDay(dayNumber: Int) {
        selectedDay.value = dayNumber.coerceIn(1, 30)
    }

    fun toggleBlockCompletion(block: StudyBlockEntity) {
        viewModelScope.launch {
            repository.toggleBlockCompletion(block)
        }
    }

    fun updateBlockNotes(blockId: String, notes: String) {
        viewModelScope.launch {
            repository.updateBlockNotes(blockId, notes)
        }
    }

    fun toggleHabit(habit: DailyHabitEntity) {
        viewModelScope.launch {
            repository.toggleHabit(habit)
        }
    }

    fun toggleSyllabusItem(item: SyllabusItemEntity) {
        viewModelScope.launch {
            repository.toggleSyllabusItem(item)
        }
    }

    fun updateSubjectProgressCount(subject: SubjectId, count: Int) {
        viewModelScope.launch {
            repository.updateSubjectProgressCount(subject.name, count.coerceAtLeast(0))
        }
    }

    fun updateSubjectMockScore(subject: SubjectId, score: Int?) {
        viewModelScope.launch {
            repository.updateSubjectMockScore(subject.name, score?.coerceIn(0, 100))
        }
    }

    fun saveWeeklyReview(review: WeeklyReviewEntity) {
        viewModelScope.launch {
            repository.saveWeeklyReview(review)
        }
    }

    // --- 75-Minute Productive Study Cycle Timer ---

    fun startCycleForBlock(block: StudyBlockEntity) {
        timerJob?.cancel()
        val subj = SubjectId.entries.firstOrNull { it.name == block.subjectId } ?: SubjectId.MATH
        timerState.value = CycleTimerState(
            activeBlockId = block.id,
            subject = subj,
            sessionLabel = block.targetDescription,
            currentStage = CycleStage.RECALL,
            remainingSecondsInStage = CycleStage.RECALL.minutes * 60,
            isRunning = true,
            totalElapsedSeconds = 0,
            isCompleted = false
        )
        launchTicker()
    }

    fun selectTimerSubject(subject: SubjectId) {
        timerJob?.cancel()
        timerState.value = CycleTimerState(
            activeBlockId = null,
            subject = subject,
            sessionLabel = subject.studyMethod,
            currentStage = CycleStage.RECALL,
            remainingSecondsInStage = CycleStage.RECALL.minutes * 60,
            isRunning = false,
            totalElapsedSeconds = 0,
            isCompleted = false
        )
    }

    fun toggleTimerRunning() {
        val current = timerState.value
        if (current.isCompleted) {
            resetTimer()
            return
        }
        if (current.isRunning) {
            timerJob?.cancel()
            timerState.update { it.copy(isRunning = false) }
        } else {
            timerState.update { it.copy(isRunning = true) }
            launchTicker()
        }
    }

    fun jumpToStage(stage: CycleStage) {
        timerState.update {
            it.copy(
                currentStage = stage,
                remainingSecondsInStage = stage.minutes * 60,
                isCompleted = false
            )
        }
    }

    fun skipToNextStage() {
        val stages = CycleStage.entries
        val current = timerState.value
        val nextIndex = stages.indexOf(current.currentStage) + 1
        if (nextIndex < stages.size) {
            val nextStage = stages[nextIndex]
            timerState.update {
                it.copy(
                    currentStage = nextStage,
                    remainingSecondsInStage = nextStage.minutes * 60,
                    isCompleted = false
                )
            }
        } else {
            timerJob?.cancel()
            timerState.update {
                it.copy(
                    remainingSecondsInStage = 0,
                    isRunning = false,
                    isCompleted = true
                )
            }
        }
    }

    fun resetTimer() {
        timerJob?.cancel()
        val current = timerState.value
        timerState.value = current.copy(
            currentStage = CycleStage.RECALL,
            remainingSecondsInStage = CycleStage.RECALL.minutes * 60,
            isRunning = false,
            totalElapsedSeconds = 0,
            isCompleted = false
        )
    }

    fun finishAndLogTimerSession() {
        val current = timerState.value
        val blockId = current.activeBlockId
        val elapsedMinutes = (current.totalElapsedSeconds / 60).coerceAtLeast(1)
        if (blockId != null) {
            val block = uiState.value.allBlocks.firstOrNull { it.id == blockId }
            if (block != null) {
                viewModelScope.launch {
                    repository.completeBlockFromTimer(block, elapsedMinutes)
                }
            }
        }
        timerJob?.cancel()
        timerState.update {
            it.copy(
                isRunning = false,
                isCompleted = true,
                remainingSecondsInStage = 0
            )
        }
    }

    private fun launchTicker() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1_000L)
                val current = timerState.value
                if (!current.isRunning || current.isCompleted) break
                if (current.remainingSecondsInStage > 1) {
                    timerState.update {
                        it.copy(
                            remainingSecondsInStage = it.remainingSecondsInStage - 1,
                            totalElapsedSeconds = it.totalElapsedSeconds + 1
                        )
                    }
                } else {
                    // Advance to next stage automatically
                    val stages = CycleStage.entries
                    val nextIndex = stages.indexOf(current.currentStage) + 1
                    if (nextIndex < stages.size) {
                        val nextStage = stages[nextIndex]
                        timerState.update {
                            it.copy(
                                currentStage = nextStage,
                                remainingSecondsInStage = nextStage.minutes * 60,
                                totalElapsedSeconds = it.totalElapsedSeconds + 1
                            )
                        }
                    } else {
                        timerState.update {
                            it.copy(
                                remainingSecondsInStage = 0,
                                isRunning = false,
                                isCompleted = true,
                                totalElapsedSeconds = it.totalElapsedSeconds + 1
                            )
                        }
                        val blockId = current.activeBlockId
                        if (blockId != null) {
                            val block = uiState.value.allBlocks.firstOrNull { it.id == blockId }
                            if (block != null) {
                                repository.completeBlockFromTimer(block, 75)
                            }
                        }
                        break
                    }
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }

    companion object {
        fun computeInitialStudyDay(): Int {
            val start = Calendar.getInstance().apply {
                set(2026, Calendar.DECEMBER, 7, 0, 0, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val now = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val diffDays = ((now.timeInMillis - start.timeInMillis) / (24L * 60 * 60 * 1000)).toInt() + 1
            return diffDays.coerceIn(1, 30)
        }

        fun factory(repository: StudyRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return StudyViewModel(repository) as T
                }
            }
    }
}
