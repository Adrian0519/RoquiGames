package com.example.myapplication.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.R
import com.example.myapplication.components.CampoTexto
import com.example.myapplication.components.ChipsSeleccion
import com.example.myapplication.components.MensajeError
import com.example.myapplication.viewmodel.CrearJuegoViewModel

@Composable
fun CrearJuegoScreen(
    onVolver: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CrearJuegoViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // Cuando la API confirma que se ha creado, volvemos al Perfil
    LaunchedEffect(uiState.creado) {
        if (uiState.creado) onVolver()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        IconButton(onClick = onVolver) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.detalle_volver))
        }

        Text(stringResource(R.string.crear_titulo), style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto(uiState.codigo, { viewModel.cambiarCodigo(it) }, stringResource(R.string.crear_codigo))
        CampoTexto(uiState.titulo, { viewModel.cambiarTitulo(it) }, stringResource(R.string.crear_nombre))
        CampoTexto(uiState.descripcion, { viewModel.cambiarDescripcion(it) }, stringResource(R.string.crear_descripcion))
        CampoTexto(uiState.anio, { viewModel.cambiarAnio(it) }, stringResource(R.string.crear_anio), teclado = KeyboardType.Number)

        // Plataforma: se elige UNA
        Text(stringResource(R.string.crear_plataforma), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        ChipsSeleccion(uiState.plataformas, setOfNotNull(uiState.plataforma)) { viewModel.elegirPlataforma(it) }
        Spacer(modifier = Modifier.height(12.dp))

        // Géneros: se pueden marcar VARIOS
        Text(stringResource(R.string.crear_generos), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        ChipsSeleccion(uiState.generos, uiState.generosMarcados) { viewModel.alternarGenero(it) }
        Spacer(modifier = Modifier.height(12.dp))

        // Venta: interruptor y, si está activo, su precio
        Interruptor(stringResource(R.string.crear_se_vende), uiState.disponibleCompra) { viewModel.cambiarDisponibleCompra(it) }
        if (uiState.disponibleCompra) {
            CampoTexto(uiState.precioCompra, { viewModel.cambiarPrecioCompra(it) }, stringResource(R.string.crear_precio_compra), teclado = KeyboardType.Decimal)
        }

        // Alquiler: lo mismo
        Interruptor(stringResource(R.string.crear_se_alquila), uiState.disponibleAlquiler) { viewModel.cambiarDisponibleAlquiler(it) }
        if (uiState.disponibleAlquiler) {
            CampoTexto(uiState.precioAlquiler, { viewModel.cambiarPrecioAlquiler(it) }, stringResource(R.string.crear_precio_alquiler), teclado = KeyboardType.Decimal)
        }

        Spacer(modifier = Modifier.height(8.dp))
        MensajeError(error = uiState.error, errorRes = uiState.errorRes)

        // Mismo botón que "Confirmar pedido": se desactiva mientras envía
        Button(
            onClick = { viewModel.crear() },
            enabled = !uiState.cargando,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (uiState.cargando) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            } else {
                Text(stringResource(R.string.crear_boton))
            }
        }
    }
}

// Fila con un interruptor (Switch) y su texto
@Composable
private fun Interruptor(texto: String, activo: Boolean, onCambio: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Switch(checked = activo, onCheckedChange = onCambio)
        Spacer(modifier = Modifier.width(12.dp))
        Text(texto)
    }
}