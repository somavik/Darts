package hu.somavik.darts.ui.navigation

import androidx.navigation3.runtime.NavKey

sealed interface Screen : NavKey {
    object SetupScreenDestination : Screen
    object GameScreenDestination : Screen
    object StatsScreenDestination : Screen
}
