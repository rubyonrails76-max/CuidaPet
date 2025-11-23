package com.example.cuidapet.ui.viewmodel

import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class PublicarMascotaViewModel : ViewModel() {

    var nombre = mutableStateOf("")
    var descripcion = mutableStateOf("")
    var tipo = mutableStateOf("")
    var fotoUri = mutableStateOf<Uri?>(null)

    // ubicación enviada desde el mapa
    var ubicacion = mutableStateOf<Pair<Double, Double>?>(null)

    fun limpiar() {
        nombre.value = ""
        descripcion.value = ""
        tipo.value = ""
        fotoUri.value = null
        ubicacion.value = null
    }

}
