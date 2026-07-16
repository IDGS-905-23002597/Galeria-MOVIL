package com.jackie.artgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.jackie.artgallery.navigation.AppNavigation
import com.jackie.artgallery.ui.theme.ArtGalleryTheme


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)


        setContent {


            ArtGalleryTheme {


                AppNavigation()


            }


        }


    }


}