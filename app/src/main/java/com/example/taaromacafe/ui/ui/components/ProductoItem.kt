package com.example.taaromacafe.ui.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.taaromacafe.model.Producto

// =========================================================
// COMPONENTE REUTILIZABLE: ProductoItem
// =========================================================
//
// Representa visualmente una tarjeta (Card) de un producto del menú.
//
// Recibe:
// - producto: Datos del producto que se van a mostrar.
// - onAgregar: Función lambda que se ejecuta cuando el usuario
//              presiona el botón "Agregar".
//
@Composable
fun ProductoItem(
    producto: Producto,
    onAgregar: (Producto) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // Fila superior: Nombre de producto y categoría
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = producto.nombre,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3E2723)
                )

                // Etiqueta de la categoría
                Box(
                    modifier = Modifier
                        .background(
                            color = Color(0xFFF5EBE1),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = producto.categoria,
                        fontSize = 11.sp,
                        color = Color(0xFF795548),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Descripción del producto
            Text(
                text = producto.descripcion,
                fontSize = 13.sp,
                color = Color.Gray,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Fila inferior: Precio en soles y Botón de Agregar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Formato con dos decimales tal como enseñó el docente: "S/ %.2f".format(...)
                Text(
                    text = "S/ ${"%.2f".format(producto.precio)}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD97706)
                )

                Button(
                    onClick = { onAgregar(producto) },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4A2C17)
                    )
                ) {
                    Text(
                        text = "+ Agregar",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}