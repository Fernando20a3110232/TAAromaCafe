package com.example.taaromacafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
// NOTA: Para no depender de 'androidx.compose.material.icons.*'
// usamos componentes visuales nativos que no requieren descargar librerías extras.
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.taaromacafe.data.mesasDisponibles
import com.example.taaromacafe.data.productosIniciales
import com.example.taaromacafe.model.CartItem
import com.example.taaromacafe.model.Producto
import com.example.taaromacafe.ui.ui.screens.PantallaCarrito
import com.example.taaromacafe.ui.ui.screens.PantallaMenu
import com.example.taaromacafe.ui.ui.screens.PantallaResumen

// =========================================================
// ACTIVIDAD PRINCIPAL: MainActivity
// =========================================================
// Aroma Café — Avance 1: Menú y Carrito funcionando con datos locales
// Curso: Taller de Programación para Móviles - UNTELS
// Docente: Teodoro Díaz Leyva
//
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AromaCafeApp()
                }
            }
        }
    }
}

// =========================================================
// COMPOSABLE RAÍZ: AromaCafeApp
// =========================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AromaCafeApp() {
    // -----------------------------------------------------
    // 1. ESTADOS PRINCIPALES DE LA APLICACIÓN
    // -----------------------------------------------------
    var opcionSeleccionada by remember {
        mutableStateOf(0)
    }

    val productos by remember {
        mutableStateOf(productosIniciales)
    }

    var carrito by remember {
        mutableStateOf(listOf<CartItem>())
    }

    var nombreCliente by remember {
        mutableStateOf("")
    }

    var mesaSeleccionada by remember {
        mutableStateOf(mesasDisponibles.first())
    }

    var metodoPago by remember {
        mutableStateOf("Efectivo en caja")
    }

    var pedidoConfirmado by remember {
        mutableStateOf(false)
    }

    val cantidadTotalItems = carrito.sumOf { it.cantidad }

    // -----------------------------------------------------
    // 2. FUNCIONES DE LÓGICA DEL CARRITO (HU-11)
    // -----------------------------------------------------
    fun agregarAlCarrito(producto: Producto) {
        val indiceExistente = carrito.indexOfFirst { it.producto.id == producto.id }
        if (indiceExistente >= 0) {
            val itemExistente = carrito[indiceExistente]
            carrito = carrito.toMutableList().also {
                it[indiceExistente] = itemExistente.copy(cantidad = itemExistente.cantidad + 1)
            }
        } else {
            carrito = carrito + CartItem(producto = producto, cantidad = 1)
        }
    }

    fun aumentarCantidad(productoId: Int) {
        carrito = carrito.map { item ->
            if (item.producto.id == productoId) {
                item.copy(cantidad = item.cantidad + 1)
            } else {
                item
            }
        }
    }

    fun disminuirCantidad(productoId: Int) {
        val itemActual = carrito.find { it.producto.id == productoId } ?: return
        if (itemActual.cantidad > 1) {
            carrito = carrito.map { item ->
                if (item.producto.id == productoId) {
                    item.copy(cantidad = item.cantidad - 1)
                } else {
                    item
                }
            }
        } else {
            carrito = carrito.filter { it.producto.id != productoId }
        }
    }

    fun eliminarItem(productoId: Int) {
        carrito = carrito.filter { it.producto.id != productoId }
    }

    // -----------------------------------------------------
    // 3. ESTRUCTURA VISUAL CON SCAFFOLD
    // -----------------------------------------------------
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "☕ Aroma Café",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4A2C17),
                    titleContentColor = Color.White
                )
            )
        },

        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                // Opción 0: Menú
                NavigationBarItem(
                    selected = opcionSeleccionada == 0,
                    onClick = { opcionSeleccionada = 0 },
                    icon = {
                        Text("☕", fontSize = 20.sp)
                    },
                    label = { Text("Menú") }
                )

                // Opción 1: Carrito con badge
                NavigationBarItem(
                    selected = opcionSeleccionada == 1,
                    onClick = { opcionSeleccionada = 1 },
                    icon = {
                        BadgedBox(
                            badge = {
                                if (cantidadTotalItems > 0) {
                                    Badge(
                                        containerColor = Color(0xFFD97706),
                                        contentColor = Color.White
                                    ) {
                                        Text("$cantidadTotalItems")
                                    }
                                }
                            }
                        ) {
                            Text("🛒", fontSize = 20.sp)
                        }
                    },
                    label = { Text("Carrito") }
                )

                // Opción 2: Resumen
                NavigationBarItem(
                    selected = opcionSeleccionada == 2,
                    onClick = { opcionSeleccionada = 2 },
                    icon = {
                        Text("📋", fontSize = 20.sp)
                    },
                    label = { Text("Resumen") }
                )
            }
        }
    ) { paddingValues ->
        when (opcionSeleccionada) {
            0 -> PantallaMenu(
                productos = productos,
                onAgregarAlCarrito = { producto ->
                    agregarAlCarrito(producto)
                },
                modifier = Modifier.padding(paddingValues)
            )

            1 -> PantallaCarrito(
                carrito = carrito,
                nombreCliente = nombreCliente,
                onNombreChange = { nombreCliente = it },
                mesaSeleccionada = mesaSeleccionada,
                onMesaChange = { mesaSeleccionada = it },
                metodoPago = metodoPago,
                onMetodoPagoChange = { metodoPago = it },
                onAumentarCantidad = { id -> aumentarCantidad(id) },
                onDisminuirCantidad = { id -> disminuirCantidad(id) },
                onEliminarItem = { id -> eliminarItem(id) },
                onConfirmarPedido = {
                    pedidoConfirmado = true
                    opcionSeleccionada = 2
                },
                modifier = Modifier.padding(paddingValues)
            )

            2 -> PantallaResumen(
                nombreCliente = nombreCliente,
                mesa = mesaSeleccionada,
                metodoPago = metodoPago,
                items = carrito,
                pedidoConfirmado = pedidoConfirmado,
                onNuevoPedido = {
                    pedidoConfirmado = false
                    carrito = emptyList()
                    nombreCliente = ""
                    opcionSeleccionada = 0
                },
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}