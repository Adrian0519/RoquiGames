package com.example.myapplication.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.data.model.LineaCarrito
import com.example.myapplication.data.model.formatearPrecio

@Composable
fun FilaCarrito(
    linea: LineaCarrito,
    onQuitar: () -> Unit,
    onMenosDias: () -> Unit,
    onMasDias: () -> Unit
) {
    val esAlquiler = linea.tipo == "ALQUILER"
    val subtotal = if (esAlquiler) linea.precio * linea.dias else linea.precio

    Card(shape = RoundedCornerShape(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = linea.imagen,
                contentDescription = linea.titulo,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(width = 60.dp, height = 80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF2B3A55))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(linea.titulo, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 2)
                Text(linea.plataforma, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(modifier = Modifier.height(4.dp))

                if (esAlquiler) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(stringResource(R.string.carrito_alquiler), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        TextButton(onClick = onMenosDias, enabled = linea.dias > 1) { Text("−") }
                        Text(stringResource(R.string.carrito_dias, linea.dias), style = MaterialTheme.typography.bodyMedium)
                        TextButton(onClick = onMasDias) { Text("+") }
                    }
                } else {
                    Text(stringResource(R.string.carrito_compra), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(formatearPrecio(subtotal) ?: "", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                TextButton(onClick = onQuitar) { Text(stringResource(R.string.carrito_quitar)) }
            }
        }
    }
}