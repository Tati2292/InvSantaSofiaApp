package com.santasofia.inv.navigation

object NavRoutes {
    object Home { const val route = "home" }
    object Login { const val route = "login" }
    object Register { const val route = "register" }
    object Products { const val route = "products" }

    object ProductForm {
        // crear (sin id) y editar (con id)
        const val routeNoArg  = "product_form"
        const val routeWithId = "product_form/{id}"
        fun createRoute(id: Int) = "product_form/$id"
    }
}
