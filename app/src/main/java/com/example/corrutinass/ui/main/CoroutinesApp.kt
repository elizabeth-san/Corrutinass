package com.example.corrutinass.ui.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.corrutinass.viewmodel.MainViewModel

@Composable
fun CoroutinesApp(mainViewModel: MainViewModel, modifier: Modifier = Modifier) {
    var changeColor by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Botón de cambio de color
        Button(
            onClick = { changeColor = !changeColor },
            colors = ButtonDefaults.buttonColors(
                if (changeColor) Color.Cyan else Color.Magenta
            )
        ) {
            Text(text = "Cambio de Color")
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Mostrar contadores
        Text(text = "Contador 1: ${mainViewModel.count1}")
        Text(text = "Contador 2: ${mainViewModel.count2}")
        Text(text = mainViewModel.resultState)

        Spacer(modifier = Modifier.height(30.dp))

        // Botón para iniciar
        Button(onClick = { mainViewModel.startCounters() }) {
            Text("Iniciar Contadores")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Botón para cancelar
        Button(onClick = { mainViewModel.cancelCounters() }) {
            Text("Cancelar Contadores")
        }
    }
}
