package com.example.myapp2.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp2.entity.UserEntity
import com.example.myapp2.repository.user.UserRepository
import java.io.File
import java.io.FileOutputStream

@Composable
fun ProfileScreen() {
    val context = LocalContext.current
    val userRepository = UserRepository.getInstance(context)
    
    // Estado local para re-renderizar a tela ao trocar a imagem
    var currentUserState by remember { mutableStateOf(UserRepository.currentUser) }
    
    val bitcoinOrange = Color(0xFFF7931B)
    val lightGray = Color(0xFFF0F0F0)

    // Decodifica a imagem local persistida em Bitmap
    val bitmap = remember(currentUserState?.imagem) {
        val path = currentUserState?.imagem
        if (!path.isNullOrEmpty()) {
            try {
                BitmapFactory.decodeFile(path)?.asImageBitmap()
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        } else {
            null
        }
    }

    // Launcher para selecionar imagem da galeria
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null && currentUserState != null) {
            val savedPath = saveImageToInternalStorage(context, uri, currentUserState!!.id)
            if (savedPath != null) {
                val updatedUser = currentUserState!!.copy(imagem = savedPath)
                userRepository.AtualizarUsuario(updatedUser)
                UserRepository.currentUser = updatedUser
                currentUserState = updatedUser
                Toast.makeText(context, "Foto de perfil atualizada!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Erro ao salvar imagem localmente.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            // Avatar com possibilidade de clique para alterar imagem
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .clickable { imagePickerLauncher.launch("image/*") },
                contentAlignment = Alignment.BottomEnd
            ) {
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap,
                        contentDescription = "Foto de perfil",
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .border(3.dp, bitcoinOrange, CircleShape)
                            .align(Alignment.Center),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(bitcoinOrange.copy(alpha = 0.12f))
                            .border(3.dp, bitcoinOrange, CircleShape)
                            .align(Alignment.Center),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Foto Padrão",
                            modifier = Modifier.size(70.dp),
                            tint = bitcoinOrange
                        )
                    }
                }

                // Ícone indicador de câmera para alteração
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(bitcoinOrange)
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PhotoCamera,
                        contentDescription = "Alterar Foto",
                        modifier = Modifier.size(18.dp),
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "Toque para alterar a foto",
                fontSize = 13.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Informações do Usuário organizadas em um Card
            if (currentUserState != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "DADOS CADASTRAIS",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = bitcoinOrange,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        // Nome
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(bottom = 14.dp)
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(22.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Nome", fontSize = 12.sp, color = Color.Gray)
                                Text(currentUserState!!.name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
                            }
                        }

                        HorizontalDivider(color = lightGray, thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))

                        // E-mail
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(top = 10.dp)
                        ) {
                            Icon(Icons.Default.Email, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(22.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("E-mail", fontSize = 12.sp, color = Color.Gray)
                                Text(currentUserState!!.email, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
                            }
                        }
                    }
                }
            } else {
                Text("Usuário não encontrado", color = Color.Gray)
            }

            Spacer(modifier = Modifier.weight(1f))

            // Botão SAIR
            Button(
                onClick = {
                    UserRepository.currentUser = null
                    val intent = Intent(context, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    context.startActivity(intent)
                    (context as? Activity)?.finish()
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = bitcoinOrange),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("SAIR DA CONTA", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botão DELETAR
            OutlinedButton(
                onClick = {
                    if (currentUserState != null) {
                        userRepository.ExcluirConta(currentUserState!!)
                        UserRepository.currentUser = null
                        Toast.makeText(context, "Conta deletada com sucesso", Toast.LENGTH_SHORT).show()
                        val intent = Intent(context, LoginActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        context.startActivity(intent)
                        (context as? Activity)?.finish()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.5.dp, Color.Red.copy(alpha = 0.6f))
            ) {
                Text("DELETAR MINHA CONTA", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}

// Salva o stream de dados da imagem no armazenamento local privado do aplicativo
private fun saveImageToInternalStorage(context: Context, uri: Uri, userId: Int): String? {
    return try {
        val inputStream = context.contentResolver.openInputStream(uri) ?: return null
        val file = File(context.filesDir, "profile_pic_${userId}.jpg")
        val outputStream = FileOutputStream(file)
        inputStream.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }
        file.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}
