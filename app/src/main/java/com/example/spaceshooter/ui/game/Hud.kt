package com.example.spaceshooter.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spaceshooter.game.Levels
import com.example.spaceshooter.model.GameState
import com.example.spaceshooter.ui.components.ProgressBar
import com.example.spaceshooter.ui.theme.Danger
import com.example.spaceshooter.ui.theme.Gold
import com.example.spaceshooter.ui.theme.TextPrimary
import com.example.spaceshooter.ui.theme.TextSecondary

/** HUD: vidas, puntuación, récord, nivel, mejoras activas y vida del jefe (HU-10 / T03, HU-05 / T04). */
@Composable
fun Hud(state: GameState, onPause: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = "♥".repeat(state.lives.coerceAtLeast(0)),
                    color = Danger,
                    fontSize = 22.sp,
                    modifier = Modifier.semantics { contentDescription = "Vidas: ${state.lives}" },
                )
                Text("Nivel ${state.level}/${Levels.count}", color = TextSecondary, fontSize = 14.sp)
            }
            Column(horizontalAlignment = Alignment.End, modifier = Modifier.padding(end = 12.dp)) {
                Text("${state.score.current}", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Récord ${state.score.best}", color = Gold, fontSize = 13.sp)
            }
            OutlinedButton(
                onClick = onPause,
                modifier = Modifier.size(52.dp).semantics { contentDescription = "Pausar" },
                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
            ) { Text("II", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
        }

        // Mejoras activas con su tiempo restante (HU-08).
        if (state.activePowerUps.isNotEmpty()) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                state.activePowerUps.forEach { (type, remaining) ->
                    Text(
                        text = "${type.displayName} ${remaining.toInt() + 1}s",
                        color = Color.Black,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(powerUpColor(type)).padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }
        }

        // Barra de vida del jefe (HU-09 / T03).
        state.boss?.let { boss ->
            Text("JEFE · Fase ${boss.phase}", color = Danger, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            ProgressBar(boss.healthFraction, Danger, Modifier.fillMaxWidth())
        }
    }
}
