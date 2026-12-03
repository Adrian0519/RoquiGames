package com.example.myapplication.screens

import androidx.compose.foundation.layout.Arrangement
import com.example.myapplication.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.components.FilaCarrito
import com.example.myapplication.data.Carrito
import com.example.myapplication.viewmodel.CarritoViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import com.example.myapplication.components.MensajeError
import com.example.myapplication.data.model.PedidoRespuestaDTO
import com.example.myapplication.data.model.formatearPrecio

@Composable
fun CarritoScreen(
    modifier: Modifier = Modifier,
    viewModel: CarritoViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()
    val lineas = Carrito.lineas

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            stringResource(R.string.carrito_titulo),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        val pedido = uiState.pedidoHecho

        if (pedido != null) {
            ResumenPedido(pedido = pedido, onAceptar = { viewModel.cerrarResumen() })
        } else if (lineas.isEmpty()) {
            // Caso 2: carrito vacío
            Text(
                stringResource(R.string.carrito_vacio),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                stringResource(R.string.carrito_vacio_sub),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(lineas, key = { it.idLinea }) { linea ->
                    FilaCarrito(
                        linea = linea,
                        onQuitar = { viewModel.quitar(linea.idLinea) },
                        onMenosDias = { viewModel.cambiarDias(linea.idLinea, linea.dias - 1) },
                        onMasDias = { viewModel.cambiarDias(linea.idLinea, linea.dias + 1) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))

            MensajeError(error = uiState.error, errorRes = uiState.errorRes)



            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    stringResource(R.string.carrito_total),
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    formatearPrecio(Carrito.total()) ?: "",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { viewModel.confirmar() },
                enabled = !uiState.cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (uiState.cargando) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                } else {
                    Text(stringResource(R.string.carrito_confirmar))
                }
            }
        }
    }
}

@Composable
private fun ResumenPedido(pedido: PedidoRespuestaDTO, onAceptar: () -> Unit) {

    Text(
        stringResource(R.string.pedido_hecho_titulo),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )
    Text(
        stringResource(R.string.pedido_hecho_numero, pedido.idPedido),
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Spacer(modifier = Modifier.height(16.dp))

    pedido.lineas.forEach { linea ->
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(linea.nombreVideojuego, fontWeight = FontWeight.SemiBold)
                Text(
                    "${linea.tipo} · ${linea.codigoEjemplar}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(formatearPrecio(linea.precio) ?: "")
        }
    }

    Spacer(modifier = Modifier.height(12.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(stringResource(R.string.carrito_total), style = MaterialTheme.typography.titleLarge)
        Text(
            formatearPrecio(pedido.importeTotal) ?: "",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }

    Spacer(modifier = Modifier.height(20.dp))

    Button(onClick = onAceptar, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.pedido_aceptar))
    }
}