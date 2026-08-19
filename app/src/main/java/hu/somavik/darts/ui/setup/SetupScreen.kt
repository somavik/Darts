package hu.somavik.darts.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SetupScreen(
    modifier: Modifier = Modifier,
    setupViewModel: SetupViewModel = viewModel(),
    onStartGame: () -> Unit // Callback a játék indításához
) {
    // Figyeljük a ViewModel állapotát
    val uiState by setupViewModel.uiState.collectAsState()

    // Ideiglenes változó az új játékos nevének bevételéhez a TextField-ből
    var newPlayerName by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Darts Játék Beállítása",
            style = MaterialTheme.typography.headlineMedium
        )

        // --- ÚJ JÁTÉKOS HOZZÁADÁSA ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = newPlayerName,
                onValueChange = { newPlayerName = it },
                label = { Text("Játékos neve") },
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {
                    if (newPlayerName.isNotBlank()) {
                        setupViewModel.addPlayer(newPlayerName)
                        newPlayerName = "" // Mező kiürítése
                    }
                }
            ) {
                Text("Hozzáad")
            }
        }

        // --- JÁTÉKOSOK LISTÁJA ÉS SORRENDJE ---
        Text(
            text = "Játékosok sorrendje:",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(uiState.playerNames) { index, playerName ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Sorszám és név
                        Text(
                            text = "${index + 1}. $playerName",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        // Műveleti gombok (Fel, Le, Törlés)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            // Felfelé mozgatás
                            IconButton(
                                onClick = { setupViewModel.swapPlayers(index, index - 1) },
                                enabled = index > 0 // Ha nem az első elem
                            ) {
                                Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Előre")
                            }

                            // Lefelé mozgatás
                            IconButton(
                                onClick = { setupViewModel.swapPlayers(index, index + 1) },
                                enabled = index < uiState.playerNames.size - 1 // Ha nem az utolsó elem
                            ) {
                                Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Hátra")
                            }

                            // Törlés (minimum 2 játékos maradhat)
                            IconButton(
                                onClick = { setupViewModel.removePlayer(index) },
                                enabled = uiState.playerNames.size > 2
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Törlés")
                            }
                        }
                    }
                }
            }
        }

        Divider()

        // --- NYERT LEGEK SZÁMA ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Nyert leg a győzelemhez: ${uiState.winningLegs}",
                style = MaterialTheme.typography.bodyLarge
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        if (uiState.winningLegs > 1) {
                            setupViewModel.setWinningLegs(uiState.winningLegs - 1)
                        }
                    }
                ) {
                    Text("-")
                }
                Button(
                    onClick = {
                        setupViewModel.setWinningLegs(uiState.winningLegs + 1)
                    }
                ) {
                    Text("+")
                }
            }
        }

        // --- JÁTÉK INDÍTÁSA GOMB ---
        Button(
            onClick = onStartGame,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Játék Indítása")
        }
    }
}