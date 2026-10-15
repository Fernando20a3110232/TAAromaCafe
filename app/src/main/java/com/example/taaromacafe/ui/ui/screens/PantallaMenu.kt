package com.example.taaromacafe.ui.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taaromacafe.data.categoriasIniciales
import com.example.taaromacafe.model.Producto
import com.example.taaromacafe.ui.ui.components.ProductoItem

// =========================================================
// PANTALLA: PantallaMenu
// =========================================================
//
// Muestra el catálogo de productos disponibles en Aroma Café.
// Permite buscar por nombre y filtrar por categorías.
//
// Aplica los temas del curso:
// - Estados observables con remember y mutableStateOf.
// - Filtrado con filter() y contains(..., ignoreCase = true).
// - Listas dinámicas con LazyColumn e items(key = { ... }).
// - Componentes reutilizables con funciones lambda.
//
@Composable
fun PantallaMenu(
    productos: List<Producto>,
    onAgregarAlCarrito: (Producto) -> Unit,
    modifier: Modifier = Modifier
) {
    // Estado para el texto ingresado en el buscador
    var busqueda by remember {
        mutableStateOf("")
    }

    // Estado para la categoría actualmente seleccionada ("Todos" por defecto)
    var categoriaSeleccionada by remember {
        mutableStateOf("Todos")
    }

    // =====================================================
    // FILTRAR LA LISTA DE PRODUCTOS
    // =====================================================
    // Se filtra por la búsqueda del usuario y por la categoría.
    val productosFiltrados = productos.filter { producto ->
        val coincideNombre = producto.nombre.contains(busqueda, ignoreCase = true)
        val coincideCategoria = (categoriaSeleccionada == "Todos") || (producto.categoria == categoriaSeleccionada)
        coincideNombre && coincideCategoria
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Título de la sección
        Text(
            text = "Catálogo de Cafetería",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E2723)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // =================================================
        // CAMPO DE BÚSQUEDA (OutlinedTextField)
        // =================================================
        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = { Text("Buscar producto (ej. Cappuccino, Mocha)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // =================================================
        // FILTROS POR CATEGORÍA (Fila con scroll horizontal)
        // =================================================
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categoriasIniciales.forEach { cat ->
                val esActiva = categoriaSeleccionada == cat
                if (esActiva) {
                    Button(
                        onClick = { categoriaSeleccionada = cat },
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4A2C17)
                        )
                    ) {
                        Text(text = cat, fontSize = 12.sp)
                    }
                } else {
                    OutlinedButton(
                        onClick = { categoriaSeleccionada = cat },
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(text = cat, fontSize = 12.sp, color = Color(0xFF5D4037))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Indicador de resultados encontrados
        Text(
            text = "${productosFiltrados.size} productos encontrados",
            fontSize = 13.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(8.dp))

        // =================================================
        // LISTA DE PRODUCTOS (LazyColumn)
        // =================================================
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(
                items = productosFiltrados,
                key = { producto -> producto.id }
            ) { producto ->
                ProductoItem(
                    producto = producto,
                    onAgregar = { onAgregarAlCarrito(it) }
                )
            }
        }
    }
}