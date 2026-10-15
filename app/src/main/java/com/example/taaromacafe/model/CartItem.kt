package com.example.taaromacafe.model

// =========================================================
// MODELO DE DATOS: CartItem (Elemento del Carrito)
// =========================================================
//
// Representa un ítem seleccionado por el cliente en el
// carrito de compras con su cantidad actual.
//
// Incluye una propiedad calculada 'subtotal' que multiplica
// el precio unitario por la cantidad solicitada.
//
data class CartItem(
    val producto: Producto,
    val cantidad: Int
) {
    // Calcula automáticamente el subtotal de esta línea
    val subtotal: Double
        get() = producto.precio * cantidad
}