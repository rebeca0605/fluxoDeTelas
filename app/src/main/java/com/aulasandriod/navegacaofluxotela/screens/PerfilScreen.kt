package com.aulasandriod.navegacaofluxotela.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PerfilScreen(){
    Box(modifier = Modifier.fillMaxSize()
        .background(Color(0xFF8BFFC1))
        .padding(32.dp)
    ) {
        Text(
            text = "PERFIL",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = Color.White
        )

        Button(
            onClick = { TODO() },
            colors = ButtonDefaults.buttonColors(
                Color.White
            ),
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(text = "VOLTAR",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color(0xFF4CA977)
            )
        }
    }
}