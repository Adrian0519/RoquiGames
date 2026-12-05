package com.example.myapplication.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.Sesion
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.ui.res.stringResource
import com.example.myapplication.R

@Composable
fun PerfilScreen(
    modifier: Modifier = Modifier,
    onCrearJuego: () -> Unit = {},
    onAnadirEjemplares: () -> Unit = {},
    onUsuarios: () -> Unit = {},
    onCrearEmpleado: () -> Unit = {}
) {
    val usuario = Sesion.usuario

    Column(modifier = modifier.fillMaxSize().padding(20.dp)) {
        Text(stringResource(R.string.perfil_titulo), style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(16.dp))

        Text(stringResource(R.string.perfil_hola, usuario?.nick ?: ""), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(R.string.perfil_rol, usuario?.rol ?: ""), color = MaterialTheme.colorScheme.onSurfaceVariant)

        Spacer(modifier = Modifier.height(24.dp))

        if (Sesion.esPersonal) {
            Text(stringResource(R.string.perfil_gestion), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onCrearJuego, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.perfil_crear_juego))
            }
            Button(onClick = onAnadirEjemplares, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.perfil_anadir_ejemplares))
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        if (Sesion.esAdmin) {
            Text(stringResource(R.string.perfil_administracion), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onUsuarios, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.perfil_usuarios))
            }
            Button(onClick = onCrearEmpleado, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.perfil_crear_empleado))
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        OutlinedButton(onClick = { Sesion.cerrar() }) {
            Text(stringResource(R.string.perfil_cerrar_sesion))
        }
    }
}