package com.example.practice_4.ui.mainScreenDetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {

        Column {
            Row(horizontalArrangement = Arrangement.SpaceAround) {
                Text(text = " р")
                Text(text = "514,70 р")
                Text(text = "0 р")
            }
            Text(text = "Black")
            Card() { Text(text = "6159") }
        }
    }
}