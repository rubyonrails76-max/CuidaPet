package com.example.cuidapet.ui.viewmodel

import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class PublicarViewModel : ViewModel() {

    val nombre = mutableStateOf("")
    val descripcion = mutableStateOf("")
    val tipo = mutableStateOf("")

    val fotoUri = mutableStateOf<Uri?>(null)

    val ubicacion = mutableStateOf<Pair<Double, Double>?>(null)

}
