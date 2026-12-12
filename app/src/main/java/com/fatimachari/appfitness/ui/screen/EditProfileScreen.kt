package com.fatimachari.appfitness.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import com.fatimachari.appfitness.ui.Components.FotoPerfil
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.fatimachari.appfitness.ui.Components.CalendariPicker
import com.fatimachari.appfitness.ui.Components.MenuDesplegable
import java.io.BufferedReader
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@Composable
fun EditProfileScreen(
    nom: String,
    email: String,
    dataNaixement: String,
    genere: String,
    alçada: Int,
    pes: Double,
    pesObjectiu: Double,
    objectiu: String,
    nivellActivitat: String,
    foto: Uri? = null,
    canviarFoto: (Uri?) -> Unit = {},
    guardar: (String, String, String, String, Int, Double, Double, String, String) -> Unit
) {
    var fotoNova by remember { mutableStateOf(foto) }
    val triarFoto = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) fotoNova = uri
    }
    var nomNou: String by remember { mutableStateOf(nom) }
    var emailNou: String by remember { mutableStateOf(email) }
    var selectedDateMillis by remember { mutableStateOf<Long?>(parseDateString(dataNaixement)) }
    var dataNaixementNova: String by remember { mutableStateOf(selectedDateMillis?.let { formatMillis(it) } ?: dataNaixement) }
    var genereNou: String by remember { mutableStateOf(genere) }
    var alçadaNou: Int by remember { mutableStateOf(alçada) }
    var pesNou: Double by remember { mutableStateOf(pes) }
    var pesObjectiuNou by remember { mutableStateOf(pesObjectiu) }
    var objectiuNou: String by remember { mutableStateOf(objectiu) }
    var nivellActivitatNou: String by remember { mutableStateOf(nivellActivitat) }
    val opcionGenere = listOf("Masculí", "Femení", "Prefereixo no dir-ho")
    val opcionObjectiu = listOf("Guanyar massa muscular", "Redueix pes", "Manté el meu pes")
    val opcionNivell = listOf("Sedentari", "Lleuger", "Moderat", "Actiu", "Molt actiu")

    Column(Modifier.verticalScroll(rememberScrollState())) {
        Text(
            "Editar perfil",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 12.dp)
        )
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            FotoPerfil(fotoNova, 100.dp, Modifier.padding(start = 16.dp))
            Column(
                Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        triarFoto.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(text = "Canviar foto")
                }
                OutlinedButton(
                    onClick = { fotoNova = null },
                    enabled = fotoNova != null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(text = "Eliminar foto")
                }
            }
        }
        Text(text = "Dades personals", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier
            .padding(top = 16.dp, start = 16.dp))

        OutlinedTextField(
            value = nomNou,
            onValueChange = { nomNou = it },
            label = { Text("Nom complet") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .fillMaxWidth()
        )

        OutlinedTextField(
            value = emailNou,
            onValueChange = { emailNou = it },
            label = { Text("Email") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .fillMaxWidth()
        )

        CalendariPicker(
            label = "Data de naixement",
            selectedDateMillis = selectedDateMillis,
            onDateSelected = { millis ->
                selectedDateMillis = millis
                dataNaixementNova = formatMillis(millis)
            },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .fillMaxWidth()
        )

        MenuDesplegable(
            label = "Gènere",
            opcions = opcionGenere,
            valorSeleccionat = genereNou,
            onValorSeleccionat = { genereNou = it },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .fillMaxWidth()
        )

        Text(text = "Dades físiques", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier
            .padding(start = 16.dp, top = 16.dp, bottom = 6.dp))

        Row {
            OutlinedTextField(
                value = alçadaNou.toString(),
                onValueChange = {
                    alçadaNou = it.toIntOrNull() ?: 0
                },
                label = { Text("Alçada (cm)") },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp, end = 4.dp)
            )

            OutlinedTextField(
                value = pesNou.toString(),
                onValueChange = {
                    pesNou = it.toDoubleOrNull() ?: 0.0 },
                label = { Text("Pes (kg)") },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp , end = 4.dp)
            )

            OutlinedTextField(
                value = pesObjectiuNou.toString(),
                onValueChange = {
                    pesObjectiuNou = it.toDoubleOrNull() ?: 0.0
                },
                label = { Text("Objectiu (kg)") },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp, end = 16.dp)
            )
        }

        Text(
            text = "Objectiu principal",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                start = 16.dp,
                top = 16.dp,
                end = 16.dp,
                bottom = 8.dp
            )
        )
        MenuDesplegable(
            label = "Selecciona el teu objectiu",
            opcions = opcionObjectiu,
            valorSeleccionat = objectiuNou,
            onValorSeleccionat = { objectiuNou = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Text(
            text = "Nivell d'activitat",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 8.dp)
        )
        MenuDesplegable(
            label = "Activitat setmanal",
            opcions = opcionNivell,
            valorSeleccionat = nivellActivitatNou,
            onValorSeleccionat = { nivellActivitatNou = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Button(
            onClick = {
                canviarFoto(fotoNova)
                guardar(nomNou, emailNou, dataNaixementNova, genereNou, alçadaNou, pesNou,
                    pesObjectiuNou, objectiuNou, nivellActivitatNou) },
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(52.dp)
        ) {
            Icon(Icons.Default.Save, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(text = "Guardar dades", fontSize = 16.sp)
        }
    }
}

private fun parseDateString(dateStr: String): Long? {
    return try {
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        formatter.timeZone = TimeZone.getTimeZone("UTC")
        formatter.parse(dateStr)?.time
    } catch (_: Exception) {
        null
    }
}

private fun formatMillis(millis: Long): String {
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    formatter.timeZone = TimeZone.getTimeZone("UTC")
    return formatter.format(Date(millis))
}
