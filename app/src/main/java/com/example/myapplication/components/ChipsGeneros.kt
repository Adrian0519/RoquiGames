package com.example.myapplication.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ChipsGeneros(generos: List<String>) {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        generos.forEach { genero ->
            SuggestionChip(onClick = {}, label = { Text(genero) })
        }
    }
}

@Preview
@Composable
private fun ChipsGenerosPreview() {
    ChipsGeneros(listOf("Aventura", "Rol (RPG)", "Acción"))
}