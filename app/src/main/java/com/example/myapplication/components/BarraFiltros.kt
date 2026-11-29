
package com.example.myapplication.components

import androidx.annotation.StringRes
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.R

// Fila de chips bajo el buscador; cada uno abre su hoja
@Composable
fun BarraFiltros(
    numPlataformas: Int,
    numGeneros: Int,
    modalidad: String?,
    precioMax: String,
    onFiltroClick: (String) -> Unit
) {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ChipFiltro(
            texto = textoConContador(R.string.filtros_plataforma, numPlataformas),
            activo = numPlataformas > 0,
            onClick = { onFiltroClick("plataforma") }
        )
        ChipFiltro(
            texto = textoConContador(R.string.filtros_genero, numGeneros),
            activo = numGeneros > 0,
            onClick = { onFiltroClick("genero") }
        )
        ChipFiltro(
            texto = when (modalidad) {
                "compra" -> stringResource(R.string.filtros_compra)
                "alquiler" -> stringResource(R.string.filtros_alquiler)
                else -> stringResource(R.string.filtros_modalidad)
            },
            activo = modalidad != null,
            onClick = { onFiltroClick("modalidad") }
        )
        ChipFiltro(
            texto = if (precioMax.isNotBlank()) stringResource(R.string.filtros_hasta, precioMax)
            else stringResource(R.string.filtros_precio),
            activo = precioMax.isNotBlank(),
            onClick = { onFiltroClick("precio") }
        )
    }
}

// Plataforma si no hay nada marcado, plataforma (2) si hay 2
@Composable
private fun textoConContador(@StringRes nombre: Int, cantidad: Int): String {
    val texto = stringResource(nombre)
    return if (cantidad > 0) stringResource(R.string.filtros_contador, texto, cantidad) else texto
}

@Composable
private fun ChipFiltro(texto: String, activo: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = activo,
        onClick = onClick,
        label = { Text(texto) },
        trailingIcon = { Icon(Icons.Filled.ArrowDropDown, contentDescription = null) }
    )
}