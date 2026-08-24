package com.example.practice_4

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable

@Composable
fun MainScreen() {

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