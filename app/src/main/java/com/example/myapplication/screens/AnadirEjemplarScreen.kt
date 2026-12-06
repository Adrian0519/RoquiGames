package com.example.myapplication.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.R
import com.example.myapplication.components.BotonEnviar
import com.example.myapplication.components.CampoTexto
import com.example.myapplication.components.MensajeError
import com.example.myapplication.viewmodel.AnadirEjemplarViewModel

@Composable
fun AnadirEjemplarScreen(
    id: Int,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AnadirEjemplarViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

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
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.detalle_volver)
            )
        }

        Text(
            stringResource(R.string.ejemplar_titulo),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto(
            uiState.codigo,
            { viewModel.cambiarCodigo(it) },
            stringResource(R.string.ejemplar_codigo)
        )
        CampoTexto(
            uiState.observaciones,
            { viewModel.cambiarObservaciones(it) },
            stringResource(R.string.ejemplar_observaciones)
        )

        Spacer(modifier = Modifier.height(8.dp))
        MensajeError(error = uiState.error, errorRes = uiState.errorRes)
        Spacer(modifier = Modifier.height(12.dp))

        BotonEnviar(stringResource(R.string.ejemplar_boton), uiState.cargando, { viewModel.anadir(id) })
    }
}