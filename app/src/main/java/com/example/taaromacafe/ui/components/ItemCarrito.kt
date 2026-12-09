package com.example.taaromacafe.ui.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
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
// COMPONENTE REUTILIZABLE: ItemCarrito
// =========================================================
//
// Representa visualmente un elemento dentro de la lista
// del carrito de compras.
//
// Recibe:
// - item: El objeto CartItem con su producto y cantidad.
// - onAumentar: Función lambda al pulsar el botón '+'
// - onDisminuir: Función lambda al pulsar el botón '-'
// - onEliminar: Función lambda al pulsar el botón de eliminar 'X'
//
@Composable
fun ItemCarrito(
    item: CartItem,
    onAumentar: () -> Unit,
    onDisminuir: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Columna con detalles del producto y subtotal
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.producto.nombre,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3E2723)
                )

                Text(
                    text = "Precio: S/ ${"%.2f".format(item.producto.precio)}",
                    fontSize = 13.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Subtotal con formato de dos decimales
                Text(
                    text = "Subtotal: S/ ${"%.2f".format(item.subtotal)}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFD97706)
                )
            }

            // Controles de cantidad: Botón '-', Cantidad, Botón '+'
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Botón Disminuir (-)
                OutlinedButton(
                    onClick = onDisminuir,
                    shape = CircleShape,
                    modifier = Modifier.size(34.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                ) {
                    Text(text = "-", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                // Texto que muestra la cantidad actual
                Text(
                    text = " ${item.cantidad} ",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3E2723)
                )

                // Botón Aumentar (+)
                OutlinedButton(
                    onClick = onAumentar,
                    shape = CircleShape,
                    modifier = Modifier.size(34.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                ) {
                    Text(text = "+", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Botón Eliminar (X) tal como se implementó en Laboratorio 4 de clase
                IconButton(
                    onClick = onEliminar,
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color(0xFFFFEBEE), CircleShape)
                ) {
                    Text(
                        text = "✕",
                        color = Color(0xFFD32F2F),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}