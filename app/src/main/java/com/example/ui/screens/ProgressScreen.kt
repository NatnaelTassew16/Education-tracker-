package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.WeeklyReviewEntity
import com.example.model.SubjectId
import com.example.ui.StudyUiState
import com.example.ui.components.StatMiniCard
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberBgDark
import com.example.ui.theme.WarningAmberBgLight
import kotlin.math.roundToInt

@Composable
fun ProgressScreen(
    state: StudyUiState,
    onUpdateSubjectScore: (SubjectId, Int?) -> Unit,
    onSaveWeeklyReview: (WeeklyReviewEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val totalLoggedHours = state.totalLoggedMinutes / 60f
    val weekLoggedHours = state.currentWeekLoggedMinutes / 60f
    val weakSubjects = state.subjectSummaries.filter { it.isBelow70 }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Overview & Weekly Review",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "30-day target: 160+ hrs • Weekly target: 39 hrs • Suggested GPA goal: 3.8–4.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 4 Overview KPI tiles matching PDF Page 1
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatMiniCard(
                        value = "%.1f / 39h".format(weekLoggedHours),
                        label = "Week ${state.selectedDayMeta.weekNumber.coerceAtMost(4)} study target",
                        accent = TealPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        value = "%.1f / 160h".format(totalLoggedHours),
                        label = "30-day study target",
                        accent = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatMiniCard(
                        value = "${state.completedDaysCount} / 30",
                        label = "Days completed",
                        accent = SuccessGreen,
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        value = "${state.totalCompletedBlocks} / ${state.totalBlocksCount}",
                        label = "Study blocks done",
                        accent = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Subject < 70% Alert Banner (PDF Page 8 Rule 09)
        if (weakSubjects.isNotEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isDark) WarningAmberBgDark else WarningAmberBgLight,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("below_70_alert")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.WarningAmber,
                            contentDescription = "Below 70% warning",
                            tint = WarningAmber
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "Focus Needed (< 70% Rule)",
                                style = MaterialTheme.typography.titleSmall,
                                color = WarningAmber
                            )
                            Text(
                                text = "${weakSubjects.joinToString(", ") { it.subject.displayName }} scored below 70%. Give these subjects extra time in your next revision session.",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isDark) MaterialTheme.colorScheme.onSurface else WarningAmber
                            )
                        }
                    }
                }
            }
        }

        // 01 Subject Priorities & Hours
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
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "01 Subject Priorities & Hours",
                        style = MaterialTheme.typography.titleMedium
                    )

                    state.subjectSummaries.forEach { summary ->
                        val accent = summary.subject.accentColor(isDark)
                        val loggedHrs = summary.totalLoggedMinutes / 60f
                        val plannedHrs = summary.totalPlannedMinutes / 60f
                        val ratio = if (summary.totalPlannedMinutes == 0) 0f
                        else (summary.totalLoggedMinutes.toFloat() / summary.totalPlannedMinutes.toFloat()).coerceIn(0f, 1f)

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = summary.subject.displayName,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (summary.subject.credits > 0) {
                                        Text(
                                            text = "${summary.subject.credits} cr (${summary.subject.creditSharePercent}%)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Text(
                                    text = "%.1f / %.1f hrs".format(loggedHrs, plannedHrs),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent
                                )
                            }
                            LinearProgressIndicator(
                                progress = { ratio },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = accent,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                strokeCap = StrokeCap.Round
                            )
                        }
                    }
                }
            }
        }

        // Per-Subject Latest Mock Score Check (< 70% Rule)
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
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Subject Mock Scores (< 70% Check)",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(R.string.weekly_review_rule),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    SubjectId.coreSubjects.forEach { subject ->
                        val metric = state.subjectMetrics[subject]
                        val score = metric?.latestMockScore
                        val accent = subject.accentColor(isDark)
                        val isWeak = score != null && score < 70

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isWeak) ErrorCrimson.copy(alpha = 0.07f)
                                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                )
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = subject.displayName,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = accent
                                )
                                Text(
                                    text = if (score == null) "Not scored" else "$score%" + if (isWeak) " • Needs extra time" else "",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isWeak) ErrorCrimson else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Slider(
                                value = (score ?: 70).toFloat(),
                                onValueChange = { onUpdateSubjectScore(subject, it.roundToInt()) },
                                valueRange = 0f..100f,
                                colors = SliderDefaults.colors(
                                    thumbColor = if (isWeak) ErrorCrimson else accent,
                                    activeTrackColor = if (isWeak) ErrorCrimson else accent
                                ),
                                modifier = Modifier.testTag("score_slider_${subject.name}")
                            )
                        }
                    }
                }
            }
        }

        // 05 Weekly Performance Targets & 09 Weekly Review
        item {
            Text(
                text = "05 & 09 Weekly Performance & Review",
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(state.weeklyReviews, key = { it.weekNumber }) { review ->
            WeeklyReviewCard(
                review = review,
                onSave = onSaveWeeklyReview
            )
        }
    }
}

@Composable
private fun WeeklyReviewCard(
    review: WeeklyReviewEntity,
    onSave: (WeeklyReviewEntity) -> Unit
) {
    var scoreText by remember(review.weekNumber, review.actualScore) {
        mutableStateOf(review.actualScore?.toString() ?: "")
    }
    var improved by remember(review.weekNumber, review.whatImproved) {
        mutableStateOf(review.whatImproved)
    }
    var difficult by remember(review.weekNumber, review.whatRemainsDifficult) {
        mutableStateOf(review.whatRemainsDifficult)
    }
    var willChange by remember(review.weekNumber, review.whatWillChange) {
        mutableStateOf(review.whatWillChange)
    }
    var savedToast by remember { mutableStateOf(false) }

    val parsedScore = scoreText.toIntOrNull()?.coerceIn(0, 100)
    val meetsTarget = parsedScore != null && parsedScore >= review.targetPercent

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("weekly_review_card_${review.weekNumber}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Week ${review.weekNumber} Review",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Performance Target: ${review.targetPercent}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = TealPrimary
                    )
                }

                if (parsedScore != null) {
                    Surface(
                        color = (if (meetsTarget) SuccessGreen else WarningAmber).copy(alpha = 0.14f),
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text(
                            text = "$parsedScore% • ${if (meetsTarget) "On Target" else "Below ${review.targetPercent}%"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (meetsTarget) SuccessGreen else WarningAmber,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            OutlinedTextField(
                value = scoreText,
                onValueChange = { input ->
                    if (input.length <= 3 && input.all { it.isDigit() }) {
                        scoreText = input
                        savedToast = false
                    }
                },
                label = { Text("Week ${review.weekNumber} Score (%)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("week_score_input_${review.weekNumber}")
            )

            OutlinedTextField(
                value = improved,
                onValueChange = {
                    improved = it
                    savedToast = false
                },
                label = { Text("What improved") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )

            OutlinedTextField(
                value = difficult,
                onValueChange = {
                    difficult = it
                    savedToast = false
                },
                label = { Text("What remains difficult") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )

            OutlinedTextField(
                value = willChange,
                onValueChange = {
                    willChange = it
                    savedToast = false
                },
                label = { Text("What I will change next week") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (savedToast) {
                    Text(
                        text = "Saved",
                        style = MaterialTheme.typography.labelMedium,
                        color = SuccessGreen,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                }
                Button(
                    onClick = {
                        onSave(
                            review.copy(
                                actualScore = parsedScore,
                                whatImproved = improved.trim(),
                                whatRemainsDifficult = difficult.trim(),
                                whatWillChange = willChange.trim()
                            )
                        )
                        savedToast = true
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("save_week_review_${review.weekNumber}")
                ) {
                    Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.action_save_review))
                }
            }
        }
    }
}
