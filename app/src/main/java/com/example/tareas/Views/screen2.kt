package com.example.tareas.Views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.tareas.ModelViewModel.TareasMVM

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun screen2(navController: NavController, tareasMVM: TareasMVM, nombre: String, estado: Boolean, descripcion: String){
    Scaffold (modifier = Modifier.fillMaxWidth(),
        topBar =  {
            TopAppBar(
                title = {Text(nombre)},
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = Color(0xFF02584f)
                ),
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ){
        screen2Content(navController,tareasMVM,nombre,it,estado,descripcion)
    }

}

@Composable
fun screen2Content(navController: NavController, tareasMVM: TareasMVM, nombre: String, paddingValues: PaddingValues,estado: Boolean, descripcion: String){
    Column(modifier = Modifier.padding(paddingValues)) {
       Text(descripcion, modifier = Modifier.padding(40.dp),
           fontSize = 20.sp,
           fontFamily = FontFamily.SansSerif)

        Text(if(estado) "Realizada" else "Pendiente de Realizar",
            modifier = Modifier.padding(40.dp),
            fontSize = 20.sp,
            fontFamily = FontFamily.SansSerif)
    }

}