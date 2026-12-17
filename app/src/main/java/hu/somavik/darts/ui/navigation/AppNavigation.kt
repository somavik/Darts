package hu.somavik.darts.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import hu.somavik.darts.BuildConfig
import hu.somavik.darts.data.remote.PlayerApi
import hu.somavik.darts.ui.game.GameScreen
import hu.somavik.darts.ui.setup.SetupScreen
import hu.somavik.darts.ui.setup.SetupViewModel
import hu.somavik.darts.ui.stats.StatsScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val backStack = remember { mutableStateListOf<Screen>(Screen.SetupScreenDestination) }

    // ViewModel, ami az AppNavigationban él
    val setupViewModel: SetupViewModel = viewModel {
        // Ha nincs megadva szervercím, a játék csak helyi játékosokkal működik
        SetupViewModel(BuildConfig.API_BASE_URL.takeIf { it.isNotBlank() }?.let(::PlayerApi))
    }

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<Screen.SetupScreenDestination> {
                SetupScreen(
                    setupViewModel = setupViewModel,
                    onStartGame = {
                        backStack.add(Screen.GameScreenDestination) // Megkapja a közös viewModel-t
                    },
                    onShowStats = {
                        backStack.add(Screen.StatsScreenDestination)
                    }
                )
            }

            entry<Screen.GameScreenDestination> {
                // A GameScreen közvetlenül eléri a SetupViewModel-t és onnan veszi a neveket
                GameScreen(
                    setupViewModel = setupViewModel,
                    onGameEnd = {
                        backStack.clear()
                        backStack.add(Screen.SetupScreenDestination)
                    }
                )
            }

            entry<Screen.StatsScreenDestination> {
                // Ugyanazokat a profilokat mutatja, amiket a kezdőképernyő is betöltött
                val profilesState by setupViewModel.profilesState.collectAsState()
                StatsScreen(
                    profilesState = profilesState,
                    onRefresh = setupViewModel::loadProfiles,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
