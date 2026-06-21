package com.mdi2.soundinch8.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.unit.dp
import com.mdi2.soundinch8.ui.models.Playlist
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistBottomSheet(
    playlist: Playlist,
    onDismiss: () -> Unit,
    onToggleFavorite: (Playlist) -> Unit,
    onDelete: (Playlist) -> Unit,
) {  // end of parameter list for playlistbottomsheet
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope() // allow a new process - thread to run in the background

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) { // end of parameter list for modalbottomsheet
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        ) { // end of parameter list for column
            Text(
                text = playlist.name,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .padding(
                        horizontal = 24.dp,
                        vertical = 12.dp
                    ), // end of modifier > text
            ) // end of Text parameter list

            HorizontalDivider()// end of horizontal divider
            ListItem(
                headlineContent = {
                    Text(
                        if (playlist.isFavorite) {
                            "Remove from Favorites"
                        } else {
                            "Add to Favorites" // end of if
                        }
                    ) // end of Text
                    }, // end of headlineContent > ListItem
                leadingContent = {
                    Icon(
                        imageVector =   if (playlist.isFavorite)
                                            Icons.Default.Favorite
                                        else
                                            Icons.Default.Favorite,
                        contentDescription = null, // do later for challenge
                        tint =  if (playlist.isFavorite)
                                    MaterialTheme.colorScheme.error
                                else
                                    MaterialTheme.colorScheme.onSurface,
                    )// end of Icon
                    },// end of leadingContent > ListItem
                modifier = Modifier.clickable {
                    onToggleFavorite(playlist)
                    scope   .launch { sheetState.hide() }
                            .invokeOnCompletion { onDismiss() }
                }, // end of modifier > ListItem
            ) // end of ListItem

            ListItem(
                headlineContent = {
                    Text(
                        "Delete platlist",
                        color = MaterialTheme.colorScheme.error
                        )
                    }, // headlineContent > ListItem
                leadingContent = {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                        )
                    },
                modifier = Modifier.clickable {
                    onDelete(playlist)
                    scope   .launch { sheetState.hide() }
                            .invokeOnCompletion { onDismiss() }
                    },
            )// end of ListItem

        }    // end of column
    } // end of modalbottomsheet

} // end of playlistbottomsheet