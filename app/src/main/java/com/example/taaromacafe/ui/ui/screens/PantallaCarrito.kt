package com.example.taaromacafe.ui.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taaromacafe.data.mesasDisponibles
import com.example.taaromacafe.model.CartItem
import com.example.taaromacafe.ui.ui.components.ItemCarrito

// =========================================================
// PANTALLA: PantallaCarrito
// =========================================================
//
// Permite visualizar los productos seleccionados, modificar
// cantidades, eliminar ítems, ingresar el nombre del cliente,
// asignar la mesa y seleccionar el método de pago presencial.
//
// Al pulsar "CONFIRMAR PEDIDO", se calculan los totales y se
// envía el resumen a la pantalla de seguimiento.
//
@Composable
fun PantallaCarrito(
    carrito: List<CartItem>,
    nombreCliente: String,
    onNombreChange: (String) -> Unit,
    mesaSeleccionada: String,
    onMesaChange: (String) -> Unit,
    metodoPago: String,
    onMetodoPagoChange: (String) -> Unit,
    onAumentarCantidad: (Int) -> Unit,
    onDisminuirCantidad: (Int) -> Unit,
    onEliminarItem: (Int) -> Unit,
    onConfirmarPedido: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Cálculo en tiempo real del total del carrito
    val total = carrito.sumOf { it.subtotal }

    // Estado para controlar mensaje de error si faltan datos
    var mensajeError by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Encabezado
        Text(
            text = "Tu Pedido en Mesa",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E2723)
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (carrito.isEmpty()) {
            // Estado vacío si no hay ítems agregados
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "☕ El carrito está vacío",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Explora el menú y agrega tus cafés o postres favoritos.",
                        fontSize = 13.sp,
                        color = Color.LightGray
                    )
                }
            }
        } else {
            // =================================================
            // LISTA DE PRODUCTOS DEL CARRITO (LazyColumn)
            // =================================================
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = carrito,
                    key = { it.producto.id }
                ) { item ->
                    ItemCarrito(
                        item = item,
                        onAumentar = { onAumentarCantidad(item.producto.id) },
                        onDisminuir = { onDisminuirCantidad(item.producto.id) },
                        onEliminar = { onEliminarItem(item.producto.id) }
                    )
                }

                // =============================================
                // FORMULARIO DE ATENCIÓN (Mesa, Cliente, Pago)
                // =============================================
                item {
                    Spacer(modifier = Modifier.height(14.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Datos de Entrega en Sala",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF3E2723)
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            // Campo para el nombre del cliente (HU-03: Pedir como invitado)
                            OutlinedTextField(
                                value = nombreCliente,
                                onValueChange = {
                                    onNombreChange(it)
                                    mensajeError = ""
                                },
                                label = { Text("Nombre del cliente (ej. David, Fernando)") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                singleLine = true
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            // Selector de Mesa (HU-06: Identificar mesa)
                            Text(
                                text = "Selecciona tu mesa:",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                mesasDisponibles.take(3).forEach { m ->
                                    val seleccionada = mesaSeleccionada == m
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .background(
                                                color = if (seleccionada) Color(0xFF4A2C17) else Color.White,
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .border(
                                                width = 1.dp,
                                                color = if (seleccionada) Color(0xFF4A2C17) else Color.LightGray,
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .clickable { onMesaChange(m) }
                                            .padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = m.substringBefore(" "),
                                            fontSize = 12.sp,
                                            fontWeight = if (seleccionada) FontWeight.Bold else FontWeight.Normal,
                                            color = if (seleccionada) Color.White else Color.Black
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Método de pago presencial (RF-08: Efectivo o Tarjeta en caja)
                            Text(
                                text = "Método de pago al recoger:",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val metodos = listOf("Efectivo en caja", "Tarjeta en caja")
                                metodos.forEach { metodo ->
                                    val activo = metodoPago == metodo
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .background(
                                                color = if (activo) Color(0xFFD97706) else Color.White,
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .border(
                                                width = 1.dp,
                                                color = if (activo) Color(0xFFD97706) else Color.LightGray,
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .clickable { onMetodoPagoChange(metodo) }
                                            .padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = metodo,
                                            fontSize = 12.sp,
                                            fontWeight = if (activo) FontWeight.Bold else FontWeight.Normal,
                                            color = if (activo) Color.White else Color.Black
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // =============================================
                    // CÓDIGO PARA MOSTRAR EL TOTAL
                    // Tal como se enseñó en el material de clase
                    // =============================================
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "TOTAL A PAGAR",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3E2723)
                        )

                        Text(
                            text = "S/ ${"%.2f".format(total)}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFD97706)
                        )
                    }

                    // Mensaje de validación si faltan datos
                    if (mensajeError.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = mensajeError,
                            color = Color(0xFFD32F2F),
                            fontSize = 12.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // =============================================
                    // BOTÓN CONFIRMAR PEDIDO
                    // =============================================
                    Button(
                        onClick = {
                            if (nombreCliente.isBlank()) {
                                mensajeError = "Por favor ingrese el nombre del cliente."
                            } else {
                                mensajeError = ""
                                onConfirmarPedido()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2E7D32) // Verde confirmación
                        )
                    ) {
                        Text(
                            text = "CONFIRMAR PEDIDO",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}