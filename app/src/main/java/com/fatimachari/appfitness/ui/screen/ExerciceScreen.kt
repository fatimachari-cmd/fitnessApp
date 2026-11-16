package com.fatimachari.appfitness.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fatimachari.appfitness.ViewModel.TrainingViewModel
import com.fatimachari.appfitness.ui.Components.ExerciceItem

@Composable
fun ExerciceScreen(
    viewModel: TrainingViewModel = viewModel()
) {
    var cercaTmp by remember { mutableStateOf("") }
    val exercises = viewModel.exercises.filter {
        it.name.contains(cercaTmp, ignoreCase = true)
    }
    val listState = rememberLazyListState()

    val nearEnd by remember(listState, viewModel) {
        derivedStateOf {
            val lastVisible = listState.layoutInfo
                .visibleItemsInfo.lastOrNull()?.index ?: -1
            val total = viewModel.exercises.size
            total > 0 && lastVisible >= 0 && lastVisible >= total - 6
        }
    }

    LaunchedEffect(nearEnd, viewModel.exercises.size,
        viewModel.isLoading, viewModel.error) {
        if (nearEnd && !viewModel.isLoading && viewModel.error == null) {
            viewModel.loadMore()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        OutlinedTextField(
            value = cercaTmp,
            onValueChange = { cercaTmp = it },
            label = { Text("Cerca") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        Spacer(Modifier.height(6.dp))

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp)
        ) {
            items(
                items = exercises,
                key = { it.exerciseId }
            ) { exercise ->
                ExerciceItem(exercise)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExerciceScreenPreview() {
    ExerciceScreen()
}
