package com.jackie.artgallery.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jackie.artgallery.model.Obra
import com.jackie.artgallery.viewmodel.ObraViewModel
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddObraScreen(
    navController: NavController
) {

    val viewModel: ObraViewModel = viewModel()


    var titulo by remember {
        mutableStateOf("")
    }

    var artista by remember {
        mutableStateOf("")
    }

    var categoria by remember {
        mutableStateOf("")
    }

    var anio by remember {
        mutableStateOf("")
    }

    var precio by remember {
        mutableStateOf("")
    }

    var descripcion by remember {
        mutableStateOf("")
    }

    var imagen by remember {
        mutableStateOf("")
    }


    var error by remember {
        mutableStateOf("")
    }



    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Agregar obra")
                }

            )

        }

    ) { padding ->



        Column(

            modifier = Modifier
                .padding(padding)
                .padding(16.dp)

        ) {



            OutlinedTextField(

                value = titulo,

                onValueChange = {
                    titulo = it
                },

                label = {
                    Text("Título")
                },

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(
                modifier = Modifier.height(8.dp)
            )



            OutlinedTextField(

                value = artista,

                onValueChange = {
                    artista = it
                },

                label = {
                    Text("Artista")
                },

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(
                modifier = Modifier.height(8.dp)
            )



            OutlinedTextField(

                value = categoria,

                onValueChange = {
                    categoria = it
                },

                label = {
                    Text("Categoría")
                },

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(
                modifier = Modifier.height(8.dp)
            )



            OutlinedTextField(

                value = anio,

                onValueChange = {
                    anio = it
                },

                label = {
                    Text("Año")
                },

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(
                modifier = Modifier.height(8.dp)
            )



            OutlinedTextField(

                value = precio,

                onValueChange = {
                    precio = it
                },

                label = {
                    Text("Precio")
                },

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(
                modifier = Modifier.height(8.dp)
            )



            OutlinedTextField(

                value = descripcion,

                onValueChange = {
                    descripcion = it
                },

                label = {
                    Text("Descripción")
                },

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(
                modifier = Modifier.height(8.dp)
            )



            OutlinedTextField(

                value = imagen,

                onValueChange = {
                    imagen = it
                },

                label = {
                    Text("Imagen URL")
                },

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(
                modifier = Modifier.height(12.dp)
            )



            if(error.isNotEmpty()){

                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error
                )

            }



            Button(

                modifier = Modifier.fillMaxWidth(),

                onClick = {



                    if(
                        titulo.isEmpty() ||
                        artista.isEmpty() ||
                        categoria.isEmpty()
                    ){

                        error = "Completa los campos obligatorios"

                        return@Button

                    }



                    val obra = Obra(

                        titulo = titulo,

                        artista = artista,

                        categoria = categoria,

                        anio = anio.toIntOrNull() ?: 0,

                        precio = precio.toDoubleOrNull() ?: 0.0,

                        descripcion = descripcion,

                        imagen = imagen

                    )



                    viewModel.agregarObra(obra)



                    navController.navigate("home")



                }

            ){

                Text("Guardar")

            }



        }



    }



}