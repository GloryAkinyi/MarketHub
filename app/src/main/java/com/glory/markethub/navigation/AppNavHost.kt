package com.glory.markethub.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.glory.markethub.ui.screens.about.AboutScreen
import com.glory.markethub.ui.screens.auth.RegisterScreen
import com.glory.markethub.ui.screens.home.HomeScreen
import com.glory.markethub.ui.screens.home.HomeScreen2
import com.glory.markethub.ui.screens.onboarding.OnBoardingScreen1
import com.glory.markethub.ui.screens.onboarding.OnBoardingScreen2
import com.glory.markethub.ui.screens.payment.PaymentScreen
import com.glory.markethub.ui.screens.scaffold.ScaffoldScreen
import com.glory.markethub.ui.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {


        composable(ROUT_HOME) {
            HomeScreen(navController)
        }


        composable(ROUT_ABOUT) {
            AboutScreen(navController)
        }



        composable(ROUT_HOME2) {
            HomeScreen2(navController)
        }



        composable(ROUT_ONBOARDING1) {
            OnBoardingScreen1(navController)
        }


        composable(ROUT_ONBOARDING2) {
            OnBoardingScreen2(navController)
        }


        composable(ROUT_PAYMENT) {
            PaymentScreen(navController)
        }


        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }


        composable(ROUT_SCAFFOLD) {
            ScaffoldScreen(navController)
        }



        composable(ROUT_REGISTER) {
            RegisterScreen(navController)
        }










    }
}