package com.fatimachari.appfitness.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fatimachari.appfitness.ui.theme.AppFitnessTheme

@Composable
fun RoutineScreen () {
    Column(Modifier.fillMaxWidth().fillMaxHeight()){
        Text("Routine", Modifier.padding(8.dp))

            Button (onClick = {/*TODO*/ }, modifier =
                Modifier.fillMaxWidth().padding(horizontal = 8.dp)){
                    Text("Afegir rutina")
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