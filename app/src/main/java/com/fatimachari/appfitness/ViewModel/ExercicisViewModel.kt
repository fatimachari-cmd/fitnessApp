package com.fatimachari.appfitness.ViewModel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.fatimachari.appfitness.Data.Exercise
import com.fatimachari.appfitness.Data.RutinaItem
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import java.util.UUID

class ExercicisViewModel : ViewModel() {

    private val TAG = "ExercicisViewModel"

    val rutina = mutableStateListOf<RutinaItem>()

    private fun rutinaFirebase() = Firebase.auth.currentUser?.uid?.let { uid ->
        Firebase.firestore.collection("users").document(uid).collection("rutina")
    }

    fun carregar() {
        rutinaFirebase()?.get()
            ?.addOnSuccessListener { resultat ->
                rutina.clear()
                resultat.documents.forEach { doc ->
                    doc.toObject(RutinaItem::class.java)?.let { rutina.add(it.copy(id = doc.id)) }
                }
            }
            ?.addOnFailureListener { Log.w(TAG, "Error carregant la rutina", it) }
    }

    fun afegir(exercise: Exercise, series: Int, repeticions: Int, dies: List<String>) {
        val item = RutinaItem(
            id = UUID.randomUUID().toString(),
            exerciseId = exercise.exerciseId,
            nom = exercise.name,
            gifUrl = exercise.gifUrl,
            series = series,
            repeticions = repeticions,
            dies = dies
        )
        rutina.add(item)
        rutinaFirebase()?.document(item.id)?.set(item)
            ?.addOnFailureListener { Log.w(TAG, "Error guardant l'exercici", it) }
    }

    fun eliminar(item: RutinaItem) {
        rutina.remove(item)
        rutinaFirebase()?.document(item.id)?.delete()
    }
}
