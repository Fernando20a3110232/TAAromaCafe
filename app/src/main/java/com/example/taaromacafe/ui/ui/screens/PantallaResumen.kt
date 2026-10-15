package com.example.taaromacafe.ui.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taaromacafe.model.CartItem

// =========================================================
// PANTALLA: PantallaResumen
// =========================================================
//
// Muestra el comprobante o resumen visual del pedido una vez
// confirmado por el cliente.
//
// Utiliza la estructura enseñada en clase por el profesor:
// - Column con verticalScroll()
// - Tarjeta con .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
// - Resumen de cliente, mesa,metodo de pago y totales.

@Composable
fun PantallaResumen(
    nombreCliente: String,
    mesa: String,
    metodoPago: String,
    items: List<CartItem>,
    pedidoConfirmado: Boolean,
    onNuevoPedido: () -> Unit,
    modifier: Modifier = Modifier
) {
    val total = items.sumOf { it.subtotal }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Resumen del Pedido",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E2723)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (!pedidoConfirmado || items.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Aún no se ha confirmado ningún pedido.",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB78103)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Agrega productos desde el menú y presiona 'Confirmar Pedido' en la pestaña Carrito.",
                        fontSize = 13.sp,
                        color = Color.DarkGray
                    )
                }
            }
        } else {
            // =================================================
            // TARJETA DEL RESUMEN VISUAL
            // Con borde redondeado como en los laboratorios
            // =================================================
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color(0xFFBCAAA4),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(16.dp)
            ) {
                Text(
                    text = "☕ AROMA CAFÉ — TICKET DE MESA",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4A2C17)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Cliente: $nombreCliente",
                    fontSize = 15.sp,
                    color = Color(0xFF263238)
                )

                Text(
                    text = "Ubicación: $mesa",
                    fontSize = 15.sp,
                    color = Color(0xFF263238)
                )

                Text(
                    text = "Método de Pago: $metodoPago",
                    fontSize = 15.sp,
                    color = Color(0xFF263238)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Detalle de Productos:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Lista de cada producto con su subtotal
                items.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${item.cantidad}x ${item.producto.nombre}",
                            fontSize = 14.sp,
                            color = Color(0xFF3E2723)
                        )
                        Text(
                            text = "S/ ${"%.2f".format(item.subtotal)}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Total a pagar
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

                Spacer(modifier = Modifier.height(12.dp))

                // Estado del pedido (RF-10)
                Text(
                    text = "Estado: ⏳ Pendiente (Enviado a barra)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onNuevoPedido,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4A2C17)
                )
            ) {
                Text(
                    text = "Volver al Menú / Nuevo Pedido",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}