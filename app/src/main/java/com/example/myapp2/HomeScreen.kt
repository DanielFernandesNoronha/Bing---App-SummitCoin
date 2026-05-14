package com.example.myapp2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// --- MODELO DE DADOS ---
data class Cripto(
    val nome: String,
    val descricao: String,
    val preco: Double,
    val variacao: Double,
    val porcentagem: Double,
    val imagemRes: Int
)

// --- COMPONENTE DO ITEM DA LISTA ---
@Composable
fun CriptoItem(cripto: Cripto, showDivider: Boolean = true) {
    val isPositive = cripto.variacao >= 0
    val indicatorColor = if (isPositive) Color(0xFF2E7D32) else Color.Red // Verde para positivo
    val bitcoinOrange = Color(0xFFF7931B)

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = cripto.imagemRes),
                contentDescription = null,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cripto.nome,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Black
                )
                Text(
                    text = cripto.descricao,
                    color = Color.Gray,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "U$ ${String.format("%.2f", cripto.preco)}",
                    fontWeight = FontWeight.Bold,
                    color = bitcoinOrange
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isPositive) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                        contentDescription = null,
                        tint = indicatorColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "${if (isPositive) "+" else ""}${String.format("%.2f", cripto.variacao)} (${String.format("%.2f", cripto.porcentagem)}%) hoje",
                        color = indicatorColor,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        if (showDivider) {
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                thickness = 0.5.dp,
                color = Color.LightGray.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun HomeScreen() {
    val lightGray = Color(0xFFF0F0F0)
    // Dados da lista atualizados com as imagens e variações
    val criptos = listOf(
        Cripto("Bitcoin", "Reserva de valor global", 81170.0, 472.31, 0.12, R.drawable.bitcoin),
        Cripto("Ethereum", "Smart Contracts", 2318.56, -15.40, -0.66, R.drawable.ethereum),
        Cripto("Binance Coin", "Ecossistema BSC", 620.45, 12.10, 1.98, R.drawable.binance_coin),
        Cripto("Tether", "Stablecoin Pareada", 1.0, 0.00, 0.00, R.drawable.tether)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA))
    ) {
        // Logo Bing - Fixada no topo
        Image(
            painter = painterResource(id = R.drawable.logo_bing),
            contentDescription = "Logo Bing",
            modifier = Modifier
                .size(100.dp)
                .padding(start = 5.dp)
        )

        // Área Cinza Claro com a Lista Unificada
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 85.dp)
                .background(lightGray)
                .fillMaxHeight()
        ) {
            // Título da Lista
            Text(
                text = "Summit Coin Insights",
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 12.dp),
                color = Color.Black,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Card Branco contendo a lista
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                ) {
                    criptos.forEachIndexed { index, cripto ->
                        CriptoItem(
                            cripto = cripto,
                            showDivider = index < criptos.size - 1
                        )
                    }
                }
            }
        }
    }
}
