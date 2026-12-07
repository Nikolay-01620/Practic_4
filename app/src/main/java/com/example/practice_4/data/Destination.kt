package com.example.practice_4.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlaylistAddCircle
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    SONGS("songs", "Songs", Icons.Filled.MusicNote, "Songs"),
    ALBUM("album", "Album", Icons.Filled.Album, "Album"),
    PLAYLISTS("playlist", "Playlist", Icons.Filled.PlaylistAddCircle, "Playlist")
}