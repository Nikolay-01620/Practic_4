package com.example.practice_4.ui.mainScreenDetails

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AccountCard() {

    Card(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Карточка счета",
            modifier = Modifier
                .height(80.dp)
        )
    }
}