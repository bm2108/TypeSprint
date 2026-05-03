package edu.rit.bm9955.typesprint

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun Navigation() {
    val navController = rememberNavController()
    var appLanguage by rememberSaveable { mutableStateOf(AppLanguage.EN) }

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                language = appLanguage,
                onLanguageChange = { appLanguage = it },
                onStartClick = {
                    navController.navigate(Screen.PrepareTest.route)
                },
                onProgressClick = {
                    navController.navigate(Screen.Progress.route)
                }
            )
        }

        composable(Screen.PrepareTest.route) {
            PrepareTestScreen(
                language = appLanguage,
                onBackClick = {
                    navController.popBackStack()
                },
                onStartClick = { duration, difficulty, practice ->
                    navController.navigate(
                        Screen.StartTest.createRoute(
                            durationSeconds = duration,
                            difficulty = difficulty,
                            practice = practice
                        )
                    )
                }
            )
        }

        composable(
            route = Screen.StartTest.route,
            arguments = listOf(
                navArgument("durationSeconds") { type = NavType.IntType },
                navArgument("difficulty") { type = NavType.StringType },
                navArgument("practice") { type = NavType.BoolType }
            )
        ) { backStackEntry ->
            val durationSeconds =
                backStackEntry.arguments?.getInt("durationSeconds") ?: 60
            val difficulty =
                backStackEntry.arguments?.getString("difficulty") ?: "easy"
            val practice =
                backStackEntry.arguments?.getBoolean("practice") ?: false

            StartTestScreen(
                language = appLanguage,
                durationSeconds = durationSeconds,
                difficulty = difficulty,
                practice = practice,
                onExitClick = {
                    navController.popBackStack()
                },
                onRoundFinished = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Progress.route) {
            val context = LocalContext.current
            val progressResults = remember {
                mutableStateOf<List<RoundResult>>(emptyList())
            }

            LaunchedEffect(Unit) {
                progressResults.value = RoundResultDataStore.getRoundResults(context)
            }

            ProgressScreen(
                language = appLanguage,
                allResults = progressResults.value,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}