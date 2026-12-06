package com.example.myapplication.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.components.TarjetaCatalogo
import com.example.myapplication.components.BarraBusqueda
import com.example.myapplication.data.model.Juego
import com.example.myapplication.R
import com.example.myapplication.components.BarraFiltros
import com.example.myapplication.components.HojaFiltro
import com.example.myapplication.components.MensajeError
import com.example.myapplication.viewmodel.CatalogoViewModel

@Composable
fun CatalogoScreen(
    modifier: Modifier = Modifier,
    onJuegoClick: (Int) -> Unit = {},
    viewModel: CatalogoViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.cargarJuegos()
    }
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Text(
                    stringResource(R.string.catalogo_titulo),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    stringResource(R.string.catalogo_subtitulo),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                BarraBusqueda(
                    texto = uiState.busqueda,
                    onTextoChange = { viewModel.cambiarBusqueda(it) }
                )
                Spacer(modifier = Modifier.height(12.dp))
                BarraFiltros(
                    numPlataformas = uiState.plataformasMarcadas.size,
                    numGeneros = uiState.generosMarcados.size,
                    modalidad = uiState.modalidad,
                    precioMax = uiState.precioMax,
                    onFiltroClick = { viewModel.abrirFiltro(it) }
                )
                Spacer(modifier = Modifier.height(8.dp))
                MensajeError(error = uiState.error, errorRes = uiState.errorRes)
            }
        }

        if (uiState.cargando) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }

        if (!uiState.cargando && uiState.juegos.isEmpty() && uiState.error == null && uiState.errorRes == null) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    stringResource(R.string.catalogo_sin_resultados),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            }
        }

        items(uiState.juegos) { juego ->
            TarjetaCatalogo(juego, onClick = { onJuegoClick(juego.id) })
        }
    }

    uiState.filtroAbierto?.let { filtro ->
        HojaFiltro(
            filtro = filtro,
            plataformas = uiState.plataformas,
            generos = uiState.generos,
            plataformasMarcadas = uiState.plataformasMarcadas,
            generosMarcados = uiState.generosMarcados,
            modalidad = uiState.modalidad,
            precioMax = uiState.precioMax,
            onPrecioMaxChange = { viewModel.cambiarPrecioMax(it) },
            onPlataformaClick = { viewModel.alternarPlataforma(it) },
            onGeneroClick = { viewModel.alternarGenero(it) },
            onModalidadClick = { viewModel.cambiarModalidad(it) },
            onLimpiar = { viewModel.limpiarFiltros() },
            onAplicar = { viewModel.aplicarFiltros() },
            onCerrar = { viewModel.aplicarFiltros() }
        )
    }
}


