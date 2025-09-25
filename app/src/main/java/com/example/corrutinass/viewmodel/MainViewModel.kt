package com.example.corrutinass.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    // Estados observables
    var count1 by mutableStateOf(0)
        private set

    var count2 by mutableStateOf(0)
        private set

    var resultState by mutableStateOf("")
        private set

    private var job: Job? = null

    // ---- Contador 1 ----
    private suspend fun runCounter1() {
        for (i in 1..5) {
            delay(1000)   // espera 1 segundo
            count1 = i
        }
    }

    // ---- Contador 2 ----
    private suspend fun runCounter2() {
        for (i in 1..5) {
            delay(1000)
            count2 = i
        }
    }

    // ---- Iniciar contadores en orden ----
    fun startCounters() {
        job?.cancel()

        job = viewModelScope.launch {
            resultState = "Ejecutando contador 1..."
            runCounter1()

            resultState = "Ejecutando contador 2..."
            runCounter2()

            resultState = "¡Proceso terminado!"
        }
    }

    // ---- Cancelar contadores ----
    fun cancelCounters() {
        job?.cancel()
        resultState = "Contadores cancelados"
    }
}
