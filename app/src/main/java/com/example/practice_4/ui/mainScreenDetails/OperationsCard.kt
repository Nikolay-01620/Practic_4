package com.example.practice_4.ui.mainScreenDetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice_4.screens.MainScreen
import com.example.practice_4.data.mainScreen.operationCards.Operation

@Composable
fun OperationsCard(data: Operation, modifier: Modifier = Modifier) {

    Card(
        modifier = Modifier
            .width(170.dp)
            .height(115.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = data.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = data.subtitle,
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = data.amount,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                //modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

/*@Preview
@Composable
fun OperationsCardPreview() {
    OperationsCard(operationsData, modifier = Modifier)
}*/
// TODO у тебя файлик с карточками а превью главного экрана, надо поправить)
@Preview(showBackground = true, name = "Expanded", device = "spec:width=411dp,height=1200dp")
@Composable
fun MainScreenPreview() {
    MainScreen()
}