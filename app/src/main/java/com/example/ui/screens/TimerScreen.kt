package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CycleStage
import com.example.model.SubjectId
import com.example.ui.StudyUiState
import com.example.ui.theme.SubjectChemistryLight
import com.example.ui.theme.SubjectComputingLight
import com.example.ui.theme.SubjectMathLight
import com.example.ui.theme.SubjectMockLight
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TimerScreen(
    state: StudyUiState,
    onSelectSubject: (SubjectId) -> Unit,
    onToggleRun: () -> Unit,
    onSkipStage: () -> Unit,
    onJumpToStage: (CycleStage) -> Unit,
    onReset: () -> Unit,
    onCompleteAndLog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val timer = state.timerState
    val stageColor = stageColor(timer.currentStage)
    val subjectColor = timer.subject.accentColor(isDark)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "06 The 75-Minute Study Cycle",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "10m Recall • 20m Revise • 35m Practice • 10m Correct",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Subject quick selector if not locked or switching topic
        item {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                SubjectId.entries.forEach { subj ->
                    val selected = subj == timer.subject
                    val accent = subj.accentColor(isDark)
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectSubject(subj) },
                        label = { Text(subj.shortName) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accent.copy(alpha = 0.16f),
                            selectedLabelColor = accent
                        ),
                        modifier = Modifier.testTag("timer_subject_${subj.name}")
                    )
                }
            }
        }

        // 4-Stage Visual Proportional Bar matching Page 3 of the PDF
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    CycleStage.entries.forEach { stage ->
                        val active = stage == timer.currentStage && !timer.isCompleted
                        val c = stageColor(stage)
                        Box(
                            modifier = Modifier
                                .weight(stage.minutes.toFloat())
                                .fillMaxSize()
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (active) c else c.copy(alpha = 0.35f))
                                .clickable { onJumpToStage(stage) }
                                .testTag("stage_bar_${stage.name}"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${stage.minutes}m",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CycleStage.entries.forEach { stage ->
                        Text(
                            text = stage.title,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (stage == timer.currentStage) {
                                stageColor(stage)
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (stage == timer.currentStage) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }

        // Circular Countdown Studio Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Surface(
                        color = subjectColor.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text(
                            text = "${timer.subject.displayName} • ${timer.sessionLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            color = subjectColor,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            textAlign = TextAlign.Center
                        )
                    }

                    Box(
                        modifier = Modifier.size(220.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        val trackColor = MaterialTheme.colorScheme.surfaceVariant
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeWidth = 16.dp.toPx()
                            val diameter = size.minDimension - strokeWidth
                            val topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f)
                            val arcSize = Size(diameter, diameter)

                            drawArc(
                                color = trackColor,
                                startAngle = 0f,
                                sweepAngle = 360f,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )

                            val sweep = if (timer.isCompleted) 360f else (timer.stageProgress * 360f)
                            drawArc(
                                color = if (timer.isCompleted) SuccessGreen else stageColor,
                                startAngle = -90f,
                                sweepAngle = sweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = if (timer.isCompleted) "CYCLE DONE" else timer.currentStage.title.uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                color = if (timer.isCompleted) SuccessGreen else stageColor,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            val mins = timer.remainingSecondsInStage / 60
                            val secs = timer.remainingSecondsInStage % 60
                            Text(
                                text = "%02d:%02d".format(mins, secs),
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Total ${timer.totalElapsedSeconds / 60}m / 75m",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Text(
                        text = timer.currentStage.prompt,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onReset,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("timer_reset_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Reset timer"
                            )
                        }

                        Button(
                            onClick = onToggleRun,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (timer.isRunning) WarningOrangeButton() else stageColor
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("timer_play_pause_btn")
                        ) {
                            Icon(
                                imageVector = if (timer.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when {
                                    timer.isCompleted -> "Restart Cycle"
                                    timer.isRunning -> "Pause"
                                    else -> "Start ${timer.currentStage.title}"
                                }
                            )
                        }

                        OutlinedButton(
                            onClick = onSkipStage,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("timer_skip_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.SkipNext,
                                contentDescription = "Next stage"
                            )
                        }
                    }

                    if (timer.activeBlockId != null) {
                        FilledTonalButton(
                            onClick = onCompleteAndLog,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("timer_complete_block_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Finish & Mark Linked Block Complete")
                        }
                    }
                }
            }
        }

        // Study Method & Spaced Repetition Tip (Pages 3 & 4)
        item {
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
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "Method & Spaced Review",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Text(
                        text = "${timer.subject.displayName}: ${timer.subject.studyMethod}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = subjectColor,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = stringResource(R.string.spaced_review_hint) + " Use longer 90-minute sessions on Wednesday, Saturday, and Sunday for deeper practice.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

private fun stageColor(stage: CycleStage): Color = when (stage) {
    CycleStage.RECALL -> SubjectMockLight
    CycleStage.REVISE -> SubjectMathLight
    CycleStage.PRACTICE -> SubjectComputingLight
    CycleStage.CORRECT -> SubjectChemistryLight
}

@Composable
private fun WarningOrangeButton(): Color = Color(0xFFB45309)
