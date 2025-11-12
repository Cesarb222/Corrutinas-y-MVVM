package com.example.tareas.model

data class Tareas(
    val nombre:String = "",
    val descripcion:String = "",
    val prioridad : String = "",
    val estado : Boolean = false
)