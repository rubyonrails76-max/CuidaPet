package com.example.cuidapet.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@SuppressLint("MissingPermission")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeleccionarUbicacionScreen(
    navController: NavController,
    onSeleccionarUbicacion: (Double, Double) -> Unit
) {

    val context = LocalContext.current

    var permisoConcedido by remember { mutableStateOf(false) }
    var posicionSeleccionada by remember { mutableStateOf<LatLng?>(null) }

    val cameraState = rememberCameraPositionState()

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        permisoConcedido = granted
        if (!granted) {
            Toast.makeText(context, "Permiso denegado", Toast.LENGTH_LONG).show()
        }
    }

    // pedir permiso una vez
    LaunchedEffect(Unit) {
        val estado = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        )

        if (estado == PackageManager.PERMISSION_GRANTED) {
            permisoConcedido = true
        } else {
            launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    // si hay permiso → mover cámara a ubicación real
    LaunchedEffect(permisoConcedido) {
        if (permisoConcedido) {
            val fused = LocationServices.getFusedLocationProviderClient(context)
            fused.getCurrentLocation(
                com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
                null
            ).addOnSuccessListener { loc ->
                loc?.let {
                    val pos = LatLng(it.latitude, it.longitude)
                    cameraState.position = CameraPosition.fromLatLngZoom(pos, 16f)
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Seleccionar ubicación") })
        },
        floatingActionButton = {
            posicionSeleccionada?.let { pos ->
                ExtendedFloatingActionButton(
                    onClick = {
                        onSeleccionarUbicacion(pos.latitude, pos.longitude)
                        navController.popBackStack()
                    }
                ) {
                    Text("Confirmar ubicación")
                }
            }
        }
    ) { padding ->

        GoogleMap(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            cameraPositionState = cameraState,
            properties = MapProperties(
                isMyLocationEnabled = permisoConcedido
            ),
            uiSettings = MapUiSettings(
                myLocationButtonEnabled = true
            ),
            onMapClick = { latLng ->
                posicionSeleccionada = latLng
            }
        ) {
            // marcador
            posicionSeleccionada?.let {
                Marker(
                    state = MarkerState(position = it),
                    title = "Ubicación seleccionada"
                )
            }
        }
    }
}
