package com.jackie.artgallery.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.jackie.artgallery.model.Obra
import com.jackie.artgallery.viewmodel.ObraViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController
) {

    val viewModel: ObraViewModel = viewModel()


    LaunchedEffect(Unit) {
        viewModel.cargarObras()
    }


    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("🎨 Art Gallery")
                },

                actions = {

                    Button(

                        onClick = {
                            navController.navigate("agregar")
                        }

                    ) {

                        Text("+ Agregar")

                    }

                }

            )

        }

    ) { padding ->


        if (viewModel.cargando) {


            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = Alignment.Center

            ) {

                CircularProgressIndicator()

            }


        } else {


            LazyColumn(

                modifier = Modifier
                    .padding(padding)
                    .padding(12.dp)

            ) {


                items(viewModel.obras) { obra ->


                    TarjetaObra(

                        obra = obra,

                        navController = navController,

                        viewModel = viewModel

                    )


                }


            }


        }


    }


}



@Composable
fun TarjetaObra(

    obra: Obra,

    navController: NavController,

    viewModel: ObraViewModel

) {


    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)

    ) {


        Column {


            AsyncImage(

                model = obra.imagen,

                contentDescription = obra.titulo,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),

                contentScale = ContentScale.Crop

            )



            Column(

                modifier = Modifier.padding(16.dp)

            ) {



                Text(

                    text = obra.titulo,

                    style = MaterialTheme.typography.titleLarge

                )



                Spacer(

                    modifier = Modifier.height(6.dp)

                )



                Text("👤 ${obra.artista}")

                Text("🎨 ${obra.categoria}")

                Text("📅 ${obra.anio}")

                Text("💲 ${obra.precio}")



                Spacer(

                    modifier = Modifier.height(12.dp)

                )



                Row {



                    Button(

                        onClick = {

                            navController.navigate(
                                "editar/${obra.id}"
                            )

                        }

                    ) {

                        Text("Editar")

                    }



                    Spacer(

                        modifier = Modifier.width(8.dp)

                    )



                    IconButton(

                        onClick = {

                            viewModel.eliminarObra(obra.id)

                        }

                    ) {


                        Icon(

                            imageVector = Icons.Default.Delete,

                            contentDescription = "Eliminar"

                        )


                    }


                }


            }


        }


    }


}