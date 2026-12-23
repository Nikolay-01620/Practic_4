package com.example.practice_4.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practice_4.data.MainScreenUiState
import com.example.practice_4.data.bonusCard.mockBonusData
import com.example.practice_4.data.operationCards.operationsData
import com.example.practice_4.ui.mainScreenDetails.AccountCard
import com.example.practice_4.ui.mainScreenDetails.BonusCard
import com.example.practice_4.ui.mainScreenDetails.OperationsCard
import com.example.practice_4.ui.mainScreenDetails.PromotionalCards
import com.example.practice_4.ui.mainScreenDetails.QuickActions
import com.example.practice_4.ui.mainScreenDetails.other.SearchBar
import com.example.practice_4.ui.mainScreenDetails.other.TopBar
import com.example.practice_4.ui.theme.Practice_4Theme

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen(
    /** query: String,*/ // TODO даже если у тебя тут по итогу будет только 1 параметр,
    // то все равно лучше завести uiState, что бы им можно было проще оперировать в условной ViewModel
    // или модернизировать в будущем, пример привел ниже в этом файле
    onQueryChanged: (String) -> Unit,
    onSearch: (String) -> Unit
) {

    var uiState by remember { mutableStateOf(MainScreenUiState.empty()) }

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF5F5F5)) {
        Column(
            modifier = Modifier
                .padding(start = 10.dp, end = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {

            TopBar()
            SearchBar(query = uiState.searchValue, onQueryChanged = onQueryChanged, onSearch = {})
            PromotionalCards()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                OperationsCard(operationsData)
                BonusCard(mockBonusData)
            }
            QuickActions()
            AccountCard()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainScreenPreview() {
    Practice_4Theme {
        MainScreen(
            onQueryChanged = {},
            onSearch = {})
    }
}

