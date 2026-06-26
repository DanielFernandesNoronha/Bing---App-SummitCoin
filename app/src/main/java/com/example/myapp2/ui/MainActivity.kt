package com.example.myapp2.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp2.R
import com.example.myapp2.ui.theme.MyApp2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp2Theme(darkTheme = false) { // Travando em modo claro
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFAFAFA) // Fundo fixo para o título preto sempre aparecer
                ) {
                    MainComposable()
                }
            }
        }
    }
}

@Composable
fun MainComposable() {
    val context = LocalContext.current
    val bitcoinOrange = Color(0xFFF7931A)

    // Usando cores fixas para não sumirem no Modo Escuro
    val titleColor = Color.Black
    val subtitleColor = Color.Gray

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // MANTIDO EXATAMENTE COMO SOLICITADO
            Image(
                painter = painterResource(id = R.drawable.logo_bing),
                contentDescription = "Logo Bing",
                modifier = Modifier
                    .size(250.dp)
                    .offset(x = (-25).dp)
                    .offset(y = (-80).dp)
            )

            // Título travado em Preto
            Text(
                text = "Bem-vindo de volta!",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = titleColor,
                    letterSpacing = (-0.5).sp
                )
            )

            // Subtítulo travado em Cinza
            Text(
                text = "Acesse sua conta para continuar",
                style = TextStyle(
                    color = subtitleColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal
                ),
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Botão ENTRAR - Texto travado em Branco
            Button(
                onClick = {
                    val intent = Intent(context, LoginActivity::class.java)
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = bitcoinOrange,
                    contentColor = Color.White // Garante texto branco
                ),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "ENTRAR",
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        letterSpacing = 1.sp,
                        color = Color.White // Reforço da cor
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botão CADASTRAR-SE - Texto travado em Laranja
            Button(
                onClick = { 
                    val intent = Intent(context, RegisterActivity::class.java)
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = bitcoinOrange // Garante texto laranja
                ),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, bitcoinOrange)
            ) {
                Text(
                    text = "CADASTRAR-SE",
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        letterSpacing = 1.sp,
                        color = bitcoinOrange // Reforço da cor
                    )
                )
            }
        }
    }
}

@Preview
@Composable
fun MainPreview() {
    MyApp2Theme {
        MainComposable()
    }
}