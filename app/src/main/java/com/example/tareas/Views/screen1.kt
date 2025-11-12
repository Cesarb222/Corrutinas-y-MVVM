package com.example.tareas.Views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tareas.ModelViewModel.TareasMVM
import com.example.tareas.model.Tareas
import kotlinx.coroutines.flow.MutableStateFlow

@Composable
fun screen1(navController: NavController,tareasMVM: TareasMVM,nombre: String){
    Scaffold (modifier = Modifier.fillMaxWidth()){

        screen1Content(navController,tareasMVM,nombre,it)
    }

}
@Composable
fun screen1Content(navController: NavController,tareasMVM: TareasMVM,nombre: String,innerPading: PaddingValues){
    val isLoading = tareasMVM.isLoading
    val lista by tareasMVM.lista.collectAsState()

    LazyColumn(modifier = Modifier.padding(innerPading).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Text("Hola ${nombre}", modifier = Modifier.padding(top = 20.dp))
                Button(onClick = {
                    tareasMVM.mostrarTareas()
                }) {
                    Text("Quieres ver las tareas?")
                }

                if (isLoading) CircularProgressIndicator();

                Spacer(modifier = Modifier.height(40.dp))
                if(!lista.isEmpty()){
                    for (i in lista.indices){
                        Row(
                            modifier = Modifier
                                .width(350.dp)
                                .shadow(6.dp, RoundedCornerShape(10.dp))
                                .background(Color(0xFFE7E6E6), RoundedCornerShape(10.dp))
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column (){
                                Text(lista[i].nombre, fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.SansSerif)
                            }
                            Column (){
                                Button(onClick = {
                                    navController.navigate("screen2/${lista[i].nombre}/${lista[i].estado}/${lista[i].descripcion}")
                                }) {
                                    Text("Ver Tarea")
                                }
                            }

                        }
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }
    }
}