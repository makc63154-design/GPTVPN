package com.gptvpn.app

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF0B1020)
private val Panel = Color(0xFF151E32)
private val Mint = Color(0xFF45D6A0)
private val Muted = Color(0xFF9BA9C2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("gptvpn", Context.MODE_PRIVATE)
        setContent {
            var serverIp by remember { mutableStateOf(prefs.getString("server_ip", "") ?: "") }
            var message by remember { mutableStateOf("Введите адрес вашего VPN-сервера.") }
            var attempted by remember { mutableStateOf(false) }

            MaterialTheme(colorScheme = darkColorScheme(
                background = Bg, surface = Panel, primary = Mint,
                onBackground = Color.White, onSurface = Color.White
            )) {
                Surface(modifier = Modifier.fillMaxSize(), color = Bg) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Brush.verticalGradient(listOf(Color(0xFF17233C), Bg)))
                            .padding(horizontal = 24.dp, vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(Modifier.height(24.dp))
                        Box(
                            modifier = Modifier.size(76.dp).background(
                                Brush.linearGradient(listOf(Color(0xFF2C4268), Color(0xFF17233C))),
                                RoundedCornerShape(24.dp)
                            ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("✳", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(14.dp))
                        Text("GPTVPN", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("PRIVATE CONNECTION", fontSize = 11.sp, color = Muted, letterSpacing = 2.sp)
                        Spacer(Modifier.height(38.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Lock, contentDescription = null, tint = Mint)
                            Spacer(Modifier.width(8.dp))
                            Text("VPN отключён", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.height(22.dp))
                        Button(
                            onClick = {
                                attempted = true
                                message = if (serverIp.isNotBlank()) {
                                    "Адрес сохранён. VPN-туннель пока не настроен — соединение не установлено."
                                } else {
                                    "Сначала введите IP-адрес VPN-сервера."
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Mint, contentColor = Color(0xFF062016))
                        ) {
                            Text("ПОДКЛЮЧИТЬ", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        }

                        Spacer(Modifier.height(24.dp))
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Panel),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(Modifier.padding(18.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Public, contentDescription = null, tint = Mint)
                                    Spacer(Modifier.width(9.dp))
                                    Text("IP-адрес VPN-сервера", fontWeight = FontWeight.SemiBold)
                                }
                                Spacer(Modifier.height(14.dp))
                                OutlinedTextField(
                                    value = serverIp,
                                    onValueChange = {
                                        serverIp = it
                                        prefs.edit().putString("server_ip", it).apply()
                                        attempted = false
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    placeholder = { Text("Например, 203.0.113.10", color = Muted) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Mint,
                                        unfocusedBorderColor = Color(0xFF3A4965),
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        cursorColor = Mint
                                    )
                                )
                                Spacer(Modifier.height(9.dp))
                                Text("Адрес сохраняется на устройстве.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                        Text(message, color = if (attempted) Color(0xFFFFC978) else Muted, fontSize = 13.sp)
                        Spacer(Modifier.weight(1f))
                        Text("БЕЗОПАСНОСТЬ НАЧИНАЕТСЯ С ПРОВЕРЕННОГО СЕРВЕРА", color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Прототип интерфейса • v0.1.0", color = Color(0xFF65748F), fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
