@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.previsaonarwhal

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrevisaoTheme {
                MainScreen { startActivity(Intent(this@MainActivity, AboutActivity::class.java)) }
            }
        }
    }
}

@Composable
fun MainScreen(onAbout: () -> Unit) {
    val gradient = Brush.verticalGradient(listOf(Color(0xFF6C5CE7), Color(0xFFA29BFE)))
    Scaffold(topBar = {
        TopAppBar(title = { Text("Previsão do Tempo") }, actions = {
            IconButton(onClick = onAbout) { Icon(Icons.Default.Info, contentDescription = "Sobre") }
        })
    }) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(16.dp)) {

            Card(modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .shadow(8.dp, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp)) {
                Box(modifier = Modifier.background(gradient).fillMaxSize().padding(16.dp)) {
                    Column(modifier = Modifier.align(Alignment.CenterStart)) {
                        Text(text = "Cianorte, PR", color = Color.White, fontSize = 16.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(text = "18°C", color = Color.White, fontSize = 42.sp)
                        Text(text = "Máx 22°  Mín 16°", color = Color.White.copy(alpha = 0.9f))
                    }
                    Row(modifier = Modifier.align(Alignment.BottomStart)) {
                        SmallInfo(text = "Vento 17 km/h")
                        Spacer(modifier = Modifier.width(8.dp))
                        SmallInfo(text = "Umidade 31%")
                        Spacer(modifier = Modifier.width(8.dp))
                        SmallInfo(text = "Chuva 10%")
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = "Qualidade do ar", color = Color.White, fontSize = 14.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(text = "Boa", color = Color(0xFF8E7BFF), fontSize = 20.sp)
                        Spacer(Modifier.height(6.dp))
                        Text(text = "Índices: PM2.5 12.9 | PM10 2.1", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                }
                Card(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = "Horário do sol", color = Color.White, fontSize = 14.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(text = "06:12 - 18:52", color = Color.White.copy(alpha = 0.9f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Próximos dias", color = Color.White, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))

            val items = remember { listOf(
                Forecast("Amanhã","Ensolarado","21° / 16°"),
                Forecast("Sexta","Parcial","28° / 20°"),
                Forecast("Sábado","Chuva","25° / 21°"),
                Forecast("Domingo","Tempestade","20° / 14°"),
                Forecast("Segunda","Nublado","24° / 18°")
            )}

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items) { forecast ->
                    ForecastCard(item = forecast)
                }
            }
        }
    }
}

@Composable
fun SmallInfo(text: String) {
    Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.padding(4.dp)) {
        Box(modifier = Modifier.padding(8.dp)) {
            Text(text = text, fontSize = 12.sp, color = Color.White)
        }
    }
}

data class Forecast(val day: String, val desc: String, val temp:String)

@Composable
fun ForecastCard(item: Forecast) {
    Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(text = item.day, modifier = Modifier.weight(1f), color = Color.White)
            Text(text = item.desc, modifier = Modifier.weight(1f), color = Color.White.copy(alpha = 0.9f))
            Text(text = item.temp, color = Color.White)
        }
    }
}
