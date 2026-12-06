package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.DailyHabitEntity
import com.example.data.local.StudyBlockEntity
import com.example.data.local.StudyPlanSeed
import com.example.ui.StudyUiState
import com.example.ui.components.PrepWindowBanner
import com.example.ui.components.StudyBlockCard
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberBgDark
import com.example.ui.theme.WarningAmberBgLight

@Composable
fun TodayScreen(
    state: StudyUiState,
    onSelectDay: (Int) -> Unit,
    onToggleBlock: (StudyBlockEntity) -> Unit,
    onStartFocus: (StudyBlockEntity) -> Unit,
    onSaveBlockNote: (String, String) -> Unit,
    onToggleHabit: (DailyHabitEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val dayStripState = rememberLazyListState()

    LaunchedEffect(state.selectedDayNumber) {
        dayStripState.animateScrollToItem((state.selectedDayNumber - 2).coerceAtLeast(0))
    }

    val completedBlocksCount = state.selectedDayBlocks.count { it.isCompleted }
    val totalBlocksCount = state.selectedDayBlocks.size
    val dayProgress = if (totalBlocksCount == 0) 0f else completedBlocksCount.toFloat() / totalBlocksCount.toFloat()
    val loggedMinutesToday = state.selectedDayBlocks.sumOf { it.loggedMinutes }
    val plannedMinutesToday = state.selectedDayBlocks.sumOf { it.plannedMinutes }
    val completedHabitsCount = state.selectedDayHabits.count { it.isCompleted }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            PrepWindowBanner(
                title = "Day ${state.selectedDayNumber} • ${state.selectedDayMeta.fullDateLabel}",
                subtitle = "Phase 0${state.currentPhase.number}: ${state.currentPhase.title} (${state.currentPhase.ratioLabel})",
                badgeText = "Week ${state.selectedDayMeta.weekNumber.coerceAtMost(4)} • EAT"
            )
        }

        // Day navigation + horizontal 30-day pill strip
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { onSelectDay(state.selectedDayNumber - 1) },
                        enabled = state.selectedDayNumber > 1,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("prev_day_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Previous day"
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${state.selectedDayMeta.dayOfWeekFull} • Target ${state.selectedDayMeta.plannedHoursLabel}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${completedBlocksCount}/${totalBlocksCount} blocks • ${formatMinutes(loggedMinutesToday)} / ${formatMinutes(plannedMinutesToday)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    IconButton(
                        onClick = { onSelectDay(state.selectedDayNumber + 1) },
                        enabled = state.selectedDayNumber < 30,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("next_day_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Next day"
                        )
                    }
                }

                LinearProgressIndicator(
                    progress = { dayProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = if (dayProgress >= 1f) SuccessGreen else TealPrimary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )

                LazyRow(
                    state = dayStripState,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(StudyPlanSeed.dayMetadataList, key = { it.dayNumber }) { meta ->
                        val isSelected = meta.dayNumber == state.selectedDayNumber
                        val fraction = state.dayCompletionFractions[meta.dayNumber] ?: 0f
                        val isDayDone = fraction >= 1f
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSelectDay(meta.dayNumber) }
                                .testTag("day_chip_${meta.dayNumber}")
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = when {
                                        isSelected -> MaterialTheme.colorScheme.secondary
                                        isDayDone -> SuccessGreen.copy(alpha = 0.6f)
                                        else -> MaterialTheme.colorScheme.outlineVariant
                                    },
                                    shape = RoundedCornerShape(14.dp)
                                ),
                            color = when {
                                isSelected -> MaterialTheme.colorScheme.secondaryContainer
                                isDayDone -> SuccessGreen.copy(alpha = 0.12f)
                                else -> MaterialTheme.colorScheme.surface
                            },
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = meta.dayOfWeekShort,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                                Text(
                                    text = "D${meta.dayNumber}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                                Text(
                                    text = meta.dateLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // Contextual Sleep / Recovery Notice from PDF Pages 2-3
        if (state.selectedDayMeta.dayOfWeekShort in setOf("THU", "FRI")) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isDark) WarningAmberBgDark else WarningAmberBgLight
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.NotificationsActive,
                            contentDescription = null,
                            tint = WarningAmber
                        )
                        Text(
                            text = stringResource(R.string.early_sleep_warning),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isDark) MaterialTheme.colorScheme.onSurface else WarningAmber
                        )
                    }
                }
            }
        } else if (state.selectedDayMeta.dayOfWeekShort in setOf("SAT", "SUN")) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bedtime,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = stringResource(R.string.weekend_recovery_note),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }

        // Weekly goal summary pill
        item {
            val goalKey = if (state.selectedDayNumber >= 29) 5 else state.selectedDayMeta.weekNumber
            val goalText = StudyPlanSeed.weeklyGoals[goalKey].orEmpty()
            if (goalText.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (goalKey == 5) "FINAL REVISION FOCUS" else "WEEK $goalKey GOAL",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = goalText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Scheduled Study Blocks",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(state.selectedDayBlocks, key = { it.id }) { block ->
            StudyBlockCard(
                block = block,
                onToggleDone = { onToggleBlock(block) },
                onStartFocus = { onStartFocus(block) },
                onSaveNote = { note -> onSaveBlockNote(block.id, note) }
            )
        }

        // Daily Productivity Checklist (08 on Page 8)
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
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "08 Daily Productivity Checklist",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Day ${state.selectedDayNumber} habits",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text(
                                text = "$completedHabitsCount / ${state.selectedDayHabits.size}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    state.selectedDayHabits.forEach { habit ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onToggleHabit(habit) }
                                .minimumInteractiveComponentSize()
                                .padding(horizontal = 4.dp, vertical = 6.dp)
                                .testTag("habit_${habit.id}"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = if (habit.isCompleted) {
                                    Icons.Filled.CheckBox
                                } else {
                                    Icons.Filled.CheckBoxOutlineBlank
                                },
                                contentDescription = if (habit.isCompleted) "Completed" else "Not completed",
                                tint = if (habit.isCompleted) TealPrimary else MaterialTheme.colorScheme.outline
                            )
                            Text(
                                text = habit.title,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    textDecoration = if (habit.isCompleted) {
                                        TextDecoration.LineThrough
                                    } else {
                                        TextDecoration.None
                                    }
                                ),
                                color = if (habit.isCompleted) {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun formatMinutes(minutes: Int): String {
    val hrs = minutes / 60
    val mins = minutes % 60
    return when {
        hrs == 0 -> "${mins}m"
        mins == 0 -> "${hrs}h"
        else -> "${hrs}h ${mins}m"
    }
}
