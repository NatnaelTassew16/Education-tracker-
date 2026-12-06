package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Today
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.ui.screens.PlanScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.TimerScreen
import com.example.ui.screens.TodayScreen

const val ROUTE_TODAY = "today"
const val ROUTE_TIMER = "timer"
const val ROUTE_PLAN = "plan"
const val ROUTE_PROGRESS = "progress"

private data class StudyNavTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val studyTabs = listOf(
    StudyNavTab(ROUTE_TODAY, R.string.nav_today, Icons.Filled.Today, Icons.Outlined.Today),
    StudyNavTab(ROUTE_TIMER, R.string.nav_timer, Icons.Filled.Timer, Icons.Outlined.Timer),
    StudyNavTab(ROUTE_PLAN, R.string.nav_plan, Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
    StudyNavTab(ROUTE_PROGRESS, R.string.nav_progress, Icons.Filled.Analytics, Icons.Outlined.Analytics)
)

@Composable
fun StudyApp(
    viewModel: StudyViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (!useRail) {
                    NavigationBar {
                        studyTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            val label = stringResource(tab.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag("nav_tab_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(modifier = Modifier.fillMaxHeight()) {
                        studyTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            val label = stringResource(tab.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag("nav_rail_${tab.route}")
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_TODAY,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 760.dp)
                    ) {
                        composable(ROUTE_TODAY) {
                            TodayScreen(
                                state = state,
                                onSelectDay = viewModel::selectDay,
                                onToggleBlock = viewModel::toggleBlockCompletion,
                                onStartFocus = { block ->
                                    viewModel.startCycleForBlock(block)
                                    navigateToTab(ROUTE_TIMER)
                                },
                                onSaveBlockNote = viewModel::updateBlockNotes,
                                onToggleHabit = viewModel::toggleHabit
                            )
                        }

                        composable(ROUTE_TIMER) {
                            TimerScreen(
                                state = state,
                                onSelectSubject = viewModel::selectTimerSubject,
                                onToggleRun = viewModel::toggleTimerRunning,
                                onSkipStage = viewModel::skipToNextStage,
                                onJumpToStage = viewModel::jumpToStage,
                                onReset = viewModel::resetTimer,
                                onCompleteAndLog = viewModel::finishAndLogTimerSession
                            )
                        }

                        composable(ROUTE_PLAN) {
                            PlanScreen(
                                state = state,
                                onOpenDayInToday = { day ->
                                    viewModel.selectDay(day)
                                    navigateToTab(ROUTE_TODAY)
                                },
                                onToggleSyllabusItem = viewModel::toggleSyllabusItem,
                                onUpdateSubjectCounter = viewModel::updateSubjectProgressCount
                            )
                        }

                        composable(ROUTE_PROGRESS) {
                            ProgressScreen(
                                state = state,
                                onUpdateSubjectScore = viewModel::updateSubjectMockScore,
                                onSaveWeeklyReview = viewModel::saveWeeklyReview
                            )
                        }
                    }
                }
            }
        }
    }
}
