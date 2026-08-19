package hu.somavik.darts.data.model

data class GameSetupState(
    val playerNames: List<String> = listOf("Játékos 1", "Játékos 2"), // Alapból 2 játékos
    val winningLegs: Int = 3,                                      // Hány nyert leg kell a győzelemhez
)
