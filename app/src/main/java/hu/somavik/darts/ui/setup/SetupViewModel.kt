package hu.somavik.darts.ui.home

import androidx.lifecycle.ViewModel
import hu.somavik.darts.data.model.GameSetupState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SetupViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(GameSetupState())
    val uiState = _uiState.asStateFlow()

    // Új játékos hozzáadása a listához
    fun addPlayer(name: String) {
        // 1. Lekérjük a jelenlegi állapotot
        val currentState = _uiState.value

        // 2. Csinálunk egy módosítható másolatot a listáról
        val currentList = currentState.playerNames.toMutableList()

        // 3. Hozzáadjuk az új nevet, ha nem üres
        if (name.isNotBlank()) {
            currentList.add(name)

            // 4. Beállítjuk az új állapotot
            _uiState.value = currentState.copy(playerNames = currentList)
        }
    }
    // Játékos törlése index alapján
    fun removePlayer(index: Int) {
        val currentState = _uiState.value
        val currentList = currentState.playerNames.toMutableList()

        // Csak akkor törlünk, ha marad legalább 2 játékos, és érvényes az index
        if (currentList.size > 2 && index >= 0 && index < currentList.size) {
            currentList.removeAt(index)
            _uiState.value = currentState.copy(playerNames = currentList)
        }
    }
    // Játékosok átsorrendezése (Cserélés a drag-and-drop / fel-le mozgatáshoz)
    fun swapPlayers(fromIndex: Int, toIndex: Int) {
        val currentState = _uiState.value
        val currentList = currentState.playerNames.toMutableList()

        // Ellenőrizzük, hogy mindkét index érvényes-e a listában
        val isFromValid = fromIndex >= 0 && fromIndex < currentList.size
        val isToValid = toIndex >= 0 && toIndex < currentList.size

        if (isFromValid && isToValid) {
            // Klasszikus elemcserélés Temporary változóval
            val temp = currentList[fromIndex]
            currentList[fromIndex] = currentList[toIndex]
            currentList[toIndex] = temp

            // Frissítjük a state-et
            _uiState.value = currentState.copy(playerNames = currentList)
        }
    }

    // Nyert legek számának beállítása
    fun setWinningLegs(legs: Int) {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(winningLegs = legs)
    }
}