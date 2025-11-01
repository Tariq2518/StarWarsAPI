package com.financemanager.swapitask.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.financemanager.swapitask.data.models.Planet
import com.financemanager.swapitask.ui.detailsScreen.PlanetDetailsScreen
import com.financemanager.swapitask.ui.listScreen.PlanetListScreen
import com.financemanager.swapitask.ui.listScreen.PlanetListViewModel

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    var selectedPlanet: Planet? = null
    
    NavHost(
        navController = navController,
        startDestination = Screen.PlanetList.route
    ) {
        composable(Screen.PlanetList.route) {
            PlanetListScreen(
                onPlanetClick = { planet ->
                    selectedPlanet = planet
                    navController.navigate(Screen.PlanetDetails.route)
                }
            )
        }
        
        composable(Screen.PlanetDetails.route) {
            selectedPlanet?.let { planet ->
                PlanetDetailsScreen(
                    planet = planet,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}