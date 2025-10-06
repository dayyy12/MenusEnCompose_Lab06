package com.example.usermanagerapp

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

// 🔹 SCROLL PRINCIPAL CON NAVEGACIÓN
@Composable
fun CustomScaffold(navController: NavHostController) {
    // Estado del contador del FAB
    val counter = remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = { CustomTopBar(navController) },
        bottomBar = { CustomBottomBar(navController) },
        floatingActionButton = { CustomFAB(counter) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") { CustomContent(padding, counter) }
            composable("build") { BuildScreen() }
            composable("menu") { MenuScreen() }
            composable("favorite") { FavoriteScreen() }
            composable("delete") { DeleteScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(navController: NavHostController) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = { /* Menú lateral opcional */ }) {
                Icon(imageVector = Icons.Rounded.Menu, contentDescription = "Menú lateral")
            }
        },
        title = { Text(text = "Menús en Compose") },
        actions = {
            IconButton(onClick = { /* Buscar acción */ }) {
                Icon(imageVector = Icons.Rounded.Search, contentDescription = "Buscar")
            }
            IconButton(onClick = { navController.navigate("profile") }) {
                Icon(imageVector = Icons.Outlined.AccountCircle, contentDescription = "Perfil de usuario")
            }
        }
    )
}

@Composable
fun CustomBottomBar(navController: NavHostController) {
    BottomAppBar {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconButton(onClick = { navController.navigate("build") }) {
                Icon(Icons.Filled.Settings, contentDescription = "Configuración")
            }
            IconButton(onClick = { navController.navigate("menu") }) {
                Icon(Icons.Filled.Home, contentDescription = "Menú principal")
            }
            IconButton(onClick = { navController.navigate("favorite") }) {
                Icon(Icons.Filled.Favorite, contentDescription = "Favoritos")
            }
            IconButton(onClick = { navController.navigate("delete") }) {
                Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
            }
        }
    }
}

@Composable
fun CustomFAB(counter: MutableIntState) {
    FloatingActionButton(
        onClick = { counter.intValue++ } // Incrementa contador cada clic
    ) {
        Text(text = "+", fontSize = 24.sp)
    }
}

@Composable
fun CustomContent(padding: PaddingValues, counter: MutableIntState) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(
            text = "Has presionado el botón ${counter.intValue} veces",
            fontSize = 20.sp
        )
    }
}

// 🔹 PANTALLAS NUEVAS ASOCIADAS A CADA BOTÓN DEL MENÚ
@Composable
fun BuildScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("🔧 Pantalla de Configuración", fontSize = 24.sp)
    }
}

@Composable
fun MenuScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("🏠 Pantalla de Menú Principal", fontSize = 24.sp)
    }
}

@Composable
fun FavoriteScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("❤️ Pantalla de Favoritos", fontSize = 24.sp)
    }
}

@Composable
fun DeleteScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("🗑️ Pantalla de Eliminación", fontSize = 24.sp)
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("👤 Pantalla de Perfil de Usuario", fontSize = 24.sp)
    }
}
