package com.fatimachari.appfitness.ui.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val diesNoms = listOf("Dilluns", "Dimarts", "Dimecres", "Dijous", "Divendres", "Dissabte", "Diumenge")
val diesCurts = listOf("Dl", "Dt", "Dc", "Dj", "Dv", "Ds", "Dg")

@Composable
fun AfegirRutinaDialog(
    nomExercici: String,
    tancar: () -> Unit,
    afegir: (Int, Int, List<String>) -> Unit
) {
    var series by remember { mutableIntStateOf(3) }
    var repeticions by remember { mutableIntStateOf(10) }
    val diesTriats = remember { mutableStateListOf<String>() }

    AlertDialog(
        onDismissRequest = tancar,
        title = { Text("Afegir a la rutina") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    nomExercici.replaceFirstChar { it.uppercase() },
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Comptador("Sèries", series) { series = it }
                Comptador("Repeticions", repeticions) { repeticions = it }

                Text("Dies de la setmana", fontSize = 14.sp)
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    diesNoms.forEachIndexed { i, dia ->
                        val triat = dia in diesTriats
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(
                                    if (triat) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surface
                                )
                                .clickable {
                                    if (triat) diesTriats.remove(dia) else diesTriats.add(dia)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                diesCurts[i],
                                fontSize = 12.sp,
                                color = if (triat) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { afegir(series, repeticions, diesTriats.toList()) },
                enabled = diesTriats.isNotEmpty()
            ) {
                Text("Afegir")
            }
        },
        dismissButton = {
            TextButton(onClick = tancar) {
                Text("Cancel·lar")
            }
        }
    )
}

@Composable
fun Comptador(text: String, valor: Int, canviar: (Int) -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text, Modifier.weight(1f), fontSize = 15.sp)

        IconButton(onClick = { if (valor > 1) canviar(valor - 1) }) {
            Text("−", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

        Text(
            valor.toString(),
            Modifier.width(36.dp),
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        IconButton(onClick = { canviar(valor + 1) }) {
            Text("+", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}
