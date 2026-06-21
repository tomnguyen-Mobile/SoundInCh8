package com.mdi2.soundinch8.ui.screens

import android.nfc.tech.MifareUltralight
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mdi2.soundinch8.ui.components.PlaylistBottomSheet
import com.mdi2.soundinch8.ui.components.PlaylistCard
import com.mdi2.soundinch8.ui.models.Playlist
import com.mdi2.soundinch8.ui.theme.SoundInCh8Theme
import com.mdi2.soundinch8.ui.viewmodels.LibraryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    viewModel: LibraryViewModel = viewModel(),
    onNavigateToPlaylistDetail: (Playlist) -> Unit,
) { // beginning of the function body 1
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val filteredPlaylist by viewModel.filteredPlaylist.collectAsStateWithLifecycle()
    var selectedPlaylist by remember { mutableStateOf<Playlist?>(null) }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            text = "Library",
                            fontWeight = FontWeight.Bold
                        )// end of text
                    }, // end of title
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    ),// color > title > topappbar
                )// end of parameter list for TopappBar

                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ) {
                    val tabs = listOf("All", "Favorites")
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { viewModel.onTabSelected(index) },
                            text = { Text(title) },
                            selectedContentColor = MaterialTheme.colorScheme.onPrimary,
                            unselectedContentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.4f),
                        )// end of tab > loop
                    }// end of loop
                }// end of tabrow > column
            } // end of column
        }// end of topbar
    ) {// body of scaffold
        paddingValues ->
            if (filteredPlaylist.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {// body of box
                    Text(
                        text = if (selectedTab == 1)
                                    "No favorite Playlist Yet"
                                else "No playlist Found", // end of if
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold

                    )//end of text
                }// end of box
            } else {// end of if
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 160.dp), // the size of the width for the card
                    modifier = Modifier.fillMaxSize().padding(paddingValues).padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) { //body of lazy
                    items(filteredPlaylist, key = {it.id}){
                        playlist ->
                            PlaylistCard(
                                playlist = playlist,
                                onClick = {onNavigateToPlaylistDetail(playlist)},
                                onLongClick = {selectedPlaylist = playlist},
                            )// end of playlist
                    }// end of item
                } // end of lazy
            }
    }// end of scaffold

    selectedPlaylist?.let{ playlist ->
        PlaylistBottomSheet(
            playlist = playlist,
            onDismiss = { selectedPlaylist = null } ,
            onToggleFavorite = { viewModel.toogleFavorite(playlist=it) },
            onDelete = { viewModel.deletePlaylist(it) },
        )  // end playlistbottomsheet parameter list
         // end of PlaylistBottomSheet > let > selectedPlaylist
    }// end of let > selectedPlaylist
} // end of library screen


@Composable
fun placeholder() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Library",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LibraryScreenPreview() {
    SoundInCh8Theme {
        LibraryScreen(
            onNavigateToPlaylistDetail = {}
        )
    }
}