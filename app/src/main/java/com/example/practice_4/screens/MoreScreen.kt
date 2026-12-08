package com.example.practice_4.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun MoreScreen(modifier: Modifier = Modifier) { // TODO Поменять название на более явное, не понятно что обозначает приписка More, не стесняйся писать больше букв/слов)
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Playlist Screen")
    }
}

// TODO Добавить превью в этот же файл по аналогии с MainScreenContent