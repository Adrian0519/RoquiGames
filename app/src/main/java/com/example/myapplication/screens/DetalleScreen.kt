package com.example.myapplication.screens

import androidx.compose.material3.SnackbarDuration
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.components.BotonEnviar
import com.example.myapplication.components.ChipsGeneros
import com.example.myapplication.components.MensajeError
import com.example.myapplication.components.TarjetaPrecio
import com.example.myapplication.data.Sesion
import com.example.myapplication.data.model.MostrarVideojuegoDTO
import com.example.myapplication.data.model.formatearPrecio
import com.example.myapplication.data.model.urlImagen
import com.example.myapplication.viewmodel.DetalleViewModel
import kotlinx.coroutines.launch

@Composable
fun DetalleScreen(
    id: Int,
    onVolver: () -> Unit,
    onIrALogin: () -> Unit = {},
    onIrACarrito: () -> Unit = {},
    modifier: Modifier = Modifier,
    onAnadirEjemplar: () -> Unit = {},
    viewModel: DetalleViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val avisos = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val textoAnadido = stringResource(R.string.carrito_anadido)
    val textoVer = stringResource(R.string.carrito_ver)

    val alPulsar: (String) -> Unit = { tipo ->
        if (viewModel.anadirAlCarrito(tipo)) {
            scope.launch {
                val resultado = avisos.showSnackbar(textoAnadido, actionLabel = textoVer, duration = SnackbarDuration.Short)
                if (resultado == SnackbarResult.ActionPerformed) onIrACarrito()
            }
        } else {
            onIrALogin()
        }
    }

    LaunchedEffect(id) {
        viewModel.cargar(id)
    }
    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            IconButton(onClick = onVolver) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.detalle_volver))
            }

            MensajeError(error = uiState.error, errorRes = uiState.errorRes)

            if (uiState.cargando) {
                Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            uiState.juego?.let { juego ->
                ContenidoDetalle(juego, alPulsar)
                if (Sesion.esPersonal) {
                    Spacer(modifier = Modifier.height(20.dp))
                    BotonEnviar(stringResource(R.string.ejemplar_titulo), false, onAnadirEjemplar)
                }
            }
        }
        SnackbarHost(avisos, modifier = Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
private fun ContenidoDetalle(juego: MostrarVideojuegoDTO, alPulsar: (String) -> Unit) {
    val hayExistencias = juego.existencias > 0
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
    ) { AsyncImage(
            model = urlImagen(juego.imagen),
            contentDescription = juego.titulo,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )
    }

    Spacer(modifier = Modifier.height(20.dp))

    Text(juego.titulo, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

    Spacer(modifier = Modifier.height(4.dp))

    Text(
        if (juego.anioLanzamiento != null)
            stringResource(R.string.detalle_plataforma_anio, juego.plataforma, juego.anioLanzamiento)
        else juego.plataforma,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Spacer(modifier = Modifier.height(12.dp))

    ChipsGeneros(juego.generos)

    Spacer(modifier = Modifier.height(20.dp))

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        TarjetaPrecio(
            etiqueta = stringResource(R.string.detalle_compra),
            precio = when {
                !juego.disponibleCompra -> stringResource(R.string.detalle_no_disponible)
                !hayExistencias -> stringResource(R.string.detalle_agotado)
                else -> formatearPrecio(juego.precioCompra) ?: "—"
            },
            textoBoton = stringResource(R.string.detalle_comprar),
            activo = juego.disponibleCompra && hayExistencias,
            mostrarBoton = !Sesion.esPersonal,
            onClick = { alPulsar("COMPRA") },
            modifier = Modifier.weight(1f)
        )
        TarjetaPrecio(
            etiqueta = stringResource(R.string.detalle_alquiler),
            precio = when {
                !juego.disponibleAlquiler -> stringResource(R.string.detalle_no_disponible)
                !hayExistencias -> stringResource(R.string.detalle_agotado)
                else -> stringResource(R.string.detalle_precio_dia, formatearPrecio(juego.precioAlquiler) ?: "—")
            },
            textoBoton = stringResource(R.string.detalle_alquilar),
            activo = juego.disponibleAlquiler && hayExistencias,
            mostrarBoton = !Sesion.esPersonal,
            onClick = { alPulsar("ALQUILER") },
            modifier = Modifier.weight(1f)
        )
    }

    Spacer(modifier = Modifier.height(24.dp))

    Text(stringResource(R.string.detalle_descripcion), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
    Text(juego.descripcion ?: "", style = MaterialTheme.typography.bodyMedium)
}