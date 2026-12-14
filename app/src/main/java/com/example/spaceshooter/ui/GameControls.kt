package com.example.spaceshooter.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Controles táctiles de disparo (HU-02 / T04, T05, T07).
 * No contiene lógica: solo informa las acciones del jugador mediante lambdas.
 */
@Composable
fun GameControls(
    autoFire: Boolean,
    onAutoFireChange: (Boolean) -> Unit,
    bulletSpeedRatio: Float,
    bulletSpeedRange: ClosedFloatingPointRange<Float>,
    onBulletSpeedChange: (Float) -> Unit,
    onFire: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Text(
            text = "Velocidad de disparo: ${"%.1f".format(bulletSpeedRatio)}",
            color = Color.White,
            fontSize = 14.sp,
        )
        Slider(
            value = bulletSpeedRatio,
            onValueChange = onBulletSpeedChange,
            valueRange = bulletSpeedRange,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(checked = autoFire, onCheckedChange = onAutoFireChange)
                Spacer(Modifier.width(8.dp))
                Text("Disparo automático", color = Color.White, fontSize = 14.sp)
            }
            Button(
                onClick = onFire,
                shape = CircleShape,
                modifier = Modifier.size(80.dp),   // grande para tocarlo fácilmente
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF7043)),
            ) {
                Text("FUEGO", fontSize = 13.sp)
            }
        }
    }
}
