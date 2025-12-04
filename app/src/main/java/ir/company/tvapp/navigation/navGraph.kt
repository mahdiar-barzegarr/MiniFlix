package ir.company.tvapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ir.company.tvapp.ui.screen.HomeScreen
import ir.company.tvapp.ui.screen.MovieScreen


@Composable
fun NavigationSetup() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.Home.route
    ) {


        composable(
            route = Screens.Home.route
        ) {
            HomeScreen(navController)
        }

        composable(
            route = Screens.Movie.routeWithArgs("0:id"),
            arguments = listOf(
                navArgument("0") {
                    type = NavType.StringType
                    defaultValue = "0"
                }
            )
        ) {

            val id = it.arguments?.getString("0") ?: "0"
            MovieScreen(id)


        }


    }


}