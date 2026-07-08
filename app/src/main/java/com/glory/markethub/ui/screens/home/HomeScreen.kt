package com.glory.markethub.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.glory.markethub.R
import com.glory.markethub.navigation.ROUT_HOME
import com.glory.markethub.ui.theme.newyellow


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController){

    Column(modifier = Modifier.fillMaxSize()) {


        //TopAppBar

        TopAppBar(
            title = { Text(text = "Home") },
            navigationIcon = {
                IconButton(onClick = {})  {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "menu"
                    )
                }
            },

            actions = {

                IconButton(onClick = { })  {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = ""
                    )
                }


                IconButton(onClick = {})  {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = ""
                    )
                }


            },

            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = newyellow,
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White
            )

        )


        //End of TopAppbar

        Spacer(modifier = Modifier.height(20.dp))


        //Row

        Row( modifier = Modifier.horizontalScroll(rememberScrollState()) ) {

            Spacer(modifier = Modifier.width(20.dp))

            Image(
                painter = painterResource(R.drawable.img),
                contentDescription = "",
                modifier = Modifier.size(width = 200.dp, height = 300.dp).clip(shape = RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(20.dp))


            Image(
                painter = painterResource(R.drawable.img_2),
                contentDescription = "",
                modifier = Modifier.size(width = 200.dp, height = 300.dp).clip(shape = RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(20.dp))


            Image(
                painter = painterResource(R.drawable.img_3),
                contentDescription = "",
                modifier = Modifier.size(width = 200.dp, height = 300.dp).clip(shape = RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(20.dp))

            Image(
                painter = painterResource(R.drawable.img_1),
                contentDescription = "",
                modifier = Modifier.size(width = 200.dp, height = 300.dp).clip(shape = RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop
            )




        }


        //End of Row

        Spacer(modifier = Modifier.height(20.dp))


        Button(
            onClick = {  },
            colors = ButtonDefaults.buttonColors(newyellow),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.width(250.dp).align(alignment = Alignment.CenterHorizontally)
        ) {

            Text(text = "Next")

        }































    }

}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){

    HomeScreen(rememberNavController())

}

