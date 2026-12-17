package hu.somavik.darts.ui.setup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import hu.somavik.darts.R
import hu.somavik.darts.data.model.PlayerEntity
import hu.somavik.darts.data.model.ProfilesState

@Composable
fun SavedProfilesSection(
    profilesState: ProfilesState,
    selectedPlayers: List<PlayerEntity>,
    onProfileClick: (PlayerEntity) -> Unit,
    onRefresh: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.saved_players_label),
                style = MaterialTheme.typography.titleMedium
            )
            if (profilesState != ProfilesState.NotConfigured) {
                IconButton(onClick = onRefresh, enabled = profilesState != ProfilesState.Loading) {
                    Icon(Icons.Default.Refresh, contentDescription = stringResource(R.string.refresh_desc))
                }
            }
        }

        when (profilesState) { //  Nincs else ága, mert a sealed interface miatt a fordító tudja, hogy mind a négy eset le van fedve.
            ProfilesState.NotConfigured -> Text(stringResource(R.string.server_not_configured))

            ProfilesState.Loading -> CircularProgressIndicator(modifier = Modifier.size(24.dp))

            ProfilesState.Error -> Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.players_load_error),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = onRefresh) {
                    Text(stringResource(R.string.retry_button))
                }
            }

            is ProfilesState.Loaded -> if (profilesState.profiles.isEmpty()) { //smart cast történik. Ott a fordító már tudja, hogy van profiles mező, cast nélkül elérhető.
                Text(stringResource(R.string.no_saved_players))
            } else {
                val selectedIds = selectedPlayers.mapNotNull { it.id }.toSet() //a helyi játékosok null id-ját kihagyja. A toSet() miatt az in ellenőrzés gyors.
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(profilesState.profiles, key = { it.id ?: it.name }) { profile -> //A key a LazyRow-ban segít a Compose-nak felismerni, melyik chip melyik profilhoz tartozik.
                        val isSelected = profile.id in selectedIds
                        FilterChip(
                            selected = isSelected,
                            enabled = !isSelected,
                            onClick = { onProfileClick(profile) },
                            label = { Text(profile.name) }
                        )
                    }
                }
            }
        }
    }
}
