package com.example.myapplication.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TarjetaPrecio(
    etiqueta: String,
    precio: String,
    textoBoton: String,
    activo: Boolean,
    mostrarBoton: Boolean = true,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(etiqueta, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(precio, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            if (mostrarBoton) {
                Button(onClick = onClick, enabled = activo, modifier = Modifier.fillMaxWidth()) {
                    Text(textoBoton)
                }
            }
        }
    }
}

@Preview
@Composable
private fun TarjetaPrecioPreview() {
    TarjetaPrecio(
        etiqueta = "COMPRA",
        precio = "35,00 €",
        textoBoton = "Comprar",
        activo = true
    )
}