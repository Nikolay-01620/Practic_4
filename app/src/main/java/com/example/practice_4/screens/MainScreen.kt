package com.example.practice_4.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.practice_4.MainScreenContent
import com.example.practice_4.data.mainScreen.MainScreenUiState

@Composable
fun MainScreen() {
    var query by remember { mutableStateOf("") }
    // TODO MainScreenContent тут не нужен, у тебя получается бесполезный каскад из элементов,
    //  в 1 месте лежит MainScreenContent, вызывается в другом файле без какой либо дополнительной логики
    MainScreenContent(
        uiState = MainScreenUiState(searchValue = ""),
        onQueryChanged = { query = it },
        onSearch = { }
    )
}

// TODO Добавить превью в этот же файл по аналогии с MainScreenContent