package com.example.tareas.ModelViewModel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tareas.model.Tareas
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TareasMVM : ViewModel() {
    private val _lista: MutableStateFlow<List<Tareas>> = MutableStateFlow(listOf())

    var lista = _lista;

    var isLoading by mutableStateOf(false)


    fun mostrarTareas(){
        viewModelScope.launch {
            try {
                isLoading = true
                llamadaApi()
            }catch (e: Exception){
                print("Error ${e.message}")
            }finally {
                isLoading = false
            }
        }
    }

    private suspend fun llamadaApi(){
        withContext(Dispatchers.IO){
            delay(2000)
            _lista.value = listOf<Tareas>(
                Tareas(nombre = "Comprar comida", descripcion = "Ir al supermercado a comprar leche, pan y fruta", prioridad = "Media", estado = false),
                Tareas(nombre = "Estudiar Android", descripcion = "Repasar Navegación, MVVM y Corrutinas para el examen", prioridad = "Alta", estado = false),
                Tareas(nombre = "Entrenar", descripcion = "Ir al gimnasio 1 hora", prioridad = "Baja", estado = false),
                Tareas(nombre = "Hacer la cama", descripcion = "Ordenar habitación por la mañana", prioridad = "Baja", estado = true),
                Tareas(nombre = "Proyecto de clase", descripcion = "Terminar la pantalla de login del proyecto", prioridad = "Alta", estado = false),
                Tareas(nombre = "Pasear al perro", descripcion = "Sacar a Rocky al parque 30 min", prioridad = "Media", estado = true),
                Tareas(nombre = "Llamar a mi madre", descripcion = "Preguntarle si necesita algo", prioridad = "Media", estado = false),
                Tareas(nombre = "Limpiar la cocina", descripcion = "Fregar platos y encimera", prioridad = "Baja", estado = true),
                Tareas(nombre = "Planificar la semana", descripcion = "Organizar tareas y estudio", prioridad = "Alta", estado = false),
                Tareas(nombre = "Ver clase grabada", descripcion = "Clase de corrutinas en Android", prioridad = "Media", estado = false)
            )
        }

    }
}