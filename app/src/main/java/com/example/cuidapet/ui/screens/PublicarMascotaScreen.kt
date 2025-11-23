package com.example.cuidapet.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.cuidapet.domain.model.Mascota
import com.example.cuidapet.ui.viewmodel.PetsViewModel
import com.example.cuidapet.ui.viewmodel.PublicarMascotaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PublicarMascotaScreen(
    petsViewModel: PetsViewModel,
    publicarVM: PublicarMascotaViewModel,
    navController: NavController,
    onFinish: () -> Unit,
    onSeleccionarUbicacion: () -> Unit
) {

    // Recuperar ubicación guardada en el NavController
    val savedState = navController.currentBackStackEntry?.savedStateHandle
    val ubicacion: Pair<Double, Double>? =
        savedState?.get<Pair<Double, Double>>("ubicacion")

    val nombre = publicarVM.nombre
    val descripcion = publicarVM.descripcion
    val tipo = publicarVM.tipo
    val fotoUri = publicarVM.fotoUri

    // Selector de imagen
    val launcherImagen = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        publicarVM.fotoUri.value = uri
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Publicar Mascota") },
                navigationIcon = {
                    IconButton(onClick = onFinish) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = nombre.value,
                onValueChange = { nombre.value = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = descripcion.value,
                onValueChange = { descripcion.value = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = tipo.value,
                onValueChange = { tipo.value = it },
                label = { Text("Tipo (Perro, Gato…)") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { launcherImagen.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Seleccionar imagen")
            }

            fotoUri.value?.let {
                AsyncImage(
                    model = it,
                    contentDescription = null,
                    modifier = Modifier.size(140.dp)
                )
            }

            Button(
                onClick = onSeleccionarUbicacion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Seleccionar ubicación")
            }

            Text(
                text = if (ubicacion == null)
                    "Ubicación: No seleccionada"
                else
                    "Ubicación: ${ubicacion.first}, ${ubicacion.second}",
                color = Color.Gray
            )

            // PUBLICAR
            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = fotoUri.value != null,
                onClick = {

                    val m = Mascota(
                        nombre = nombre.value,
                        descripcion = descripcion.value,
                        tipo = tipo.value,
                        fotoUrl = "",
                        latitud = ubicacion?.first,
                        longitud = ubicacion?.second
                    )

                    petsViewModel.agregarConFoto(
                        mascota = m,
                        fotoUri = fotoUri.value!!,
                        onDone = {
                            publicarVM.limpiar()
                            savedState?.remove<Pair<Double, Double>>("ubicacion")
                            onFinish()
                        }
                    )
                }
            ) {
                Text("Publicar")
            }
        }
    }
}
