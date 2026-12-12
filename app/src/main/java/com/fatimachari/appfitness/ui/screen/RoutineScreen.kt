package com.fatimachari.appfitness.ui.screen

import android.os.Build
import androidx.compose.ui.platform.LocalContext
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.fatimachari.appfitness.Data.RutinaItem
import com.fatimachari.appfitness.R
import com.fatimachari.appfitness.ViewModel.ExercicisViewModel
import com.fatimachari.appfitness.ui.Components.diesNoms
import com.fatimachari.appfitness.ui.theme.AppFitnessTheme

@Composable
fun RoutineScreen (
    exercicisViewModel: ExercicisViewModel = viewModel()
) {
    var editant by remember { mutableStateOf(false) }
    val rutina = exercicisViewModel.rutina

    LaunchedEffect(Unit) {
        exercicisViewModel.carregar()
    }

    if (editant) {
        EditRoutineScreen(tornar = { editant = false })
    } else {
        Column(Modifier.fillMaxWidth().fillMaxHeight()){
            Text(
                "La meva rutina",
                Modifier.padding(start = 16.dp, top = 16.dp),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Organitza el teu entrenament",
                Modifier.padding(start = 16.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Card(
                Modifier.fillMaxWidth().padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Resum(rutina.size.toString(), "exercicis")
                    Resum(rutina.sumOf { it.series * it.dies.size }.toString(), "sèries / setmana")
                    Resum(rutina.flatMap { it.dies }.distinct().size.toString(), "dies")
                }
            }

            if (rutina.isEmpty()) {
                Column(
                    Modifier.weight(1f).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        Icons.Default.FitnessCenter,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Encara no tens cap exercici",
                        Modifier.padding(top = 8.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    diesNoms.forEach { dia ->
                        val delDia = rutina.filter { dia in it.dies }
                        if (delDia.isNotEmpty()) {
                            item(key = dia) {
                                Text(
                                    dia,
                                    Modifier.padding(top = 8.dp),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            items(delDia, key = { dia + it.id }) { item ->
                                RutinaCard(item) { exercicisViewModel.eliminar(item) }
                            }
                        }
                    }
                }
            }

            Button (onClick = { editant = true }, modifier =
                Modifier.fillMaxWidth().padding(16.dp)){
                Text("Afegir rutina")
            }
        }
    }
}

@Composable
fun Resum(valor: String, text: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(valor, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(text, fontSize = 12.sp)
    }
}

@Composable
fun RutinaCard(item: RutinaItem, eliminar: () -> Unit) {
    val context = LocalContext.current

    Card(Modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(item.gifUrl.ifBlank { null })
                    .memoryCacheKey("gif-${item.gifUrl}")
                    .decoderFactory(
                        if (Build.VERSION.SDK_INT >= 28) ImageDecoderDecoder.Factory()
                        else GifDecoder.Factory()
                    )
                    .build(),
                contentDescription = item.nom,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(56.dp).clip(RoundedCornerShape(8.dp)),
                placeholder = painterResource(R.drawable.outline_fitness_center_24),
                error = painterResource(R.drawable.outline_fitness_center_24),
                fallback = painterResource(R.drawable.outline_fitness_center_24)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    item.nom.replaceFirstChar { it.uppercase() },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${item.series} sèries × ${item.repeticions} repeticions",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = eliminar) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview(){
    AppFitnessTheme() {
        RoutineScreen()
    }
}
