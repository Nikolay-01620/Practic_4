package com.example.practice_4.ui.mainScreenDetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice_4.data.operationCards.Category
import com.example.practice_4.screens.MainScreen
import com.example.practice_4.data.operationCards.Operation

@Composable
fun OperationsCard(data: Operation, modifier: Modifier = Modifier) {

    Card(
        modifier = Modifier
            .width(170.dp)
            .height(115.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(16.dp),
                clip = false
            ),
        colors = CardDefaults.cardColors(Color.White)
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

@Preview(showBackground = true, name = "Expanded", device = "spec:width=411dp,height=1200dp")
@Composable
fun OperationsCardPreview() {
    OperationsCard(
        data = Operation(
            title = "Все операции",
            subtitle = "Трат в августе",
            amount = "60 521 ₽",
            categories = listOf(
                Category("Продукты", Color(0xFF4CAF50), 0.4f),
                Category("Развлечения", Color(0xFFFF9800), 0.25f),
                Category("Транспорт", Color(0xFF2196F3), 0.2f),
                Category("Одежда", Color(0xFFE91E63), 0.15f)
            )
        )
    )
}