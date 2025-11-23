package com.example.cuidapet.data.remote

import android.net.Uri
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import java.util.*

object FirebaseStorageService {
    private val storage = Firebase.storage.reference.child("mascotas")

    /**
     * Sube una imagen dada su Uri local y devuelve la url pública en onResult(url)
     */
    fun subirImagen(uri: Uri, onResult: (String?) -> Unit) {
        val filename = "${UUID.randomUUID()}.jpg"
        val ref = storage.child(filename)
        ref.putFile(uri)
            .addOnSuccessListener {
                ref.downloadUrl.addOnSuccessListener { dl ->
                    onResult(dl.toString())
                }.addOnFailureListener {
                    onResult(null)
                }
            }
            .addOnFailureListener {
                onResult(null)
            }
    }
}

