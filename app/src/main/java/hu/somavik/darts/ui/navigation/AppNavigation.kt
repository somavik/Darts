package hu.somavik.darts.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import hu.somavik.darts.BuildConfig
import hu.somavik.darts.data.remote.PlayerApi
import hu.somavik.darts.ui.game.GameScreen
import hu.somavik.darts.ui.setup.SetupScreen
import hu.somavik.darts.ui.setup.SetupViewModel

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val backStack = remember { mutableStateListOf<Screen>(Screen.SetupScreenDestination) }

    // ViewModel, ami az AppNavigationban él
    val setupViewModel: SetupViewModel = viewModel {
        // Ha nincs megadva szervercím, a játék csak helyi játékosokkal működik
        SetupViewModel(BuildConfig.API_BASE_URL.takeIf { it.isNotBlank() }?.let(::PlayerApi))
    }
    //takeIf { it.isNotBlank() }: a címet adja vissza, ha nem üres, egyébként null-t.
    //?.let(::PlayerApi): ha nem null, meghívja vele a PlayerApi konstruktorát. A ::PlayerApi konstruktorreferencia, ugyanaz, mint a { PlayerApi(it) }.
    //Az eredmény tehát PlayerApi?: pontosan az, amit a konstruktor vár.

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
        }
    )
}