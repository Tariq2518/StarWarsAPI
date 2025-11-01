package com.financemanager.swapitask.navigation

sealed class Screen(val route: String) {
    object PlanetList : Screen("planet_list")
    object PlanetDetails : Screen("planet_details")
}

