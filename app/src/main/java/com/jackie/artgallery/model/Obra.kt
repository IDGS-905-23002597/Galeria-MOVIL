package com.jackie.artgallery.model

data class Obra(
    val id: Int = 0,
    val titulo: String,
    val artista: String,
    val categoria: String,
    val anio: Int,
    val precio: Double,
    val descripcion: String,
    val imagen: String
)