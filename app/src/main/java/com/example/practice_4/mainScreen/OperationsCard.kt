package com.example.practice_4.mainScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice_4.MainScreen
import com.example.practice_4.data.operationCards.Operation
import com.example.practice_4.data.operationCards.operationsData

@Composable
fun OperationsCard(data: Operation, modifier: Modifier = Modifier) {

    Card(modifier = Modifier.width(170.dp)) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .offset(x = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),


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
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

/*@Preview
@Composable
fun OperationsCardPreview() {
    OperationsCard(operationsData, modifier = Modifier)
}*/

@Preview(showBackground = true, name = "Expanded", device = "spec:width=411dp,height=1200dp")
@Composable
fun MainScreenPreview() {
    MainScreen()
}