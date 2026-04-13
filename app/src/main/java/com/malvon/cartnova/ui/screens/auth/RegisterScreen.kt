package com.malvon.cartnova.ui.screens.auth

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.KeyboardType
import com.malvon.cartnova.ui.theme.SkyBlue
import com.malvon.cartnova.ui.theme.newgrey
import com.malvon.cartnova.ui.theme.neworange
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@Composable

fun RegisterScreen(navController: NavController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(painter = painterResource(com.malvon.cartnova.R.drawable.background), contentScale = ContentScale.FillBounds),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {

        Image(
            painter = painterResource(com.malvon.cartnova.R.drawable.mainlogo),
            contentDescription = "icon",
            modifier = Modifier.size(150.dp),
        )

        Spacer(modifier = Modifier.height(20.dp))


        Text(
            text = " Join Us ans start your journey today",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        // VARIABLES

        var username by remember { mutableStateOf( "") }

        OutlinedTextField(
            value = username,
            onValueChange = { username = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "username")},
            leadingIcon = { Icon(imageVector = Icons.Default.Person, contentDescription = "") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(

                unfocusedBorderColor = SkyBlue,
                focusedBorderColor = newgrey,
                unfocusedLeadingIconColor = neworange

            ),


        )

        Spacer(modifier = Modifier.height(20.dp))

        var email by remember { mutableStateOf( "") }

        OutlinedTextField(
            value = email,
            onValueChange = { email = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "email")},
            leadingIcon = { Icon(imageVector = Icons.Default.Email, contentDescription = "") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(

                unfocusedBorderColor = SkyBlue,
                focusedBorderColor = newgrey,
                unfocusedLeadingIconColor = neworange

            ),


            )

        Spacer(modifier = Modifier.height(20.dp))

        var password by remember { mutableStateOf( "") }

        OutlinedTextField(
            value = password,
            onValueChange = { password = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "password")},
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(

                unfocusedBorderColor = SkyBlue,
                focusedBorderColor = newgrey,
                unfocusedLeadingIconColor = neworange

            ),


            )

        Spacer(modifier = Modifier.height(20.dp))
        var confirmpassword by remember { mutableStateOf( "") }

        OutlinedTextField(
            value = confirmpassword,
            onValueChange = { confirmpassword = it},
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            label = { Text(text = "confirmpassword")},
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(

                unfocusedBorderColor = SkyBlue,
                focusedBorderColor = newgrey,
                unfocusedLeadingIconColor = neworange

            ),


            )

        Spacer(modifier = Modifier.height(20.dp))

        androidx.compose.material3.Button(
            onClick = {},
            Modifier.width(width = 250.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(containerColor = newgrey),

        ) {
            Text(text = "Register Now!!",
                color = SkyBlue,

            )

        }


    }

}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview () {
    RegisterScreen(rememberNavController())










    }


















