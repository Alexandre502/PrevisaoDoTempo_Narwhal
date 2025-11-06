package com.example.previsaonarwhal

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val gradient = Brush.verticalGradient(listOf(Color(0xFF6C5CE7), Color(0xFFA29BFE)))
            LaunchedEffect(Unit) { delay(1000); startActivity(Intent(this@SplashActivity, MainActivity::class.java)); finish() }
            Box(modifier = Modifier.fillMaxSize().background(gradient), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Previsão do Tempo Narwhal", fontSize = 28.sp, color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Text("Mock funcional para APO", color = Color.White.copy(alpha = 0.9f))
                }
            }
        }
    }
}
