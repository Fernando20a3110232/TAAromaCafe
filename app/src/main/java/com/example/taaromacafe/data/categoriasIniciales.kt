package com.example.taaromacafe.data

import com.example.taaromacafe.model.Producto

// =========================================================
// DATOS LOCALES: DatosAromaCafe
// =========================================================
//
// listOf() crea una lista con los productos iniciales de la cafetería.
// Estos datos se mantienen en memoria para este primer avance,
// cumpliendo con el requisito de "menú y carrito funcionando con
// datos locales" antes de la integración con Firestore.
//

val categoriasIniciales = listOf(
    "Todos",
    "Cafés Calientes",
    "Bebidas Frías",
    "Postres y Pastelería",
    "Sandwiches y Salados"
)

val mesasDisponibles = listOf(
    "Mesa 1 (Ventana)",
    "Mesa 2 (Centro)",
    "Mesa 3 (Terraza)",
    "Mesa 4 (Barra)",
    "Mesa 5 (Esquina)"
)

val productosIniciales = listOf(
    // 1. Cafés Calientes
    Producto(
        id = 1,
        nombre = "Espresso Doble",
        descripcion = "Café intenso y aromático preparado con granos seleccionados de Chanchamayo.",
        precio = 7.50,
        categoria = "Cafés Calientes"
    ),
    Producto(
        id = 2,
        nombre = "Cappuccino Italiano",
        descripcion = "Espresso balanceado con leche cremada y suave espuma de leche con cacao.",
        precio = 9.50,
        categoria = "Cafés Calientes"
    ),
    Producto(
        id = 3,
        nombre = "Café Latte Vainilla",
        descripcion = "Café suave con abundante leche vaporizada y un toque aromático de vainilla.",
        precio = 10.50,
        categoria = "Cafés Calientes"
    ),
    Producto(
        id = 4,
        nombre = "Mocha Artesanal",
        descripcion = "Espresso, leche cremada y chocolate cusqueño al 70% con crema batida.",
        precio = 11.50,
        categoria = "Cafés Calientes"
    ),

    // 2. Bebidas Frías
    Producto(
        id = 5,
        nombre = "Cold Brew Especial",
        descripcion = "Café macerado en frío durante 18 horas, suave, refrescante y bajo en acidez.",
        precio = 10.00,
        categoria = "Bebidas Frías"
    ),
    Producto(
        id = 6,
        nombre = "Frappé Caramelo",
        descripcion = "Bebida granizada de café con salsa de caramelo artesanal y chantilly.",
        precio = 12.50,
        categoria = "Bebidas Frías"
    ),
    Producto(
        id = 7,
        nombre = "Iced Latte de Avellanas",
        descripcion = "Doble shot de espresso servido con leche fresca, hielo y sirope de avellanas.",
        precio = 11.00,
        categoria = "Bebidas Frías"
    ),

    // 3. Postres y Pastelería
    Producto(
        id = 8,
        nombre = "Croissant de Mantequilla",
        descripcion = "Clásico croissant francés de masa hojaldrada, crocante por fuera y suave por dentro.",
        precio = 6.50,
        categoria = "Postres y Pastelería"
    ),
    Producto(
        id = 9,
        nombre = "Torta de Chocolate Húmeda",
        descripcion = "Porción generosa de torta con relleno de fudge de olla casero.",
        precio = 9.00,
        categoria = "Postres y Pastelería"
    ),
    Producto(
        id = 10,
        nombre = "Cheesecake de Frutos Rojos",
        descripcion = "Base crocante de galleta con crema de queso y coulis de fresa y arándanos.",
        precio = 11.00,
        categoria = "Postres y Pastelería"
    ),

    // 4. Sandwiches y Salados
    Producto(
        id = 11,
        nombre = "Sandwich Mixto Clásico",
        descripcion = "Pan brioche artesanal con jamón inglés y queso andino derretido a la plancha.",
        precio = 8.50,
        categoria = "Sandwiches y Salados"
    ),
    Producto(
        id = 12,
        nombre = "Croissant de Pollo y Pecanas",
        descripcion = "Relleno con pechuga deshilachada en mayonesa suave, apio crocante y pecanas.",
        precio = 12.00,
        categoria = "Sandwiches y Salados"
    )
)