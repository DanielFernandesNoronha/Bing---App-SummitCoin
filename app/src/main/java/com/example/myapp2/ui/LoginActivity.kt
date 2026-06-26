package com.example.myapp2.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp2.ui.theme.MyApp2Theme
import com.example.myapp2.repository.user.UserRepository
import android.widget.Toast

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp2Theme(darkTheme = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF7931B) // Laranja Bitcoin
                ) {
                    LoginCompose()
                }
            }
        }
    }
}

@Composable
fun LoginCompose() {
    val context = LocalContext.current
    val userRepository = UserRepository.getInstance(context)
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val bitcoinOrange = Color(0xFFF7931B)
    val techBlack = Color(0xFF010101) // Preto que o sistema não inverte
    val techWhite = Color(0xFFFFFFFE) // Branco que o sistema não inverte

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(techWhite)
    ) {
        // Topo Laranja
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
                .background(bitcoinOrange)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .imePadding()
        ) {
            // CABEÇALHO
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Bem-vindo de volta!",
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
                Text(
                    text = "Faça login para continuar",
                    style = TextStyle(
                        fontSize = 16.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                )
            }

            // ÁREA DO FORMULÁRIO
            Surface(
                modifier = Modifier.fillMaxSize(),
                shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp),
                color = techWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("E-mail ou Usuário", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = bitcoinOrange) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        textStyle = TextStyle(color = techBlack, fontSize = 16.sp), // TEXTO TRAVADO
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = techBlack,
                            unfocusedTextColor = techBlack,
                            focusedContainerColor = techWhite,
                            unfocusedContainerColor = techWhite,
                            focusedBorderColor = bitcoinOrange,
                            unfocusedBorderColor = Color.LightGray,
                            cursorColor = techBlack
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Senha", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = bitcoinOrange) },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(imageVector = image, contentDescription = null, tint = Color.Gray)
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        textStyle = TextStyle(color = techBlack, fontSize = 16.sp), // TEXTO TRAVADO
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = techBlack,
                            unfocusedTextColor = techBlack,
                            focusedContainerColor = techWhite,
                            unfocusedContainerColor = techWhite,
                            focusedBorderColor = bitcoinOrange,
                            unfocusedBorderColor = Color.LightGray,
                            cursorColor = techBlack
                        )
                    )

                    Text(
                        text = "Esqueceu a senha?",
                        modifier = Modifier.align(Alignment.End).padding(top = 8.dp).clickable { },
                        color = bitcoinOrange,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(220.dp))

                    Button(
                        onClick = {
                            val usuarioLogado = userRepository.Login(username, password)
                            if (usuarioLogado != null) {
                                UserRepository.currentUser = usuarioLogado

                                val intent = Intent(context, HomeActivity::class.java)
                                context.startActivity(intent)

                            } else {
                                // ERRO! Mostra um pop-up
                                Toast.makeText(context, "E-mail ou senha incorretos!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = bitcoinOrange),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("ENTRAR", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedButton(
                        onClick = { (context as? Activity)?.finish() },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(2.dp, bitcoinOrange)
                    ) {
                        Text("VOLTAR", color = bitcoinOrange, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Row {
                        Text("Não tem uma conta? ", color = Color.DarkGray)
                        Text("Cadastre-se", color = bitcoinOrange, fontWeight = FontWeight.Bold, modifier = Modifier.clickable {
                            val intent = Intent(context, RegisterActivity::class.java)
                            context.startActivity(intent)
                        })
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    MyApp2Theme {
        LoginCompose()
    }
}