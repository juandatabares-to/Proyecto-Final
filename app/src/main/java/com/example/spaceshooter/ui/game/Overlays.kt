package com.example.spaceshooter.ui.game

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.spaceshooter.model.GameState
import com.example.spaceshooter.model.LevelPhase
import com.example.spaceshooter.ui.components.MenuButton
import com.example.spaceshooter.ui.components.Overlay
import com.example.spaceshooter.ui.theme.Cyan
import com.example.spaceshooter.ui.theme.Danger
import com.example.spaceshooter.ui.theme.Gold
import com.example.spaceshooter.ui.theme.TextPrimary
import com.example.spaceshooter.ui.theme.TextSecondary

/** Menú de pausa superpuesto (HU-04 / T06, HU-10 / T05). */
@Composable
fun PauseOverlay(onResume: () -> Unit, onRestart: () -> Unit, onMenu: () -> Unit) {
    Overlay {
        Text("PAUSA", color = TextPrimary, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        MenuButton("Continuar", onResume)
        MenuButton("Reiniciar", onRestart, primary = false)
        MenuButton("Menú principal", onMenu, primary = false)
    }
}

/** Pantalla de Game Over o de Victoria con el resultado (HU-04 / T08, T09, HU-10 / T06). */
@Composable
fun ResultOverlay(state: GameState, victory: Boolean, onRestart: () -> Unit, onMenu: () -> Unit) {
    Overlay {
        Text(
            text = if (victory) "¡VICTORIA!" else "GAME OVER",
            color = if (victory) Gold else Danger,
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold,
        )
        if (victory) Text("Derrotaste a todos los jefes", color = TextSecondary, fontSize = 16.sp)
        Text("Puntuación: ${state.score.current}", color = TextPrimary, fontSize = 22.sp)
        Text("Récord: ${state.score.best}", color = Gold, fontSize = 18.sp)
        if (state.score.isNewRecord) Text("★ ¡Nuevo récord! ★", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(
            "Nivel ${state.level} · ${state.enemiesDestroyed} enemigos · ${state.elapsedTime.toInt()} s",
            color = TextSecondary,
            fontSize = 15.sp,
        )
        MenuButton("Jugar de nuevo", onRestart)
        MenuButton("Menú principal", onMenu, primary = false)
    }
}

/** Aviso de nuevo nivel o de llegada del jefe (HU-07, HU-09 / T09). */
@Composable
fun LevelBanner(state: GameState) {
    val isBoss = state.levelPhase == LevelPhase.BOSS_WARNING
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = if (isBoss) "¡ALERTA!\nSe acerca el jefe" else "NIVEL ${state.level}",
            color = if (isBoss) Danger else Cyan,
            fontSize = if (isBoss) 34.sp else 42.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
    }
}
