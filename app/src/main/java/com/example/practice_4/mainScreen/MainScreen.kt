package com.example.practice_4.mainScreen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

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
    Column(
        modifier = Modifier
            .padding(start = 10.dp, end = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TopBar()
        SearchBar(
            query = query,
            onQueryChanged = onQueryChanged,
            onSearch = onSearch
        )
        PromotionalCards()
    }
}

@Preview(showBackground = true, name = "Expanded", device = "spec:width=411dp,height=1200dp")
@Composable
fun TopBarPreviewExpanded() {
    var query by remember { mutableStateOf("") }

    MainScreenContent(
        query = query,
        onQueryChanged = { query = it },
        onSearch = {})
}