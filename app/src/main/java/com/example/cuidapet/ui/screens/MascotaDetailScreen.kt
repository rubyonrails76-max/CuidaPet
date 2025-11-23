package com.example.cuidapet.ui.screens

import androidx.compose.runtime.Composable
import com.example.cuidapet.domain.model.Mascota
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MascotaDetailScreen(
    mascota: Mascota,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(mascota.nombre) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            AsyncImage(
                model = mascota.fotoUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
            )

            Text(mascota.nombre, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            Text(
                mascota.descripcion,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                "Disponible para adopción: ${if (mascota.disponible) "Sí" else "No"}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

