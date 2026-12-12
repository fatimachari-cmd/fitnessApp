package com.fatimachari.appfitness.ui.Components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import com.fatimachari.appfitness.R
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fatimachari.appfitness.Data.Exercise

@Composable
fun ExerciceItem(exercise: Exercise) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row( modifier = Modifier.padding(12.dp)) {

            AsyncImage(
                model = exercise.gifUrl.ifBlank { null },
                contentDescription = exercise.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(90.dp),
                placeholder = painterResource(R.drawable.outline_fitness_center_24),
                error = painterResource(R.drawable.outline_fitness_center_24),
                fallback = painterResource(R.drawable.outline_fitness_center_24)
            )
            Spacer(Modifier.width(16.dp))

            Column {
                Text(exercise.name.replaceFirstChar { it.uppercase() }, fontSize = 18.sp, fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)
                Text(exercise.bodyParts.joinToString(), fontSize = 14.sp)
                Text(exercise.targetMuscles.joinToString(), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Preview
@Composable
fun ExerciceItemPreview() {
    val sampleExercise = Exercise(
        exerciseId = "1",
        name = "Pull-ups",
        gifUrl = "",
        bodyParts = listOf("back"),
        equipments = listOf("pull-up bar"),
        targetMuscles = listOf("lats"),
        instructions = listOf("Grab the bar", "Pull yourself up")
    )
    ExerciceItem(exercise = sampleExercise)
}