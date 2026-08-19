package hu.somavik.darts.ui.navigation

import androidx.navigation3.runtime.NavKey
import hu.somavik.darts.data.model.GameSetupState

sealed interface Screen : NavKey {
    object SetupScreenDestination : Screen
    object GameScreenDestination : Screen
}