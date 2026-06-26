package com.example.myapp2.ui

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
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.platform.LocalContext
import com.example.myapp2.repository.cripto.CriptoRepository
import com.example.myapp2.entity.CriptoEntity
import com.example.myapp2.dto.CoinloreExchange
import androidx.compose.ui.platform.LocalInspectionMode

import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import androidx.compose.ui.unit.dp

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Noticias : BottomNavItem("noticias", Icons.Default.Newspaper, "Notícias")
    object Home : BottomNavItem("home", Icons.Default.Home, "Início")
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

    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current

    val items = listOf(
        BottomNavItem.Noticias,
        BottomNavItem.Home,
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
            composable(BottomNavItem.Noticias.route) { NoticiasScreen() }
            composable(BottomNavItem.Home.route) {
                var refreshKey by remember { mutableStateOf(0) }
                var criptos by remember { mutableStateOf<List<CriptoEntity>>(emptyList()) }
                var exchanges by remember { mutableStateOf<List<CoinloreExchange>>(emptyList()) }
                var isLoading by remember { mutableStateOf(true) }
                var isError by remember { mutableStateOf(false) }







                LaunchedEffect(refreshKey) {
                    if (!isPreview) {
                        // Apenas mostra tela de carregamento na primeira inicialização se os dados estiverem vazios
                        if (criptos.isEmpty() && exchanges.isEmpty()) {
                            isLoading = true
                        }
                        isError = false







                        while (true) {
                            try {
                                val repo = CriptoRepository.getInstance(context)
                                criptos = repo.buscarMoedasDaApi()
                                exchanges = repo.buscarExchangesDaApi()
                                isError = false
                            } catch (e: Exception) {
                                e.printStackTrace()
                                // Apenas exibe tela de erro se não houver dados antigos em cache para mostrar
                                if (criptos.isEmpty()) {
                                    isError = true
                                }
                            } finally {
                                isLoading = false
                            }
                            // Aguarda 60 segundos antes de buscar novamente
                            delay(60000)
                        }







                    } else {
                        criptos = emptyList()
                        exchanges = emptyList()
                        isLoading = false
                    }
                }







                if (isLoading) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFFF7931B))
                    }
                } else if (isError) {
                    Box(
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Houve um erro ao carregar os dados da API.",
                                color = Color.Red,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )
                            Button(
                                onClick = { refreshKey++ },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF7931B))
                            ) {
                                Text("Tentar Novamente", color = Color.White)
                            }
                        }
                    }











                } else {
                    HomeScreen(
                        criptos = criptos,
                        exchanges = exchanges,
                        onDataChanged = { refreshKey++ }
                    )
                }










            }

            composable(BottomNavItem.Profile.route) { ProfileScreen() }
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
