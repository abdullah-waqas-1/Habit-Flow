package com.example.habitflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.habitflow.ui.screens.addhabit.AddHabitScreen
import com.example.habitflow.ui.screens.home.HomeScreen
import com.example.habitflow.ui.screens.settings.SettingsViewModel
import com.example.habitflow.ui.screens.stats.StatsScreen
import com.example.habitflow.ui.theme.HabitFlowTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val settingsViewModel : SettingsViewModel by viewModels()
            val isDarkTheme by settingsViewModel.isDarkTheme.collectAsState()

            HabitFlowTheme (darkTheme = isDarkTheme){
                val navController = rememberNavController()

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                Scaffold(
                    bottomBar = {
                        if (currentRoute == "home" || currentRoute == "stats") {
                            NavigationBar {
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Home, "Home") },
                                    label = { Text("Today") },
                                    selected = currentRoute == "home",
                                    onClick = { navController.navigate("home") }
                                )
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.BarChart, "Stats") },
                                    label = { Text("Progress") },
                                    selected = currentRoute == "stats",
                                    onClick = { navController.navigate("stats") }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("home") {
                            HomeScreen(
                                onAddHabitClick = { navController.navigate("add_habit") },
                                settingsViewModel = settingsViewModel
                            )
                        }
                        composable("stats") { StatsScreen() }
                        composable("add_habit") {
                            AddHabitScreen(
                                onBackClick = { navController.popBackStack() },
                                onSaveClick = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}