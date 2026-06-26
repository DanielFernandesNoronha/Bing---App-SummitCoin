package com.example.myapp2.ui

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
import com.example.myapp2.R
import com.example.myapp2.entity.CriptoEntity
import com.example.myapp2.dto.CoinloreExchange
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.foundation.clickable
import androidx.compose.runtime.*
import androidx.compose.material.icons.filled.Add

// --- COMPONENTE DO ITEM DA LISTA ---
@Composable
fun CriptoItem(cripto: CriptoEntity, showDivider: Boolean = true, onClick: () -> Unit) {
    val isPositive = cripto.variacao >= 0
    val indicatorColor = if (isPositive) Color(0xFF2E7D32) else Color.Red // Verde para positivo
    val bitcoinOrange = Color(0xFFF7931B)

    Column(modifier = Modifier.clickable { onClick() }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Círculo com a sigla no lugar da imagem
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(bitcoinOrange.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = cripto.sigla,
                    fontWeight = FontWeight.Bold,
                    color = bitcoinOrange,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cripto.nome,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Black
                )
                Text(
                    text = cripto.volume24h,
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
fun HomeScreen(
    criptos: List<CriptoEntity>,
    exchanges: List<CoinloreExchange>,
    onDataChanged: () -> Unit
) {
    val lightGray = Color(0xFFF0F0F0)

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
                .verticalScroll(rememberScrollState())
        ) {
            // Título da Lista
            Text(
                text = "Summit Coin Insights",
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 12.dp),
                color = Color.Black,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Card Branco contendo a lista de moedas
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
                    if (criptos.isEmpty()) {
                        Text(
                            text = "Nenhuma moeda disponível.",
                            modifier = Modifier.padding(16.dp),
                            color = Color.Gray
                        )










                    } else {
                        criptos.forEachIndexed { index, cripto ->
                            CriptoItem(
                                cripto = cripto,
                                showDivider = index < criptos.size - 1,
                                onClick = { /* Sem ação de clique */ }
                            )
                        }
                    }







                }
            }

            // Título das Corretoras
            Text(
                text = "Principais Corretoras",
                modifier = Modifier.padding(start = 24.dp, top = 8.dp, bottom = 12.dp),
                color = Color.Black,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Card Branco contendo as corretoras
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 32.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                ) {
                    if (exchanges.isEmpty()) {
                        Text(
                            text = "Nenhuma corretora disponível.",
                            modifier = Modifier.padding(16.dp),
                            color = Color.Gray
                        )
                    } else {
                        exchanges.forEachIndexed { index, exchange ->
                            ExchangeItem(
                                exchange = exchange,
                                showDivider = index < exchanges.size - 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExchangeItem(exchange: CoinloreExchange, showDivider: Boolean = true) {
    val bitcoinOrange = Color(0xFFF7931B)
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier.clickable {
            if (!exchange.url.isNullOrEmpty()) {
                uriHandler.openUri(exchange.url)
            }
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Círculo com a inicial da corretora
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = exchange.name.take(1).uppercase(),
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = exchange.name,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Black
                )
                Text(
                    text = "Pares ativos: ${exchange.active_pairs}",
                    color = Color.Gray,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                val vol = exchange.volume_usd
                val volFormatted = when {
                    vol >= 1_000_000_000 -> String.format("U$ %.2fB", vol / 1_000_000_000.0)
                    vol >= 1_000_000 -> String.format("U$ %.2fM", vol / 1_000_000.0)
                    else -> String.format("U$ %.2f", vol)
                }
                Text(
                    text = volFormatted,
                    fontWeight = FontWeight.Bold,
                    color = bitcoinOrange
                )
                Text(
                    text = "Vol 24h",
                    color = Color.Gray,
                    style = MaterialTheme.typography.labelSmall
                )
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
