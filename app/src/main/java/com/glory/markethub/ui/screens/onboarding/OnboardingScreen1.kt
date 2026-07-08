package com.glory.markethub.ui.screens.onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@Composable
fun OnBoardingScreen1(navController: NavController){

    Column(modifier = Modifier.fillMaxSize()) {


        Text(
            text = "Welcome to MarketHub"
        )












    }


}


@Preview(showBackground = true)
@Composable
fun OnBoardingScreen1Preview(){

    OnBoardingScreen1(rememberNavController())

}
