package com.example.spaceshooter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spaceshooter.model.Settings
import com.example.spaceshooter.ui.components.ScreenScaffold
import com.example.spaceshooter.ui.theme.TextPrimary
import com.example.spaceshooter.ui.theme.TextSecondary

/** Configuración: música, efectos y velocidad de disparo (HU-10 / T02, HU-11 / T06, HU-02 / T07). */
@Composable
fun SettingsScreen(
    settings: Settings,
    speedRange: ClosedFloatingPointRange<Float>,
    onMusicChange: (Boolean) -> Unit,
    onSoundChange: (Boolean) -> Unit,
    onBulletSpeedChange: (Float) -> Unit,
    onBack: () -> Unit,
) {
    // Valor local mientras se arrastra; se guarda al soltar para no escribir en disco en cada movimiento.
    var speed by remember(settings.bulletSpeedRatio) { mutableFloatStateOf(settings.bulletSpeedRatio) }

    ScreenScaffold("Configuración", onBack) {
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            SwitchRow("Música", settings.musicEnabled, onMusicChange)
            SwitchRow("Efectos de sonido", settings.soundEnabled, onSoundChange)
            Column {
                Text("Velocidad de disparo: ${"%.1f".format(speed)}", color = TextPrimary, fontSize = 18.sp)
                Slider(
                    value = speed,
                    onValueChange = { speed = it },
                    onValueChangeFinished = { onBulletSpeedChange(speed) },
                    valueRange = speedRange,
                )
                Text("Qué tan rápido suben tus proyectiles.", color = TextSecondary, fontSize = 14.sp)
            }
        }
    }
}

@Composable
private fun SwitchRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, color = TextPrimary, fontSize = 18.sp, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
