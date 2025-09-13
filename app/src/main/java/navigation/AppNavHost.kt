package com.santasofia.inv.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.santasofia.inv.screens.*

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Home.route
    ) {
        composable(NavRoutes.Home.route) {
            HomeScreen(
                onLogin = { navController.navigate(NavRoutes.Login.route) },
                onRegister = { navController.navigate(NavRoutes.Register.route) }
            )
        }

        composable(NavRoutes.Login.route) {
            LoginScreen(onLoggedIn = { navController.navigate(NavRoutes.Products.route) })
        }

        composable(NavRoutes.Register.route) {
            RegisterScreen(onRegistered = { navController.navigate(NavRoutes.Login.route) })
        }

        composable(NavRoutes.Products.route) {
            ProductListScreen(
                onAdd  = { navController.navigate(NavRoutes.ProductForm.routeNoArg) },
                onEdit = { id -> navController.navigate(NavRoutes.ProductForm.createRoute(id)) }
            )
        }

        // Editar con id
        composable(
            route = NavRoutes.ProductForm.routeWithId,
            arguments = listOf(
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            ProductFormScreen(productId = id.toString()) {
                navController.popBackStack()
            }
        }

        // Crear sin id
        composable(NavRoutes.ProductForm.routeNoArg) {
            ProductFormScreen(productId = null) {
                navController.popBackStack()
            }
        }
    }
}
