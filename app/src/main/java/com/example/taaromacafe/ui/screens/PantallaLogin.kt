package com.example.taaromacafe.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taaromacafe.data.AuthService
import com.example.taaromacafe.model.Usuario

@Composable
fun PantallaLogin(
    onLoginExitoso: (Usuario) -> Unit,
    onEntrarComoInvitado: (String) -> Unit = {}
) {
    var esRegistro by remember { mutableStateOf(false) }
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var clave by remember { mutableStateOf("") }
    var rolSeleccionado by remember { mutableStateOf("cliente") }
    var cargando by remember { mutableStateOf(false) }
    var mensajeError by remember { mutableStateOf("") }
    var mostrarDialogoInvitado by remember { mutableStateOf(false) }
    var nombreInvitado by remember { mutableStateOf("") }
    var errorInvitado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFCFBF9))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "☕ Aroma Café",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4A2C17)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (esRegistro) "Crea tu cuenta para empezar" else "Inicia sesión para continuar",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val fondoLogin = if (!esRegistro) Color(0xFF4A2C17) else Color(0xFFF5EBE1)
                    val textoLogin = if (!esRegistro) Color.White else Color(0xFF4A2C17)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(fondoLogin, RoundedCornerShape(10.dp))
                            .clickable(enabled = !cargando) {
                                esRegistro = false
                                mensajeError = ""
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Iniciar Sesión",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = textoLogin
                        )
                    }

                    val fondoReg = if (esRegistro) Color(0xFF4A2C17) else Color(0xFFF5EBE1)
                    val textoReg = if (esRegistro) Color.White else Color(0xFF4A2C17)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(fondoReg, RoundedCornerShape(10.dp))
                            .clickable(enabled = !cargando) {
                                esRegistro = true
                                mensajeError = ""
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Registrarse",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = textoReg
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (esRegistro) {
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = {
                            nombre = it
                            mensajeError = ""
                        },
                        label = { Text("Nombre completo") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        singleLine = true,
                        enabled = !cargando
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

                OutlinedTextField(
                    value = correo,
                    onValueChange = {
                        correo = it
                        mensajeError = ""
                    },
                    label = { Text("Correo electrónico") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    enabled = !cargando
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = clave,
                    onValueChange = {
                        clave = it
                        mensajeError = ""
                    },
                    label = { Text("Contraseña (mín. 6 caracteres)") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    enabled = !cargando
                )

                if (esRegistro) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Selecciona tu rol:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("cliente" to "👤 Cliente", "barista" to "👨‍🍳 Barista").forEach { (valor, etiqueta) ->
                            val activo = rolSeleccionado == valor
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
                                    .clickable(enabled = !cargando) { rolSeleccionado = valor }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = etiqueta,
                                    fontSize = 13.sp,
                                    fontWeight = if (activo) FontWeight.Bold else FontWeight.Normal,
                                    color = if (activo) Color.White else Color.Black
                                )
                            }
                        }
                    }
                }

                if (mensajeError.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = mensajeError,
                        color = Color(0xFFD32F2F),
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (esRegistro && nombre.isBlank()) {
                            mensajeError = "Ingresa tu nombre completo."
                            return@Button
                        }
                        if (correo.isBlank() || !correo.contains("@")) {
                            mensajeError = "Ingresa un correo válido."
                            return@Button
                        }
                        if (clave.length < 6) {
                            mensajeError = "La contraseña debe tener al menos 6 caracteres."
                            return@Button
                        }

                        cargando = true
                        mensajeError = ""

                        if (esRegistro) {
                            AuthService.registrarUsuario(
                                nombre = nombre,
                                correo = correo,
                                clave = clave,
                                rol = rolSeleccionado,
                                onExito = { usuario ->
                                    cargando = false
                                    onLoginExitoso(usuario)
                                },
                                onError = { error ->
                                    cargando = false
                                    mensajeError = error
                                }
                            )
                        } else {
                            AuthService.iniciarSesion(
                                correo = correo,
                                clave = clave,
                                onExito = { usuario ->
                                    cargando = false
                                    onLoginExitoso(usuario)
                                },
                                onError = { error ->
                                    cargando = false
                                    mensajeError = error
                                }
                            )
                        }
                    },
                    enabled = !cargando,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A2C17))
                ) {
                    Text(
                        text = when {
                            cargando -> "CONECTANDO..."
                            esRegistro -> "CREAR CUENTA"
                            else -> "INICIAR SESIÓN"
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                TextButton(
                    onClick = {
                        esRegistro = !esRegistro
                        mensajeError = ""
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        text = if (esRegistro) {
                            "¿Ya tienes cuenta? Inicia sesión aquí"
                        } else {
                            "¿No tienes cuenta? Regístrate aquí"
                        },
                        fontSize = 12.sp,
                        color = Color(0xFF795548)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = {
                        errorInvitado = ""
                        mostrarDialogoInvitado = true
                    },
                    enabled = !cargando,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Continuar como Cliente Invitado",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF4A2C17)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Baristas: inicien sesión con su correo y contraseña.",
            fontSize = 11.sp,
            color = Color.Gray
        )
    }

    if (mostrarDialogoInvitado) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoInvitado = false },
            title = {
                Text(
                    text = "Cliente Invitado",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4A2C17)
                )
            },
            text = {
                Column {
                    Text(
                        text = "Ingresa tu nombre para identificar tus pedidos en mesa:",
                        fontSize = 13.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = nombreInvitado,
                        onValueChange = {
                            nombreInvitado = it
                            errorInvitado = ""
                        },
                        label = { Text("Tu nombre (ej. Fernando)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        singleLine = true
                    )
                    if (errorInvitado.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = errorInvitado,
                            color = Color(0xFFD32F2F),
                            fontSize = 12.sp
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (nombreInvitado.isBlank()) {
                            errorInvitado = "Por favor ingresa tu nombre."
                        } else {
                            mostrarDialogoInvitado = false
                            onEntrarComoInvitado(nombreInvitado.trim())
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A2C17))
                ) {
                    Text("Ingresar")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoInvitado = false }) {
                    Text("Cancelar", color = Color.Gray)
                }
            }
        )
    }
}