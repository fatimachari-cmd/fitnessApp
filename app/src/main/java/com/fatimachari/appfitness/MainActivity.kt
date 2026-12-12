package com.fatimachari.appfitness

import android.content.ContentValues.TAG
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview

import com.fatimachari.appfitness.ui.screen.EditProfileScreen
import com.fatimachari.appfitness.ui.screen.ExerciceScreen
import com.fatimachari.appfitness.ui.screen.ProfileScreen
import com.fatimachari.appfitness.ui.screen.RoutineScreen
import com.fatimachari.appfitness.ui.screen.WeightTrackingScreen
import com.fatimachari.appfitness.ui.theme.AppFitnessTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth


// ENUM DE PANTALLAS
enum class Screen(val label: String, val icon: ImageVector) {
    PROFILE("Perfil", Icons.Default.Person),
    WEIGHT_TRACKING("Pes", Icons.Default.MonitorWeight),
    EXERCISE("Exercicis", Icons.Default.FitnessCenter),
    ROUTINE("Rutina", Icons.Default.EditCalendar)
}

class MainActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Initialize Firebase Auth
        auth = Firebase.auth
        auth.signInAnonymously()
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    Log.d(TAG, "signInAnonymously:success")
                    val user = auth.currentUser
                    auth.currentUser?.uid
                } else {
                    // If sign in fails, display a message to the user.
                    Log.w(TAG, "signInAnonymously:failure", task.exception)
                    Toast.makeText(
                        baseContext,
                        "Authentication failed.",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }

        setContent {
            AppFitnessTheme {
                FitnessApp()
            }
        }
    }
}


@Composable
fun FitnessApp() {

    // Pantalla seleccionada

    var currentScreen by remember {mutableStateOf(Screen.PROFILE) }

    // Datos del perfil

    var nom by remember {mutableStateOf("Fatima Chari") }

    var email by remember {mutableStateOf("fatimachari01@gmail.com") }

    var dataNaixement by remember {mutableStateOf("17/05/2001") }

    var genere by remember { mutableStateOf("Dona") }

    // Datos físicos
    var alcada by remember { mutableIntStateOf(160) }

    var pes by remember { mutableDoubleStateOf(55.5) }

    var objectiu by remember { mutableStateOf("Guanyar massa muscular") }

    var pesObjectiu by remember { mutableDoubleStateOf(0.0) }

    var nivellActivitat by remember { mutableStateOf("Moderat") }

    var editant by remember { mutableStateOf(true) }

    var foto by remember { mutableStateOf<Uri?>(null) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),

        // Barra de navegación inferior
        bottomBar = {
            NavigationBar {
                Screen.entries.forEach { screen ->
                    NavigationBarItem(
                        selected = currentScreen == screen,

                        onClick = { currentScreen = screen
                        },
                        icon = {
                            Icon(screen.icon,
                                contentDescription = screen.label
                            )
                        },
                        label = {
                            Text(screen.label)
                        }
                    )
                }
            }
        }

    ) { innerPadding ->

        Box(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
            when (currentScreen) {

                // PANTALLA PERFIL
                Screen.PROFILE -> {
                    if (editant) {
                        EditProfileScreen(nom, email, dataNaixement, genere, alcada, pes, pesObjectiu, objectiu, nivellActivitat,
                            foto = foto, canviarFoto = { foto = it }
                        ) { nomNou, emailNou, dataNaixementNova, genereNou, alcadaNova, pesNou, pesObjectiuNou, objectiuNou, nivellActivitatNou ->
                            nom = nomNou
                            email = emailNou
                            dataNaixement = dataNaixementNova
                            genere = genereNou
                            alcada = alcadaNova
                            pes = pesNou
                            pesObjectiu = pesObjectiuNou
                            objectiu = objectiuNou
                            nivellActivitat = nivellActivitatNou
                            editant = false }

                    } else {
                        ProfileScreen(nom, email, dataNaixement, genere, alcada, pes, objectiu, nivellActivitat, foto) {
                            editant = true
                        }
                    }
                }

                // PANTALLA SEGUIMIENTO DEL PESO
                Screen.WEIGHT_TRACKING -> {

                    WeightTrackingScreen(pes, pesObjectiu, alcada)
                }

                // PANTALLA EJERCICIOS
                Screen.EXERCISE -> {

                    ExerciceScreen()
                }
                //PANTALLA DE RUTINA
                Screen.ROUTINE -> {
                    RoutineScreen()
                }
            }
        }
    }
}

// PREVIEW
@Preview(showBackground = true)
@Composable
fun FitnessPreview() {

    AppFitnessTheme {
        FitnessApp()
    }
}