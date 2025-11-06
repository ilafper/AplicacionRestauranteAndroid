package com.aulaestudio.aplicacionrestaurante


// archivo: Usuario.kt



data class NuevoPedido(
    val idMesa: String,
    //recibe un objeto de menu.
    val menu: Menu,
    val estado: String,
    val cantidadM: Int

)



data class Bebidas(
    val idBebidas: String

)


data class Menu(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val plato: String

)
