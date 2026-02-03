package com.mycoffeeapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mycoffeeapp.presentation.screens.detailsScreen.DetailsScreen
import com.mycoffeeapp.presentation.screens.homeScreen.HomeScreen
import com.mycoffeeapp.presentation.screens.welcome.WelcomeScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(navController=navController, startDestination = Routes.WelcomeScreen){

        composable<Routes.WelcomeScreen> {
            WelcomeScreen(navController)
        }

        composable<Routes.HomeScreen> {
            HomeScreen(navController)
        }

        composable<Routes.DetailsScreen> {backStackEntry->
            val args=backStackEntry.toRoute<Routes.DetailsScreen>()
            DetailsScreen(productId=args.productId,navController)
        }

    }
}

