package com.fatimachari.appfitness.ui.screen

import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fatimachari.appfitness.Data.WeightTracking
import com.fatimachari.appfitness.ui.theme.AppFitnessTheme
import com.fatimachari.appfitness.tools.CalcularIMC
import com.fatimachari.appfitness.ui.Components.WeightTrackingItems

@Composable
fun WeightTrackingScreen(
    pesActual : Double,
    pesObjectiu :  Double,
    alçada : Int

) {
    val TAG = "WeightTrackingScreen"
    val WeightTrackingList = remember { mutableStateListOf<WeightTracking>() }
    var nouPesText by remember { mutableStateOf(pesActual.toString()) }
    var pesActual by remember  { mutableStateOf(pesActual) }

    Column(Modifier.fillMaxWidth()){
        Text(
            "Seguiment del pes",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp)
        )

        Row(Modifier.padding(horizontal = 8.dp).height(IntrinsicSize.Min)){
            val imc = CalcularIMC.calcularIMC(pesActual, alçada)
            TargetaPes(Icons.Default.MonitorWeight, "Pes actual", "$pesActual kg", null, Modifier.weight(1f))
            TargetaPes(Icons.Default.TrackChanges, "Pes objectiu", "$pesObjectiu kg", null, Modifier.weight(1f))
            TargetaPes(Icons.Default.BarChart, "IMC", imc.toString(), categoriaIMC(imc), Modifier.weight(1f))
        }

        Text(
            "Registra un nou pes",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 12.dp)
        )
        OutlinedTextField( value = nouPesText.toString(),
            onValueChange = { nouPesText = it },
            label = { Text("Nou pes (kg)") },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxWidth()
        )
        Button( onClick = {
            val pesDouble = nouPesText.toDoubleOrNull()
            if(pesDouble != null && pesDouble > 0.0) {
                var data = System.currentTimeMillis()
                var weightTracking = WeightTracking(data, pesDouble)
                WeightTrackingList.add(WeightTracking(data, pesDouble))
                //Actualitzo el pes
                pesActual = pesDouble
                Log.i(TAG, "Object weightTracking: $weightTracking")
                Log.i(TAG, "List weightTracking: $WeightTrackingList")
            }

        },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(50.dp)){
            Text("Guardar pes", fontSize = 16.sp)
        }

        Text(
            "Evolució del pes",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 8.dp)
        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
        ) {
            Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                if (WeightTrackingList.isEmpty()) {
                    Text(
                        "Registra el teu pes per veure l'evolució",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                } else {
                    GraficPes(WeightTrackingList.map { it.pes }, pesObjectiu)
                }
            }
        }

        Text(
            "Últims registres",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
        )
        LazyColumn(
            modifier = Modifier.fillMaxWidth().fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items (
                items=  WeightTrackingList.reversed(),
                key = {weightTracking -> weightTracking.data}

            ){
                    weightTracking -> WeightTrackingItems(weightTracking) }
        }
    }
}

@Composable
private fun TargetaPes(icona: ImageVector, titol: String, valor: String, extra: String?, modifier: Modifier) {
    Card(
        modifier.fillMaxHeight().padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icona, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
            Text(
                titol,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp)
            )
            Text(valor, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            if (extra != null) {
                Text(extra, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun GraficPes(pesos: List<Double>, pesObjectiu: Double) {
    val colorLinia = MaterialTheme.colorScheme.primary
    val colorObjectiu = MaterialTheme.colorScheme.onSurfaceVariant

    val valors = if (pesObjectiu > 0.0) pesos + pesObjectiu else pesos
    val minim = valors.min() - 1
    val maxim = valors.max() + 1

    Canvas(Modifier.fillMaxSize()) {
        fun y(pes: Double) = (size.height * (1 - (pes - minim) / (maxim - minim))).toFloat()
        val pas = if (pesos.size > 1) size.width / (pesos.size - 1) else 0f
        val punts = pesos.mapIndexed { i, pes ->
            Offset(if (pesos.size > 1) i * pas else size.width / 2, y(pes))
        }

        if (pesObjectiu > 0.0) {
            drawLine(
                color = colorObjectiu,
                start = Offset(0f, y(pesObjectiu)),
                end = Offset(size.width, y(pesObjectiu)),
                strokeWidth = 3f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 10f))
            )
        }

        if (punts.size > 1) {
            val area = Path().apply {
                moveTo(punts.first().x, size.height)
                punts.forEach { lineTo(it.x, it.y) }
                lineTo(punts.last().x, size.height)
                close()
            }
            drawPath(area, colorLinia.copy(alpha = 0.15f))

            val linia = Path().apply {
                moveTo(punts.first().x, punts.first().y)
                punts.drop(1).forEach { lineTo(it.x, it.y) }
            }
            drawPath(linia, colorLinia, style = Stroke(width = 6f))
        }

        punts.forEach {
            drawCircle(Color.White, radius = 10f, center = it)
            drawCircle(colorLinia, radius = 10f, center = it, style = Stroke(width = 5f))
        }
    }
}

private fun categoriaIMC(imc: Double): String = when {
    imc <= 0.0 -> "-"
    imc < 18.5 -> "Baix pes"
    imc < 25.0 -> "Normal"
    imc < 30.0 -> "Sobrepès"
    else -> "Obesitat"
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingScreenPreview(){
    AppFitnessTheme {
        WeightTrackingScreen(
            pesActual = 75.0,
            pesObjectiu = 70.0,
            alçada = 175

        )
    }
}
