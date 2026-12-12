package com.fatimachari.appfitness.ui.screen

import android.net.Uri
import androidx.compose.foundation.background
import com.fatimachari.appfitness.ui.Components.FotoPerfil
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Height
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Wc
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar
import java.util.TimeZone
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ProfileScreen(
    nom: String,
    email: String,
    dataNaixement: String,
    genere: String,
    alçada: Int,
    pes: Double,
    objectiu: String,
    nivellActivitat: String,
    foto: Uri? = null,
    editar: () -> Unit,
) {
    val dataEnMillis = parseDateString(dataNaixement) ?: 0L
    val edat = calcularEdat(dataEnMillis)

    Column(
        Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 16.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp, top = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Perfil",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = editar) {
                Icon(
                    Icons.Default.Edit,
                    contentDescription = "Editar perfil",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        Column(
            Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FotoPerfil(foto, 110.dp)

            Text(
                text = nom,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 12.dp)
            )

            Text(
                text = email,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Card(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Dada(Icons.Default.Cake, edat.toString(), "Edat")
                Dada(Icons.Default.Wc, genere, "Gènere")
                Dada(Icons.Default.Height, "$alçada cm", "Alçada")
                Dada(Icons.Default.MonitorWeight, "$pes kg", "Pes")
            }
        }

        TitolSeccio("Objectius")
        TargetaInfo(Icons.Default.FitnessCenter, objectiu, "El teu objectiu principal")

        TitolSeccio("Nivell d'activitat")
        TargetaInfo(Icons.AutoMirrored.Filled.DirectionsRun, nivellActivitat, "Activitat setmanal")
    }
}

@Composable
private fun Dada(icona: ImageVector, valor: String, text: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icona, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Text(
            valor,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 6.dp)
        )
        Text(text, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun TitolSeccio(text: String) {
    Text(
        text,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp)
    )
}

@Composable
private fun TargetaInfo(icona: ImageVector, titol: String, subtitol: String) {
    Card(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(48.dp)
                    .background(MaterialTheme.colorScheme.surface, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icona, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(titol.ifBlank { "-" }, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(subtitol, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

/*
 * Convertir la data de naixement String a Long (mil·lisegons)
 * Format: dd/MM/yyyy
 */
private fun parseDateString(dateStr: String): Long? {
    return try {
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        formatter.timeZone = TimeZone.getTimeZone("UTC")
        formatter.isLenient = false

        formatter.parse(dateStr)?.time

    } catch (e: Exception) {
        null
    }
}

/*
 * Funcio del professor per calcular l'edat
 * @param dataNaixement Data de naixement en format Date millis
 */
private fun calcularEdat(dataNaixement: Long): Int {
    if (dataNaixement <= 0L) return 0

    return try {
        val calNaixement = Calendar.getInstance(
            TimeZone.getTimeZone("UTC")
        ).apply {
            timeInMillis = dataNaixement
        }

        val avui = Calendar.getInstance()
        val anyActual = avui.get(Calendar.YEAR)
        val mesActual = avui.get(Calendar.MONTH)
        val diaActual = avui.get(Calendar.DAY_OF_MONTH)
        val anyNaixement = calNaixement.get(Calendar.YEAR)
        val mesNaixement = calNaixement.get(Calendar.MONTH)
        val diaNaixement = calNaixement.get(Calendar.DAY_OF_MONTH)

        var edat = anyActual - anyNaixement

        // Si encara no ha fet els anys aquest any, restem 1
        if (
            mesActual < mesNaixement ||
            (mesActual == mesNaixement && diaActual < diaNaixement)
        ) {
            edat--
        }

        if (edat < 0) 0 else edat

    } catch (e: Exception) {
        0
    }
}
