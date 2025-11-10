package com.example.studentportal

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController){

    NavHost(navController, startDestination = "list") {
        composable("list") { LostItemsListScreen(LostItemViewModel) { item -> navController.navigate("claim/${item.id}") } }

    }

}