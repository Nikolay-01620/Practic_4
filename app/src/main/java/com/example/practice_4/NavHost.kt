package com.example.practice_4

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practice_4.data.Destination
import com.example.practice_4.screens.ChatScreen
import com.example.practice_4.screens.CityScreen
import com.example.practice_4.screens.MainScreen
import com.example.practice_4.screens.AdditionalScreen
import com.example.practice_4.screens.PaymentsScreen

/*query = query,
onQueryChanged = { query = it },
onSearch = { }*/

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier
) {
    NavHost(navController, startDestination = startDestination.route) {
        composable(Destination.MainScreen.route) {
            MainScreen(
                onQueryChanged = {},
                onSearch = { }
            )
        }
        composable(Destination.PaymentsScreen.route) {
            PaymentsScreen()
        }
        composable(Destination.CityScreen.route) {
            CityScreen()
        }
        composable(Destination.ChatScreen.route) {
            ChatScreen()
        }
        composable(Destination.MoreScreen.route) {
            AdditionalScreen()
        }
    }
}

@Composable
fun NavigationBarExample(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val startDestination = Destination.MainScreen
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                Destination.entries.forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selectedDestination == index,
                        onClick = {
                            navController.navigate(route = destination.route)
                            selectedDestination = index
                        },
                        icon = {
                            Icon(
                                destination.icon,
                                contentDescription = destination.contentDescription
                            )
                        },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { contentPadding ->
        AppNavHost(navController, startDestination, modifier = Modifier.padding(contentPadding))
    }
}