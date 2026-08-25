package com.example.practice_4

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun MainScreen() {

    var query by remember { mutableStateOf("") }

    MainScreenContent(
        query = query,
        onQueryChanged = { query = it },
        onSearch = { }
    )

}


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreenContent(
    query: String,
    onQueryChanged: (String) -> Unit,
    onSearch: (String) -> Unit
) {
    Scaffold(
        topBar = {
            MainTopBar(
                query = query,
                onQueryChanged = onQueryChanged,
                onSearch = onSearch,
            )
        }
    ) { }
}