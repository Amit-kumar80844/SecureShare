package com.example.nearbyfilesharing.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.nearbyfilesharing.presentation.screens.HomeScreen

@Composable
fun Navigate(navHostController: NavHostController){
    NavHost(
          navController = navHostController,
          startDestination = Home
    ){
          composable<Home>{
              HomeScreen()
          }
    }
}

/*

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        // Pass the class object directly as the starting destination
        startDestination = Home
    ) {
        // Define the Home Screen destination
        composable<Home> {
            HomeScreen(
                onGoToDetails = { id ->
                    // Navigate securely by instantiating the destination class
                    navController.navigate(Details(itemId = id))
                },
                onGoToSettings = {
                    navController.navigate(Settings)
                }
            )
        }

        // Define the Details Screen destination with arguments
        composable<Details> { backStackEntry ->
            // Type-safely extract parameter objects directly from the entry
            val detailsRoute: Details = backStackEntry.toRoute()

            DetailsScreen(
                itemId = detailsRoute.itemId,
                onBack = { navController.popBackStack() }
            )
        }

        // Define the Settings Screen destination
        composable<Settings> {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
*/
