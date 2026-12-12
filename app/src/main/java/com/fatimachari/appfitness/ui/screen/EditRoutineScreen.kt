package com.fatimachari.appfitness.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fatimachari.appfitness.Data.Exercise
import com.fatimachari.appfitness.ViewModel.ExercicisViewModel
import com.fatimachari.appfitness.ViewModel.TrainingViewModel
import com.fatimachari.appfitness.ui.Components.AfegirRutinaDialog
import com.fatimachari.appfitness.ui.Components.ExerciceItem
import com.fatimachari.appfitness.ui.theme.AppFitnessTheme

@Composable
fun EditRoutineScreen (
    trainingViewModel: TrainingViewModel = viewModel(),
    exercicisViewModel: ExercicisViewModel = viewModel(),
    tornar: () -> Unit = {}
) {
    var exerciciTriat by remember { mutableStateOf<Exercise?>(null) }

    Column(Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = tornar) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Tornar")
            }
            Text("Afegir exercicis", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        //LazyColumn d'exercicis
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(trainingViewModel.exercises) { exercise ->
                Box {
                    ExerciceItem(exercise)
                    Button(
                        onClick = { exerciciTriat = exercise },
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(12.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Text("Afegir")
                    }
                }
            }

            item {
                if (trainingViewModel.hasNextPage) {
                    OutlinedButton(
                        onClick = { trainingViewModel.loadMore() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (trainingViewModel.isLoading) "Carregant..." else "Carregar més")
                    }
                }
            }
        }
    }

    //Dialog per afegir
    exerciciTriat?.let { exercise ->
        AfegirRutinaDialog(
            nomExercici = exercise.name,
            tancar = { exerciciTriat = null }
        ) { series, repeticions, dies ->
            exercicisViewModel.afegir(exercise, series, repeticions, dies)
            exerciciTriat = null
        }
    }
}

@Preview
@Composable
fun EditRoutineScreenPreview(){
    AppFitnessTheme() {
        EditRoutineScreen()
    }
}
