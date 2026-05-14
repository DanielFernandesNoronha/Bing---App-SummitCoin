package com.example.myapp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapp2.ui.theme.MyApp2Theme

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Noticias : BottomNavItem("noticias", Icons.Default.Newspaper, "Notícias")
    object Previsoes : BottomNavItem("previsoes", Icons.Default.Insights, "Previsões")
    object Home : BottomNavItem("home", Icons.Default.Home, "Início")
    object Chat : BottomNavItem("chat", Icons.AutoMirrored.Filled.Chat, "Chat")
    object Profile : BottomNavItem("profile", Icons.Default.Person, "Perfil")
}

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp2Theme(darkTheme = false) {
                HomeCompose()
            }
        }
    }
}

@Composable
fun HomeCompose() {
    val navController = rememberNavController()
    val bitcoinOrange = Color(0xFFF7931B)
    val items = listOf(
        BottomNavItem.Noticias,
        BottomNavItem.Previsoes,
        BottomNavItem.Home,
        BottomNavItem.Chat,
        BottomNavItem.Profile
    )

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = bitcoinOrange,
                            indicatorColor = bitcoinOrange.copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Noticias.route) { ScreenContent("Notícias") }
            composable(BottomNavItem.Previsoes.route) { ScreenContent("Previsões") }

            composable(BottomNavItem.Home.route) {
                HomeScreen()
            }

            composable(BottomNavItem.Chat.route) { ScreenContent("Chat") }
            composable(BottomNavItem.Profile.route) { ScreenContent("Perfil") }
        }
    }
}

@Composable
fun ScreenContent(title: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    MyApp2Theme {
        HomeCompose()
    }
}
