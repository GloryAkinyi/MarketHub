package com.glory.markethub.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.glory.markethub.R
import com.glory.markethub.navigation.ROUT_HOME
import com.glory.markethub.ui.theme.newyellow


@Composable
fun OnBoardingScreen2(navController: NavController){

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {




        Image(
            painter = painterResource(R.drawable.bag),
            contentDescription = "bag",
            modifier = Modifier.size(200.dp)
        )


        Spacer(modifier = Modifier.height(20.dp))


        Text(
            text = "Shop Smart. Live Better.",
            fontSize = 20.sp,
            color = newyellow
        )

        Spacer(modifier = Modifier.height(20.dp))


        Text(
            text = "The best e-commerce app depends entirely on your needs. For building an online store, Shopify is the industry standard. For running a business on the go, the Shopify and Square apps let you manage inventory and sales. For casual shopping, the Amazon app offers a frictionless experience",
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))


        Button(
            onClick = {navController.navigate(ROUT_HOME)},
            colors = ButtonDefaults.buttonColors(newyellow),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.width(250.dp)
        ) {

            Text(text = "Get Started")

        }










































    }
    
}


@Preview(showBackground = true)
@Composable
fun OnBoardingScreen2Preview(){

    OnBoardingScreen2(rememberNavController())

}
