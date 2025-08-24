package com.nickdieda.room_view.presentation



import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nickdieda.room_view.common.ScreenRoutes
import com.nickdieda.room_view.presentation.dashboard.DashBoardScreen
import com.nickdieda.room_view.presentation.dashboard.DashboardViewModel
import com.nickdieda.room_view.presentation.login.LoginScreen
import com.nickdieda.room_view.presentation.login.LoginViewModel
import com.nickdieda.room_view.presentation.signup.SignUpScreenState
import com.nickdieda.room_view.presentation.signup.SigninScreen
import com.nickdieda.room_view.presentation.signup.SignupViewModel


@Composable
fun MyApp() {



        val signupViewModel: SignupViewModel= hiltViewModel()
        val loginViewModel: LoginViewModel = hiltViewModel()
    val dashViewModel: DashboardViewModel = hiltViewModel()



        val navController = rememberNavController()






    Scaffold(

    ) { innerPadding ->
        NavHost(navController,
            startDestination = ScreenRoutes.Login.route,
            Modifier.padding(innerPadding)) {

            composable(ScreenRoutes.Login.route) { LoginScreen(navController,loginViewModel) }
            composable(ScreenRoutes.SignUp.route) { SigninScreen(navController,signupViewModel) }
            composable(
                "${ScreenRoutes.Dashboard.route}/{username}",
                arguments = listOf(navArgument("username"){type= NavType.StringType},

            ) ) {backStackEntry ->
                val username = backStackEntry.arguments?.getString("username")
                DashBoardScreen(username = username,navController,dashViewModel)

            }

        }
    }
}





