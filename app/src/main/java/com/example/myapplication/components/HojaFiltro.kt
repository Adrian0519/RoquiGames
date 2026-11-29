

package com.example.myapplication.components

import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField

// Hoja que sube desde abajo con las opciones del filtro abierto
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HojaFiltro(
    filtro: String,
    plataformas: List<String>,
    generos: List<String>,
    plataformasMarcadas: Set<String>,
    generosMarcados: Set<String>,
    modalidad: String?,
    precioMax: String,
    onPrecioMaxChange: (String) -> Unit,
    onPlataformaClick: (String) -> Unit,
    onGeneroClick: (String) -> Unit,
    onModalidadClick: (String?) -> Unit,
    onLimpiar: () -> Unit,
    onAplicar: () -> Unit,
    onCerrar: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onCerrar) {
        Column(modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 24.dp)) {
            when (filtro) {
                "plataforma" -> {
                    TituloHoja(R.string.filtros_plataforma)
                    ListaCasillas(plataformas, plataformasMarcadas, onPlataformaClick)
                }
                "genero" -> {
                    TituloHoja(R.string.filtros_genero)
                    ListaCasillas(generos, generosMarcados, onGeneroClick)
                }
                "precio" -> {
                    TituloHoja(R.string.filtros_precio)
                    OutlinedTextField(
                        value = precioMax,
                        onValueChange = onPrecioMaxChange,
                        label = { Text(stringResource(R.string.filtros_precio_max)) },
                        singleLine = true,
                        // Teclado numérico
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                else -> {
                    TituloHoja(R.string.filtros_modalidad)
                    // null = todas; "compra" y "alquiler" son los valores que espera la API
                    OpcionUnica(stringResource(R.string.filtros_todas), modalidad == null) { onModalidadClick(null) }
                    OpcionUnica(stringResource(R.string.filtros_compra), modalidad == "compra") { onModalidadClick("compra") }
                    OpcionUnica(stringResource(R.string.filtros_alquiler), modalidad == "alquiler") { onModalidadClick("alquiler") }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onLimpiar) {
                    Text(stringResource(R.string.filtros_limpiar))
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = onAplicar) {
                    Text(stringResource(R.string.filtros_aplicar))
                }
            }
        }
    }
}

@Composable
private fun TituloHoja(@StringRes texto: Int) {
    Text(
        stringResource(texto),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

// Lista con casillas: se pueden marcar varias
@Composable
private fun ListaCasillas(
    opciones: List<String>,
    marcadas: Set<String>,
    onClick: (String) -> Unit
) {
    LazyColumn(modifier = Modifier.heightIn(max = 400.dp)) {
        items(opciones) { opcion ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(opcion) }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = opcion in marcadas, onCheckedChange = { onClick(opcion) })
                Text(opcion)
            }
        }
    }
}

// Opción con círculo: solo se puede elegir una
@Composable
private fun OpcionUnica(texto: String, seleccionada: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = seleccionada, onClick = onClick)
        Text(texto)
    }
}