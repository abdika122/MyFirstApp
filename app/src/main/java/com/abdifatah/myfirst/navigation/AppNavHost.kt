package com.abdifatah.myfirst.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.abdifatah.myfirst.ui.theme.screens.dash.DashScreen
import com.abdifatah.myfirst.ui.theme.screens.homescreen.Homescreen
import com.abdifatah.myfirst.ui.theme.screens.intentscreen.IntentScreen
import com.abdifatah.myfirst.ui.theme.screens.loginscreen.LoginScreen
import com.abdifatah.myfirst.ui.theme.screens.registerscreen.RegisterScreen
import com.abdifatah.myfirst.ui.theme.screens.splash.SplashScreen
import com.abdifatah.myfirst.ui.theme.screens.calculator.CalculatorScreen
import com.abdifatah.myfirst.ui.theme.Safaricom.SafaricomScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier,
               navController: NavHostController= rememberNavController(),
               startDestination: String=ROUTE_SPLASH) {

      NavHost(modifier = modifier , navController = navController,
        startDestination = startDestination) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_HOME) {
            Homescreen(navController)
        }
        composable(ROUTE_REGISTER) {
            RegisterScreen()
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_DASHBOARD) {
            DashScreen(navController)
        }
        composable(ROUTE_INTENT) {
            IntentScreen(navController)
        }
        composable(ROUTE_CALCULATOR) {
            CalculatorScreen(navController)
        }
        composable(ROUTE_SAFARICOM) {
            SafaricomScreen(navController)
        }


    }


}