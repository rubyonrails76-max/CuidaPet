package com.example.cuidapet.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cuidapet.ui.screens.*
import com.example.cuidapet.ui.viewmodel.AuthViewModel
import com.example.cuidapet.ui.viewmodel.PetsViewModel
import com.example.cuidapet.ui.viewmodel.PublicarMascotaViewModel
import com.example.cuidapet.domain.model.Mascota
import com.google.gson.Gson

sealed class Routes(val route: String) {
    object Login : Routes("login")
    object Register : Routes("register")
    object Home : Routes("home")
    object Publicar : Routes("publicar")
    object DetalleMascota : Routes("detalle_mascota")
    object SeleccionarUbicacion : Routes("seleccionar_ubicacion")
}

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val petsViewModel: PetsViewModel = viewModel()
    val publicarVM: PublicarMascotaViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.Login.route
    ) {

        // LOGIN
        composable(Routes.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.Home.route) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                },
                onGoRegister = {
                    navController.navigate(Routes.Register.route)
                }
            )
        }

        // REGISTRO
        composable(Routes.Register.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onRegisterSuccess = {
                    navController.navigate(Routes.Home.route) {
                        popUpTo(Routes.Register.route) { inclusive = true }
                    }
                }
            )
        }

        // HOME
        composable(Routes.Home.route) {
            HomeScreen(
                petsViewModel = petsViewModel,
                onPublicarClick = {
                    navController.navigate(Routes.Publicar.route)
                },
                onMascotaClick = { mascota ->
                    val json = Gson().toJson(mascota)
                    navController.navigate("${Routes.DetalleMascota.route}/$json")
                }
            )
        }

        // PUBLICAR MASCOTA
        composable(Routes.Publicar.route) {
            PublicarMascotaScreen(
                petsViewModel = petsViewModel,
                publicarVM = publicarVM,
                navController = navController,
                onFinish = { navController.popBackStack() },
                onSeleccionarUbicacion = {
                    navController.navigate(Routes.SeleccionarUbicacion.route)
                }
            )
        }

        // SELECCIONAR UBICACIÓN
        composable(Routes.SeleccionarUbicacion.route) {
            SeleccionarUbicacionScreen(
                navController = navController,
                onSeleccionarUbicacion = { lat, lng ->
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("ubicacion", lat to lng)

                    navController.popBackStack()


        }
            )
        }

        // DETALLE MASCOTA
        composable(
            route = Routes.DetalleMascota.route + "/{mascota}",
            arguments = listOf(
                navArgument("mascota") { type = NavType.StringType }
            )
        ) { backStack ->
            val mascotaJson = backStack.arguments?.getString("mascota")!!
            val mascota = Gson().fromJson(mascotaJson, Mascota::class.java)

            MascotaDetailScreen(
                mascota = mascota,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
