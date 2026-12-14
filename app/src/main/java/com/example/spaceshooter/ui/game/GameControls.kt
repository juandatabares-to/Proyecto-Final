package com.example.spaceshooter.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spaceshooter.ui.theme.Orange
import com.example.spaceshooter.ui.theme.TextPrimary

/**
 * Controles táctiles (HU-02 / T04, T05, HU-10 / T04).
 * El movimiento es arrastrando el dedo en cualquier parte; el botón de disparo es grande
 * y está a la derecha, al alcance del pulgar.
 */
@Composable
fun GameControls(
    autoFire: Boolean,
    onAutoFireChange: (Boolean) -> Unit,
    onFire: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().navigationBarsPadding().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = autoFire,
                onCheckedChange = onAutoFireChange,
                modifier = Modifier.semantics { contentDescription = "Disparo automático" },
            )
            Spacer(Modifier.width(8.dp))
            Text("Auto", color = TextPrimary, fontSize = 16.sp)
        }
        Button(
            onClick = onFire,
            shape = CircleShape,
            modifier = Modifier.size(84.dp).semantics { contentDescription = "Disparar" },
            colors = ButtonDefaults.buttonColors(containerColor = Orange),
        ) {
            Text("FUEGO", fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
    }
}
