package com.example.previsaonarwhal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class AboutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.Start) {
                    Text(text = "Sobre", fontSize = 22.sp, color = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "App mock funcional de previsão do tempo criado para a APO. Layout adaptado para celular com Compose.", color = Color.White)
                }
            }
        }
    }
}
