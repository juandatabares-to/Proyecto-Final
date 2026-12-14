package com.example.spaceshooter.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spaceshooter.game.Levels
import com.example.spaceshooter.model.EnemyType
import com.example.spaceshooter.model.PowerUpType
import com.example.spaceshooter.ui.components.ScreenScaffold
import com.example.spaceshooter.ui.game.enemyColor
import com.example.spaceshooter.ui.game.powerUpColor
import com.example.spaceshooter.ui.theme.Cyan
import com.example.spaceshooter.ui.theme.TextPrimary
import com.example.spaceshooter.ui.theme.TextSecondary

/** Instrucciones del juego (HU-10 / T02). */
@Composable
fun InstructionsScreen(onBack: () -> Unit) {
    ScreenScaffold("Instrucciones", onBack) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Section("Controles")
            Body("• Arrastra el dedo en cualquier parte de la pantalla para mover la nave.")
            Body("• Toca FUEGO para disparar, o activa Auto para disparar solo.")
            Body("• Toca II para pausar.")

            Section("Objetivo")
            Body("Destruye enemigos para sumar puntos. Tras cierta cantidad aparece el jefe del nivel. Derrota a los ${Levels.count} jefes para ganar.")
            Body("Tienes 3 vidas. Después de un golpe la nave parpadea y es invulnerable por un momento.")

            Section("Enemigos")
            EnemyType.entries.forEach { type ->
                Legend(enemyColor(type), "${type.displayName}: ${type.points} pts · resiste ${type.health} ${if (type.health == 1) "impacto" else "impactos"}")
            }

            Section("Mejoras")
            Legend(powerUpColor(PowerUpType.SHIELD), "Escudo: absorbe un golpe.")
            Legend(powerUpColor(PowerUpType.TRIPLE_SHOT), "Triple: tres disparos en abanico.")
            Legend(powerUpColor(PowerUpType.RAPID_FIRE), "Rápido: dispara el doble de rápido.")
            Legend(powerUpColor(PowerUpType.EXTRA_LIFE), "Vida: suma una vida (máximo 5).")

            Section("Jefes")
            Body("El jefe tiene una barra de vida y 3 fases: cuanto menos vida le queda, más rápido se mueve y más disparos lanza. Apunta a su núcleo rojo: recibe el doble de daño.")
        }
    }
}

@Composable
private fun Section(text: String) {
    Text(text, color = Cyan, fontSize = 20.sp, fontWeight = FontWeight.Bold)
}

@Composable
private fun Body(text: String) {
    Text(text, color = TextPrimary, fontSize = 16.sp, lineHeight = 22.sp)
}

@Composable
private fun Legend(color: Color, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.size(18.dp).clip(CircleShape).background(color))
        Text(text, color = TextSecondary, fontSize = 15.sp)
    }
}
