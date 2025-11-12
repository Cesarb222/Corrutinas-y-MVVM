package com.example.tareas.Navigation
import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tareas.ModelViewModel.TareasMVM
import com.example.tareas.Views.screen1
import com.example.tareas.Views.screen2

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun navManager(){
    val navController = rememberNavController()
    val tareaVM: TareasMVM = TareasMVM();

    NavHost(startDestination = "screen1", navController = navController){
        /*composable(route = "screen1", arguments = listOf(
            navArgument(name = "nombreUsuario"){ type = NavType.StringType}
        )){
            val nombre = it.arguments?.getString("nombreUsuario") ?: "";
            //
            screen1(navController,tareaVM,"Cesar");
        }*/

        composable(route = "screen1"){
            screen1(navController,tareaVM,"Cesar");
        }
        composable(route="screen2/{nombre}/{estado}/{descripcion}",
            arguments = listOf(
                navArgument("nombre"){type = NavType.StringType},
                navArgument("estado"){type = NavType.BoolType},
                navArgument("descripcion"){type = NavType.StringType}
            )){
            val nombre = it.arguments?.getString("nombre")?:""
            val estado = it.arguments?.getBoolean("estado")?:false
            val descripcion = it.arguments?.getString("descripcion")?:""
            screen2(navController,tareaVM,nombre,estado,descripcion);
        }
    }
}