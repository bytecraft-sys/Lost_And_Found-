package com.example.studentportal

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.runtime.collectAsState

@Composable
fun Navigation(navController: NavHostController) {
    val lostItemViewModel: LostItemViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {

        // Lost items list
        composable("list") {
            LostItemsListScreen(
                viewModel = lostItemViewModel,
                onItemClick = { item ->
                    navController.navigate("claim/${item.id}")
                }
            )
        }

        // Claim item screen
        composable("claim/{itemId}") { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId")
            val item = lostItemViewModel.items.collectAsState().value.find { it.id == itemId }
            if (item != null) {
                ClaimItemScreen(
                    item = item,
                    viewModel = lostItemViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
