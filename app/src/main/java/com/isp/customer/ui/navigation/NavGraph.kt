package com.isp.customer.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.isp.customer.ui.screens.BillingScreen
import com.isp.customer.ui.screens.HomeScreen
import com.isp.customer.ui.screens.SettingsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen()
        }

        composable(Screen.Billing.route) {
            BillingScreen()
        }

        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}
