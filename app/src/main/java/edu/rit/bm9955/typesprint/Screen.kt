package edu.rit.bm9955.typesprint

sealed class Screen(val route: String) {
    object Dashboard: Screen("dashboard")
    object PrepareTest: Screen("prepare_test")
    object Progress: Screen("progress")

    object StartTest : Screen("start_test/{durationSeconds}/{difficulty}/{practice}") {
        fun createRoute(
            durationSeconds: Int,
            difficulty: String,
            practice: Boolean
        ): String {
            return "start_test/$durationSeconds/$difficulty/$practice"
        }
    }
}