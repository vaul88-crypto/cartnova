package com.malvon.cartnova.navigation


import ROUTE_ABOUT
import ROUTE_CONTACT
import ROUTE_HOME
import ROUTE_LOGIN
import ROUTE_ONBOARDING
import ROUTE_PAYMENT
import ROUTE_REGISTER
import ROUTE_SCREEN1
import ROUTE_SCREEN2
import ROUTE_SCREEN3
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.malvon.cartnova.ui.screens.Home.HomeScreen
import com.malvon.cartnova.ui.screens.Payment.PaymentScreen
import com.malvon.cartnova.ui.screens.about.AboutScreen
import com.malvon.cartnova.ui.screens.auth.LoginScreen
import com.malvon.cartnova.ui.screens.auth.RegisterScreen
import com.malvon.cartnova.ui.screens.contact.ContactScreen
import com.malvon.cartnova.ui.screens.onboarding.OnboardingScreen1
import com.malvon.cartnova.ui.screens.onboarding.OnboardingScreen2
import com.malvon.cartnova.ui.screens.onboarding.OnboardingScreen3


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SCREEN1
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }
        composable(ROUTE_ABOUT) {
            AboutScreen(navController)
        }

            composable(ROUTE_LOGIN) {
                LoginScreen(navController)
            }

                composable(ROUTE_REGISTER) {
                    RegisterScreen(navController)
                }

                    composable(ROUTE_SCREEN1) {
                        OnboardingScreen1(navController)
                    }

                        composable(ROUTE_SCREEN2) {
                            OnboardingScreen2(navController)
                        }

                            composable(ROUTE_SCREEN3) {
                                OnboardingScreen3(navController)
                            }

                                composable(ROUTE_CONTACT) {
                                    ContactScreen(navController)
                                }

                                    composable(ROUTE_PAYMENT) {
                                        PaymentScreen(navController)
                                    }


                                }
                            }





