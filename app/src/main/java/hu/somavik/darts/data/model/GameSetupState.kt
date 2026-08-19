package hu.somavik.darts.data.model

data class GameSetupState(
    val playerNames: List<String> = listOf("Player 1", "Player 2"), // Alapból 2 játékos
    val winningLegs: Int = 3,                                      // Hány nyert leg kell a győzelemhez
)
