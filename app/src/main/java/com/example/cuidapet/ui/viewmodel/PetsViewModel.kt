package com.example.cuidapet.ui.viewmodel

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.cuidapet.data.remote.FirebasePetsService
import com.example.cuidapet.domain.model.Mascota

class PetsViewModel : ViewModel() {

    var mascotas by mutableStateOf<List<Mascota>>(emptyList())
        private set

    var ultimaLat: Double? = null
    var ultimaLng: Double? = null

    private val service = FirebasePetsService()

    init { cargarMascotas() }

    fun agregar(m: Mascota, onDone: () -> Unit) {
        service.agregarMascota(m) { ok -> if (ok) onDone() }
    }

    fun agregarConFoto(
        mascota: Mascota,
        fotoUri: Uri,
        onDone: () -> Unit
    ) {
        service.subirFotoMascota(fotoUri) { url ->
            if (url != null) {
                val mascotaFinal = mascota.copy(fotoUrl = url)
                agregar(mascotaFinal, onDone)
            }
        }
    }

    private fun cargarMascotas() {
        service.obtenerMascotas { lista -> mascotas = lista }
    }

    fun eliminar(id: String) {
        service.eliminarMascota(id) {}
    }
}
