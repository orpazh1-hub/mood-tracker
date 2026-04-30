package com.ogen.moodtracker.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Mood
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState

sealed class MoodRoute(val path: String, val label: String, val icon: ImageVector) {
    data object Today : MoodRoute("today", "Today", Icons.Filled.Mood)
    data object History : MoodRoute("history", "History", Icons.Filled.History)
    data object Stats : MoodRoute("stats", "Stats", Icons.Filled.BarChart)
}

private val tabs = listOf(MoodRoute.Today, MoodRoute.History, MoodRoute.Stats)

@Composable
fun MoodNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = MoodRoute.Today.path,
        modifier = modifier
    ) {
        composable(MoodRoute.Today.path) { HomeScreen() }
        composable(MoodRoute.History.path) { HistoryScreen() }
        composable(MoodRoute.Stats.path) { StatsScreen() }
    }
}

@Composable
fun MoodBottomBar(navController: NavHostController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    NavigationBar {
        tabs.forEach { route ->
            val selected = currentDestination?.hierarchy?.any { it.route == route.path } == true
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(route.path) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(route.icon, contentDescription = route.label) },
                label = { Text(route.label) }
            )
        }
    }
}
