package com.example.spaceshooter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spaceshooter.ui.components.MenuButton
import com.example.spaceshooter.ui.theme.Cyan
import com.example.spaceshooter.ui.theme.Gold
import com.example.spaceshooter.ui.theme.TextSecondary

/** Menú principal (HU-10 / T01, T02). */
@Composable
fun MenuScreen(
    bestScore: Int,
    onPlay: () -> Unit,
    onInstructions: () -> Unit,
    onRecords: () -> Unit,
    onSettings: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically),
    ) {
        Text("SPACE\nSHOOTER", color = Cyan, fontSize = 52.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, lineHeight = 54.sp)
        Text("Defiende la galaxia", color = TextSecondary, fontSize = 18.sp)
        if (bestScore > 0) Text("Récord: $bestScore", color = Gold, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        MenuButton("Jugar", onPlay)
        MenuButton("Instrucciones", onInstructions, primary = false)
        MenuButton("Récords", onRecords, primary = false)
        MenuButton("Configuración", onSettings, primary = false)
    }
}
