package com.jackie.artgallery.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jackie.artgallery.model.Obra
import com.jackie.artgallery.repository.ObraRepository
import kotlinx.coroutines.launch


class ObraViewModel : ViewModel() {


    private val repository = ObraRepository()



    var obras by mutableStateOf<List<Obra>>(emptyList())
        private set



    var cargando by mutableStateOf(false)
        private set



    fun cargarObras() {

        viewModelScope.launch {

            try {

                cargando = true

                obras = repository.obtenerObras()


            } catch (e: Exception) {

                e.printStackTrace()

            } finally {

                cargando = false

            }

        }

    }



    fun agregarObra(obra: Obra) {


        viewModelScope.launch {

            try {


                repository.agregarObra(obra)

                cargarObras()


            } catch (e: Exception) {


                e.printStackTrace()


            }

        }


    }




    fun actualizarObra(
        id: Int,
        obra: Obra
    ) {


        viewModelScope.launch {


            try {


                repository.actualizarObra(id, obra)

                cargarObras()


            } catch (e: Exception) {


                e.printStackTrace()


            }


        }


    }





    fun eliminarObra(id: Int) {


        viewModelScope.launch {


            try {


                repository.eliminarObra(id)

                cargarObras()


            } catch (e: Exception) {


                e.printStackTrace()


            }


        }


    }


}