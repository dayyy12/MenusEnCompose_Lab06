package com.example.usermanagerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.navigation.compose.rememberNavController
import com.example.usermanagerapp.ui.theme.UserManagerAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UserManagerAppTheme {
                // ✅ Crear un controlador de navegación
                val navController = rememberNavController()

                // ✅ Pasarlo a tu Scaffold personalizado
                CustomScaffold(navController)
            }
        }
    }
}
