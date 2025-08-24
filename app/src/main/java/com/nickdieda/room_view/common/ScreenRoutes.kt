package com.nickdieda.room_view.common

sealed class ScreenRoutes(val route: String, val title: String) {
    object Login : ScreenRoutes("login", "Login")
    object Dashboard: ScreenRoutes("dashboard", "Dashboard")
    object SignUp : ScreenRoutes("signup", "Sign Up")

}
