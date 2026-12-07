package com.example.practice_4

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.practice_4.data.bonusCard.bonusData
import com.example.practice_4.data.operationCards.operationsData
import com.example.practice_4.ui.mainScreenDetails.AccountCard
import com.example.practice_4.ui.mainScreenDetails.BonusCard
import com.example.practice_4.ui.mainScreenDetails.OperationsCard
import com.example.practice_4.ui.mainScreenDetails.PromotionalCards
import com.example.practice_4.ui.mainScreenDetails.other.SearchBar
import com.example.practice_4.ui.mainScreenDetails.other.TopBar

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreenContent(
    query: String,
    onQueryChanged: (String) -> Unit,
    onSearch: (String) -> Unit
) {
    Column(
        modifier = Modifier.padding(start = 10.dp, end = 10.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        TopBar()
        SearchBar(query = query, onQueryChanged = onQueryChanged, onSearch = {})
        PromotionalCards()

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

            OperationsCard(operationsData)
            BonusCard(bonusData)
        }
        AccountCard()
    }
}
