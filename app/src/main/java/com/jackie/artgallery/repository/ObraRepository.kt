package com.jackie.artgallery.repository

import com.jackie.artgallery.model.Obra
import com.jackie.artgallery.network.RetrofitClient

class ObraRepository {


    suspend fun obtenerObras(): List<Obra> {

        return RetrofitClient.api.obtenerObras()

    }



    suspend fun agregarObra(obra: Obra) {

        RetrofitClient.api.agregarObra(obra)

    }



    suspend fun actualizarObra(
        id: Int,
        obra: Obra
    ) {

        RetrofitClient.api.actualizarObra(id, obra)

    }



    suspend fun eliminarObra(id: Int) {

        RetrofitClient.api.eliminarObra(id)

    }


}