package com.example.cuidapet.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.cuidapet.domain.model.Mascota
import com.example.cuidapet.ui.viewmodel.PetsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    petsViewModel: PetsViewModel,
    onPublicarClick: () -> Unit,
    onMascotaClick: (Mascota) -> Unit
) {
    val mascotas = petsViewModel.mascotas

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Cuidapet", fontWeight = FontWeight.Bold) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onPublicarClick) {
                Icon(Icons.Default.Add, contentDescription = "Publicar mascota")
            }
        }
    ) { padding ->
        if (mascotas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Aún no hay mascotas publicadas")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(
                    items = mascotas,
                    key = { mascota -> mascota.id }
                ) { mascota ->
                    MascotaCard(
                        mascota = mascota,
                        onClick = { onMascotaClick(mascota) }
                    )
                }
            }
        }
    }
}

@Composable
fun MascotaCard(
    mascota: Mascota,
    onClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {

            // 🔥 AHORA CON rememberAsyncImagePainter COMO DIJISTE
            Image(
                painter = rememberAsyncImagePainter(mascota.fotoUrl),
                contentDescription = null,
                modifier = Modifier
                    .size(90.dp)
                    .aspectRatio(1f)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.align(Alignment.CenterVertically)
            ) {
                Text(
                    mascota.nombre,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    mascota.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2
                )
            }
        }
    }
}
