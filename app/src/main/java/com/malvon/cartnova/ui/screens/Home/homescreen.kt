package com.malvon.cartnova.ui.screens.Home

import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.malvon.cartnova.R
import com.malvon.cartnova.ui.theme.SkyBlue
import androidx.compose.runtime.*
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun HomeScreen(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize()

           ) {
        //TopAppBar

        TopAppBar(
            title = { Text(text = "Home")},
            navigationIcon = {
                IconButton(onClick = { }) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "menu")
                        }
            },
            actions = {
                IconButton(onClick = { }) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "")
                }

                IconButton(onClick = { }) {
                    Icon(imageVector = Icons.Default.Notifications, contentDescription = "")
                }

            },

            colors = TopAppBarDefaults.topAppBarColors(

                containerColor = SkyBlue,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White

            )

        )

        //End OF TopAppBar

        Spacer(modifier = Modifier.height(20.dp))

        // START OF SEARCHBAR

        var search by remember { mutableStateOf("") }

        TextField(
            value = search,
            onValueChange = { search = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            placeholder = { Text(text = "search for products category...")},
        )

        //END OF SEARCHBAR

        Spacer(modifier = Modifier.height(20.dp))

        //ROW

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState())
        ) {

            Spacer(modifier = Modifier.width(20.dp))

            Column() {

                Image(
                    painter = painterResource(id = R.drawable.grocery),
                    contentDescription = "product",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(size = 10.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Groceries",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 20.dp)

                )

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = SkyBlue),
                    shape = RoundedCornerShape(size = 10.dp)
                ) {
                    Text(text = "Shop Now")
                }
            }

            Spacer(modifier = Modifier.width(20.dp))

            Column() {

                Image(
                    painter = painterResource(id = R.drawable.grocery),
                    contentDescription = "product",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(size = 10.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Groceries",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 20.dp)

                )

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = SkyBlue),
                    shape = RoundedCornerShape(size = 10.dp)
                ) {
                    Text(text = "Shop Now")
                }
            }

            Spacer(modifier = Modifier.width(20.dp))


            Column() {

                Image(
                    painter = painterResource(id = R.drawable.grocery),
                    contentDescription = "product",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(size = 10.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Groceries",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 20.dp)

                )

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = SkyBlue),
                    shape = RoundedCornerShape(size = 10.dp)
                ) {
                    Text(text = "Shop Now")
                }
            }

            Spacer(modifier = Modifier.width(20.dp))


            Column() {

                Image(
                    painter = painterResource(id = R.drawable.grocery),
                    contentDescription = "product",
                    modifier = Modifier.size(200.dp).clip(shape = RoundedCornerShape(size = 10.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Groceries",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 20.dp)

                )

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = SkyBlue),
                    shape = RoundedCornerShape(size = 10.dp)
                ) {
                    Text(text = "Shop Now")
                }
            }
        }

        //END ROW







    }







}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview () {
    HomeScreen(rememberNavController())

    
}




