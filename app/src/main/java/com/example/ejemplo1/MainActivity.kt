package com.example.ejemplo1
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ejemplo1.LoginScreen
import com.example.ejemplo1.RegistroScreen
import com.example.ejemplo1.ui.theme.Ejemplo1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejemplo1Theme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "login") {
                    composable("login") { LoginScreen(navController) }
                    composable("registro") { RegistroScreen(navController) }
                    composable("home") { HomeScreen(navController) }
                    composable("aseo") { AseoScreen(navController) }
                    composable("papas") { PapasScreen(navController) }
                    composable("gaseosas") { GaseosasScreen(navController) }
                    composable("zenu") { ZenuScreen(navController) }
                }
            }
        }
    }
}