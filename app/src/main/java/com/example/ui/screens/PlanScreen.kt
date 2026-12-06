package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.local.StudyPlanSeed
import com.example.data.local.SyllabusItemEntity
import com.example.model.SubjectId
import com.example.ui.StudyUiState
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealPrimary
import kotlin.math.roundToInt

private enum class PlanSection(val label: String) {
    CALENDAR("30-Day Grid"),
    SYLLABUS("Syllabus"),
    ROADMAP("Roadmap")
}

@Composable
fun PlanScreen(
    state: StudyUiState,
    onOpenDayInToday: (Int) -> Unit,
    onToggleSyllabusItem: (SyllabusItemEntity) -> Unit,
    onUpdateSubjectCounter: (SubjectId, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSection by remember { mutableIntStateOf(0) }
    val sections = PlanSection.entries

    Column(modifier = modifier.fillMaxSize()) {
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            sections.forEachIndexed { index, section ->
                SegmentedButton(
                    selected = selectedSection == index,
                    onClick = { selectedSection = index },
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = sections.size),
                    modifier = Modifier.testTag("plan_tab_${section.name.lowercase()}")
                ) {
                    Text(section.label, maxLines = 1)
                }
            }
        }

        when (sections[selectedSection]) {
            PlanSection.CALENDAR -> CalendarGridSection(
                state = state,
                onOpenDay = onOpenDayInToday
            )
            PlanSection.SYLLABUS -> SyllabusSection(
                state = state,
                onToggleItem = onToggleSyllabusItem,
                onUpdateCounter = onUpdateSubjectCounter
            )
            PlanSection.ROADMAP -> RoadmapSection(
                currentDayNumber = state.selectedDayNumber
            )
        }
    }
}

@Composable
private fun CalendarGridSection(
    state: StudyUiState,
    onOpenDay: (Int) -> Unit
) {
    val weekdays = listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN")
    val rows = StudyPlanSeed.dayMetadataList.chunked(7)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "07 Make Every Day Count",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "${state.completedDaysCount} of 30 days completed • Tap any day to inspect or update its blocks.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                weekdays.forEach { day ->
                    Text(
                        text = day,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        items(rows) { weekRow ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                for (col in 0 until 7) {
                    val meta = weekRow.getOrNull(col)
                    if (meta == null) {
                        Spacer(modifier = Modifier.weight(1f))
                    } else {
                        val fraction = state.dayCompletionFractions[meta.dayNumber] ?: 0f
                        val isComplete = fraction >= 1f
                        val isPartial = fraction > 0f && fraction < 1f
                        val isSelected = meta.dayNumber == state.selectedDayNumber

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(74.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onOpenDay(meta.dayNumber) }
                                .testTag("calendar_day_${meta.dayNumber}")
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = when {
                                        isSelected -> MaterialTheme.colorScheme.secondary
                                        isComplete -> SuccessGreen
                                        isPartial -> TealPrimary.copy(alpha = 0.6f)
                                        else -> MaterialTheme.colorScheme.outlineVariant
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            color = when {
                                isComplete -> SuccessGreen.copy(alpha = 0.14f)
                                isPartial -> TealPrimary.copy(alpha = 0.08f)
                                else -> MaterialTheme.colorScheme.surface
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(6.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.Start
                            ) {
                                Text(
                                    text = "${meta.dayNumber}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isComplete) SuccessGreen else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = meta.dateLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(4.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(MaterialTheme.colorScheme.surfaceVariant)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(fraction.coerceIn(0f, 1f))
                                            .height(4.dp)
                                            .background(if (isComplete) SuccessGreen else TealPrimary)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SyllabusSection(
    state: StudyUiState,
    onToggleItem: (SyllabusItemEntity) -> Unit,
    onUpdateCounter: (SubjectId, Int) -> Unit
) {
    val isDark = isSystemInDarkTheme()
    var expandedSubject by remember { mutableStateOf<SubjectId?>(SubjectId.MATH) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Syllabus Completion Checklist",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "Track units, pages (Physics: 200), slides (Civics: 185), and grammar topics.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        items(SubjectId.coreSubjects, key = { it.name }) { subject ->
            val itemsForSubject = state.syllabusItemsBySubject[subject].orEmpty()
            val metric = state.subjectMetrics[subject]
            val completedCount = itemsForSubject.count { it.isCompleted }
            val totalCount = itemsForSubject.size
            val progress = if (totalCount == 0) 0f else completedCount.toFloat() / totalCount.toFloat()
            val accent = subject.accentColor(isDark)
            val isExpanded = expandedSubject == subject

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("syllabus_card_${subject.name}"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { expandedSubject = if (isExpanded) null else subject }
                            .minimumInteractiveComponentSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(accent)
                            )
                            Column {
                                Text(
                                    text = subject.displayName,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = accent
                                )
                                val extra = if (subject == SubjectId.PHYSICS && metric != null) {
                                    " • ${metric.progressCount}/${metric.progressTotal} pages"
                                } else if (subject == SubjectId.CIVICS && metric != null) {
                                    " • ${metric.progressCount}/${metric.progressTotal} slides"
                                } else ""
                                Text(
                                    text = "$completedCount/$totalCount ${if (subject == SubjectId.ENGLISH) "topics" else "units"}$extra",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Icon(
                            imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = if (isExpanded) "Collapse" else "Expand"
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = accent,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = StrokeCap.Round
                    )

                    // Granular Page/Slide counter for Physics (200 pages) and Civics (185 slides)
                    if ((subject == SubjectId.PHYSICS || subject == SubjectId.CIVICS) && metric != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = accent.copy(alpha = 0.08f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${metric.progressUnitLabel.replaceFirstChar { it.uppercase() }} covered: ${metric.progressCount} / ${metric.progressTotal}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = accent
                                    )
                                    Row {
                                        IconButton(
                                            onClick = {
                                                onUpdateCounter(subject, (metric.progressCount - 5).coerceAtLeast(0))
                                            },
                                            modifier = Modifier
                                                .size(36.dp)
                                                .testTag("dec_${subject.name}")
                                        ) {
                                            Icon(Icons.Filled.Remove, contentDescription = "Decrease by 5", tint = accent)
                                        }
                                        IconButton(
                                            onClick = {
                                                onUpdateCounter(subject, (metric.progressCount + 5).coerceAtMost(metric.progressTotal))
                                            },
                                            modifier = Modifier
                                                .size(36.dp)
                                                .testTag("inc_${subject.name}")
                                        ) {
                                            Icon(Icons.Filled.Add, contentDescription = "Increase by 5", tint = accent)
                                        }
                                    }
                                }
                                Slider(
                                    value = metric.progressCount.toFloat(),
                                    onValueChange = { onUpdateCounter(subject, it.roundToInt()) },
                                    valueRange = 0f..metric.progressTotal.toFloat(),
                                    colors = SliderDefaults.colors(
                                        thumbColor = accent,
                                        activeTrackColor = accent
                                    )
                                )
                            }
                        }
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            itemsForSubject.forEach { item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { onToggleItem(item) }
                                        .minimumInteractiveComponentSize()
                                        .padding(horizontal = 4.dp, vertical = 6.dp)
                                        .testTag("syllabus_item_${item.id}"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (item.isCompleted) {
                                            Icons.Filled.CheckCircle
                                        } else {
                                            Icons.Outlined.RadioButtonUnchecked
                                        },
                                        contentDescription = null,
                                        tint = if (item.isCompleted) accent else MaterialTheme.colorScheme.outline
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                textDecoration = if (item.isCompleted) {
                                                    TextDecoration.LineThrough
                                                } else {
                                                    TextDecoration.None
                                                }
                                            ),
                                            fontWeight = FontWeight.Medium
                                        )
                                        Text(
                                            text = item.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RoadmapSection(currentDayNumber: Int) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "03 Four Weeks + Final Two Days",
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(StudyPlanSeed.roadmapPhases, key = { it.number }) { phase ->
            val isActive = currentDayNumber in phase.startDay..phase.endDay
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isActive) {
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ),
                border = androidx.compose.foundation.BorderStroke(
                    width = if (isActive) 1.5.dp else 1.dp,
                    color = if (isActive) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = NavyDeep,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "0${phase.number}",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "${phase.dateRange} • ${phase.dayRange}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = phase.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = phase.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = phase.ratioLabel,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "04 Study Method by Subject",
                        style = MaterialTheme.typography.titleMedium
                    )
                    SubjectId.coreSubjects.forEach { subj ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = subj.displayName,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = subj.accentColor(isSystemInDarkTheme())
                            )
                            Text(
                                text = subj.studyMethod,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
