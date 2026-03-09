
package com.example.taskmanager.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.taskmanager.screens.*
import com.example.taskmanager.viewmodel.ProductViewModel

@Composable
fun AppNavigation(navController: NavHostController, vm: ProductViewModel) {

    NavHost(navController, startDestination = "list") {

        composable("list") {
            ProductListScreen(navController, vm)
        }

        composable("add") {
            AddProductScreen(navController, vm)
        }

        composable("detail/{title}/{price}/{desc}") { backStackEntry ->
            ProductDetailScreen(
                title = backStackEntry.arguments?.getString("title") ?: "",
                price = backStackEntry.arguments?.getString("price") ?: "",
                desc = backStackEntry.arguments?.getString("desc") ?: ""
            )
        }
    }
}
