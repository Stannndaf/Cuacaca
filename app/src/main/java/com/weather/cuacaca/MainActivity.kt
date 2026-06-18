package com.weather.cuacaca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.weather.cuacaca.ui.screen.DetailScreen
import com.weather.cuacaca.ui.screen.HomeScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "home"
            ) {

                composable("home") {
                    HomeScreen(navController)
                }

                composable(
                    "detail/{date}/{temp}/{humidity}/{wind}"
                ) { backStackEntry ->

                    DetailScreen(
                        date =
                            backStackEntry.arguments
                                ?.getString("date")
                                ?: "",

                        temp =
                            backStackEntry.arguments
                                ?.getString("temp")
                                ?: "",

                        humidity =
                            backStackEntry.arguments
                                ?.getString("humidity")
                                ?: "",

                        wind =
                            backStackEntry.arguments
                                ?.getString("wind")
                                ?: ""
                    )
                }
            }
        }
    }
}