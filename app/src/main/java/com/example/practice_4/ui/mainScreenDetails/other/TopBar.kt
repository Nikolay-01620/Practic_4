@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.practice_4.ui.mainScreenDetails.other

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practice_4.R


@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(top = 18.dp)
    ) {
        Icon(
            modifier = Modifier.padding(end = 10.dp),
            painter = painterResource(R.drawable.outline_blind_24),
            contentDescription = null
        )
        Text(text = stringResource(R.string.app_name))
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            painter = painterResource(R.drawable.outline_blind_24),
            contentDescription = null
        )
    }
}


@Preview(showBackground = true)
@Composable
fun TopBarPreview() {
    TopBar()
}
