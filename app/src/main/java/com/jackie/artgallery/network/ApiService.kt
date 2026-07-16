package com.jackie.artgallery.network

import com.jackie.artgallery.model.Obra
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("obras")
    suspend fun obtenerObras(): List<Obra>

    @POST("obras")
    suspend fun agregarObra(
        @Body obra: Obra
    ): Response<Obra>

    @PUT("obras/{id}")
    suspend fun actualizarObra(
        @Path("id") id: Int,
        @Body obra: Obra
    ): Response<Obra>

    @DELETE("obras/{id}")
    suspend fun eliminarObra(
        @Path("id") id: Int
    ): Response<Unit>
}