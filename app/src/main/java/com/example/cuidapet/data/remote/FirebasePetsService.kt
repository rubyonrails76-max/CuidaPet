package com.example.cuidapet.data.remote

import android.net.Uri
import com.example.cuidapet.domain.model.Mascota
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage   // ⭐ IMPORT NECESARIO

class FirebasePetsService {

    private val db = Firebase.firestore
    private val col = db.collection("mascotas")

    private val storage = Firebase.storage      // ⭐ OBJETO STORAGE NECESARIO

    fun agregarMascota(m: Mascota, onResult: (Boolean) -> Unit) {
        val docRef = if (m.id.isBlank()) col.document() else col.document(m.id)
        val withId = m.copy(id = docRef.id)

        docRef.set(withId)
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    fun obtenerMascotas(onComplete: (List<Mascota>) -> Unit) {
        col.addSnapshotListener { snap, err ->
            if (err != null || snap == null) {
                onComplete(emptyList())
                return@addSnapshotListener
            }

            val list = snap.documents.mapNotNull {
                it.toObject(Mascota::class.java)
            }
            onComplete(list)
        }
    }

    fun eliminarMascota(id: String, onResult: (Boolean) -> Unit) {
        col.document(id).delete()
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    // ⭐⭐ SUBIR FOTO — AHORA SÍ FUNCIONA ⭐⭐
    fun subirFotoMascota(
        uri: Uri,
        onResult: (String?) -> Unit
    ) {
        val ref = storage.reference.child("mascotas/${System.currentTimeMillis()}.jpg")

        ref.putFile(uri)
            .addOnSuccessListener {
                ref.downloadUrl.addOnSuccessListener { url ->
                    onResult(url.toString())   // ⭐ AQUÍ YA ES STRING
                }
            }
            .addOnFailureListener {
                onResult(null)
            }
    }
}
