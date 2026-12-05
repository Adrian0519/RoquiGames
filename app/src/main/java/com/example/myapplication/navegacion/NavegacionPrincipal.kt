package com.example.myapplication.navegacion

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.Sesion

data class Pestana(val ruta: String, val titulo: String, val icono: ImageVector)

val pestanas = listOf(
    Pestana(Routes.INICIO, "Inicio", Icons.Filled.Home),
    Pestana(Routes.CATALOGO, "Catálogo", Icons.AutoMirrored.Filled.List),
    Pestana(Routes.CARRITO, "Carrito", Icons.Filled.ShoppingCart),
    Pestana(Routes.PERFIL, "Perfil", Icons.Filled.Person)
)

@Composable
fun NavegacionPrincipal() {
    val navController = rememberNavController()
    val rutaActual = navController.currentBackStackEntryAsState().value?.destination?.route
    val pestanasVisibles = if (Sesion.esPersonal) {
        pestanas.filter { it.ruta != Routes.CARRITO }
    } else {
        pestanas
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                pestanasVisibles.forEach { pestana ->
                    NavigationBarItem(
                        selected = rutaActual == pestana.ruta,
                        onClick = { navController.irAPestana(pestana.ruta) },
                        icon = { Icon(pestana.icono, contentDescription = pestana.titulo) },
                        label = { Text(pestana.titulo) }
                    )
                }
            }
        }
    )     { innerPadding ->
        AppNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}