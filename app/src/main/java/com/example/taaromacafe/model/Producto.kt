package com.example.taaromacafe.model

// =========================================================
// MODELO DE DATOS: Producto
// =========================================================
//
// Representa un producto individual dentro del catálogo
// de Aroma Café (Cafetería).
//
// data class es apropiada porque esta clase representa
// principalmente datos e información del producto.
//
data class Producto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val categoria: String,
    val imagenUrl: String = "",
    val isAvailable: Boolean = true
)