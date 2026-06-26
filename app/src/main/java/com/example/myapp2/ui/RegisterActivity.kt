package com.example.myapp2.ui

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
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
import androidx.compose.material.icons.filled.Person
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
import com.example.myapp2.entity.UserEntity
import com.example.myapp2.repository.user.UserRepository
import com.example.myapp2.ui.theme.MyApp2Theme

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp2Theme(darkTheme = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF7931B) // Laranja Bitcoin
                ) {
                    RegisterCompose()
                }
            }
        }
    }
}

@Composable
fun RegisterCompose() {
    val context = LocalContext.current
    val userRepository = UserRepository.getInstance(context)

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPassword by remember { mutableStateOf("") }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val bitcoinOrange = Color(0xFFF7931B)
    val techBlack = Color(0xFF010101)
    val techWhite = Color(0xFFFFFFFE)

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
                    text = "Criar Conta",
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
                Text(
                    text = "Junte-se à Summit Coin Insights",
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

                    // CAMPO NOME
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Nome Completo", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = bitcoinOrange) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        textStyle = TextStyle(color = techBlack, fontSize = 16.sp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = techBlack, unfocusedTextColor = techBlack,
                            focusedContainerColor = techWhite, unfocusedContainerColor = techWhite,
                            focusedBorderColor = bitcoinOrange, unfocusedBorderColor = Color.LightGray,
                            cursorColor = techBlack
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // CAMPO E-MAIL
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("E-mail", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = bitcoinOrange) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        textStyle = TextStyle(color = techBlack, fontSize = 16.sp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = techBlack, unfocusedTextColor = techBlack,
                            focusedContainerColor = techWhite, unfocusedContainerColor = techWhite,
                            focusedBorderColor = bitcoinOrange, unfocusedBorderColor = Color.LightGray,
                            cursorColor = techBlack
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // CAMPO SENHA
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
                        textStyle = TextStyle(color = techBlack, fontSize = 16.sp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = techBlack, unfocusedTextColor = techBlack,
                            focusedContainerColor = techWhite, unfocusedContainerColor = techWhite,
                            focusedBorderColor = bitcoinOrange, unfocusedBorderColor = Color.LightGray,
                            cursorColor = techBlack
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // CAMPO CONFIRMAR SENHA
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = { Text("Confirmar Senha", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = bitcoinOrange) },
                        visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            val image = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                Icon(imageVector = image, contentDescription = null, tint = Color.Gray)
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        textStyle = TextStyle(color = techBlack, fontSize = 16.sp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = techBlack, unfocusedTextColor = techBlack,
                            focusedContainerColor = techWhite, unfocusedContainerColor = techWhite,
                            focusedBorderColor = bitcoinOrange, unfocusedBorderColor = Color.LightGray,
                            cursorColor = techBlack
                        )
                    )

                    Spacer(modifier = Modifier.height(48.dp)) // Empurra os botões para baixo

                    // BOTÃO CADASTRAR
                    Button(
                        onClick = {
                            if (name.isNotBlank() && email.isNotBlank() && password.isNotBlank() && confirmPassword.isNotBlank()) {
                                if (password == confirmPassword) {
                                    // ATENÇÃO AQUI: Verifique se os nomes (nome, email, senha) batem
                                    // com os nomes que você colocou lá no seu arquivo UserEntity.kt!
                                    // O id = 0 é padrão para o Room gerar o ID automaticamente (autoincrement).
                                    val novoUsuario = UserEntity(
                                        id = 0,
                                        name = name,     // Corrigido para 'name'
                                        email = email,
                                        senha = password,
                                        imagem = null    // Adicionado o campo da imagem
                                    )
                                    userRepository.NovoUsuario(novoUsuario)

                                    // Salva no banco de dados

                                    Toast.makeText(context, "Conta criada com sucesso!", Toast.LENGTH_SHORT).show()

                                    // Fecha a tela de cadastro e volta para o Login
                                    (context as? Activity)?.finish()
                                } else {
                                    Toast.makeText(context, "As senhas não coincidem!", Toast.LENGTH_SHORT).show()
                                }
                            } else {
                                Toast.makeText(context, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = bitcoinOrange),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("CRIAR CONTA", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // BOTÃO VOLTAR
                    OutlinedButton(
                        onClick = { (context as? Activity)?.finish() },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(2.dp, bitcoinOrange)
                    ) {
                        Text("VOLTAR", color = bitcoinOrange, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterPreview() {
    MyApp2Theme {
        RegisterCompose()
    }
}
