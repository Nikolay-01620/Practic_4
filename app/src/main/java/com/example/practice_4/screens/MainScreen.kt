package com.example.practice_4.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.practice_4.MainScreenContent

@Composable
fun MainScreen() {
    var query by remember { mutableStateOf("") }
    MainScreenContent(
        query = query,
        onQueryChanged = { query = it },
        onSearch = { }
    )
}


