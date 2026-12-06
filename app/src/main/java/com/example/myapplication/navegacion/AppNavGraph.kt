package com.example.myapplication.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.myapplication.data.Sesion
import com.example.myapplication.screens.AnadirEjemplarScreen
import com.example.myapplication.screens.CarritoScreen
import com.example.myapplication.screens.CatalogoScreen
import com.example.myapplication.screens.CrearJuegoScreen
import com.example.myapplication.screens.DetalleScreen
import com.example.myapplication.screens.InicioScreen
import com.example.myapplication.screens.LoginScreen
import com.example.myapplication.screens.PerfilScreen
import com.example.myapplication.screens.RegistroScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.INICIO,
        modifier = modifier
    ) {
        composable(Routes.INICIO) {
            InicioScreen(
                onJuegoClick = { id -> navController.navigate(Routes.detalle(id)) },
                onVerCatalogo = { navController.irAPestana(Routes.CATALOGO) }
            )
        }
        composable(Routes.CATALOGO) {
            CatalogoScreen(onJuegoClick = { id -> navController.navigate(Routes.detalle(id)) })
        }
        composable(Routes.CARRITO) { CarritoScreen() }
        composable(Routes.PERFIL) {
            if (Sesion.usuario == null) {
                LoginScreen(
                    onIrARegistro = { navController.navigate(Routes.REGISTRO) }
                )
            } else {
                PerfilScreen(
                    onCrearJuego = { navController.navigate(Routes.CREAR_JUEGO) },
                    onAnadirEjemplares = { navController.irAPestana(Routes.CATALOGO) },
                    onCrearEmpleado = { navController.navigate(Routes.CREAR_EMPLEADO) }
                )
            }
        }

        composable(Routes.REGISTRO) {
            RegistroScreen(
                onIrALogin = { navController.popBackStack() },
                onRegistrado = { navController.popBackStack() }
            )
        }

        composable(Routes.CREAR_JUEGO) {
            CrearJuegoScreen(onVolver = { navController.popBackStack() })
        }

        composable(Routes.CREAR_EMPLEADO) {
            RegistroScreen(
                paraEmpleado = true,
                onRegistrado = { navController.popBackStack() }
            )
        }

        composable(
            Routes.DETALLE,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entrada ->
            val id = entrada.arguments?.getInt("id") ?: 0
            DetalleScreen(
                id = id,
                onVolver = { navController.popBackStack() },
                onIrALogin = { navController.irAPestana(Routes.PERFIL) },
                onIrACarrito = { navController.irAPestana(Routes.CARRITO) },
                onAnadirEjemplar = { navController.navigate(Routes.anadirEjemplar(id)) }
            )
        }

        composable(
            Routes.ANADIR_EJEMPLAR,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entrada ->
            val id = entrada.arguments?.getInt("id") ?: 0
            AnadirEjemplarScreen(id = id, onVolver = { navController.popBackStack() })
        }


    }
}