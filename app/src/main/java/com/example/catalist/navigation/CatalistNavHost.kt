package com.example.catalist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.catalist.screens.breedlist.BreedsListScreen
import com.example.catalist.screens.breeddetails.BreedDetailsScreen
import com.example.catalist.screens.breeds.BreedsListViewModel
import com.example.catalist.screens.search.SearchScreen
import com.example.catalist.screens.search.SearchViewModel

@Composable
fun CatalistNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Routes.BreedsList,
        modifier = modifier
    ) {
        composable(Routes.BreedsList) {
            BreedsListScreen(
                viewModel = hiltViewModel<BreedsListViewModel>(),
                onBreedClick = { breedId ->
                    navController.navigate(Routes.breedDetailsRoute(breedId))
                },
                onSearchClick = {
                    navController.navigate(Routes.Search)
                }
            )
        }

        composable(
            route = Routes.BreedDetails,
            arguments = listOf(navArgument("breedId") { type = NavType.StringType })
        ) { backStackEntry ->
            val breedId = backStackEntry.arguments?.getString("breedId")
            breedId?.let {
                BreedDetailsScreen(
                    breedId = it,
                    modifier = modifier
                )
            }
        }

        composable(Routes.Search) {
            SearchScreen(
                modifier = modifier,
                onNavigateToBreedDetails = { breedId ->
                    navController.navigate(Routes.breedDetailsRoute(breedId))
                }
            )
        }
    }
}
