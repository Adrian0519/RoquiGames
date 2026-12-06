package com.example.myapplication.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myapplication.components.JuegoDestacado
import com.example.myapplication.data.model.Juego
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.R
import com.example.myapplication.components.CarruselJuegos
import com.example.myapplication.components.LogoRoqui
import com.example.myapplication.components.MensajeError
import com.example.myapplication.viewmodel.InicioViewModel

@Composable
fun InicioScreen(
    modifier: Modifier = Modifier,
    onJuegoClick: (Int) -> Unit = {},
    onVerCatalogo: () -> Unit = {},
    viewModel: InicioViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.cargar()
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Row(verticalAlignment = Alignment.Bottom) {
            LogoRoqui()
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(stringResource(R.string.inicio_subtitulo), style = MaterialTheme.typography.bodyLarge)
        Text(
            stringResource(R.string.inicio_titulo),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        MensajeError(error = uiState.error, errorRes = uiState.errorRes)

        if (uiState.cargando) {
            Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        uiState.destacado?.let { juego ->
            JuegoDestacado(
                titulo = juego.titulo,
                plataforma = juego.plataforma,
                precioCompra = juego.precioCompra,
                precioAlquiler = juego.precioAlquiler ?: "—",
                imagen = juego.imagen,
                onClick = { onJuegoClick(juego.id) }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        CarruselJuegos(
            titulo = stringResource(R.string.inicio_recien_llegados),
            juegos = uiState.recienLlegados,
            textoEnlace = stringResource(R.string.inicio_ver_catalogo),
            onEnlaceClick = onVerCatalogo,
            onJuegoClick = onJuegoClick
        )
    }
}

