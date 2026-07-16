package com.jackie.artgallery.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jackie.artgallery.screens.AddObraScreen
import com.jackie.artgallery.screens.EditObraScreen
import com.jackie.artgallery.screens.HomeScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = "home"
    ) {


        composable("home") {

            HomeScreen(navController)

        }



        composable("agregar") {

            AddObraScreen(
                navController = navController
            )

        }



        composable("editar/{id}") { backStackEntry ->


            val id = backStackEntry.arguments
                ?.getString("id")
                ?.toIntOrNull() ?: 0



            EditObraScreen(

                navController = navController,

                obraId = id

            )


        }


    }

}