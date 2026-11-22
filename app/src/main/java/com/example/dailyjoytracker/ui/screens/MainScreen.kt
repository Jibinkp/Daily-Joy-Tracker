package com.example.dailyjoytracker.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dailyjoytracker.ui.nav.BottomNavigationBar
import com.example.dailyjoytracker.ui.nav.BottomTab

@Preview(showSystemUi = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    val selectedTab = when (currentRoute) {
        "today" -> BottomTab.Today
        "routines" -> BottomTab.Routines
        "stats" -> BottomTab.Stats
        else -> BottomTab.Today
    }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->

                    val route = when (tab) {
                        BottomTab.Today -> "today"
                        BottomTab.Routines -> "routines"
                        BottomTab.Stats -> "stats"
                    }

                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "today",
            modifier = Modifier.padding(innerPadding)
        ) {

            composable("today") {
                TodayScreen()
            }

            composable("routines") {
                // RoutinesScreen()
            }

            composable("stats") {
                // StatsScreen()
            }
        }
    }
}