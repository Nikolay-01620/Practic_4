@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.practice_4

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun MainTopBar(
    query: String,
    onQueryChanged: (String) -> Unit,
    onSearch: (String) -> Unit,
) {
    var expanded by rememberSaveable { mutableStateOf(false) }


    Row {
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = ""
        )
        SearchBar(
            modifier = Modifier,
            inputField = {
                SearchBarDefaults.InputField(
                    query = query,
                    onQueryChange = onQueryChanged,
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    placeholder = {
                        Text("Search")
                    },
                    onSearch = { onSearch(query) }
                )
            },
            expanded = expanded,
            onExpandedChange = { expanded = it },
        ) { }
    }
}


@Composable
@Preview(showBackground = true)
fun TopBarPreview() {
    MainTopBar(
        query = "",
        onQueryChanged = {},
        onSearch = {}
    )
}
