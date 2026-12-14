package com.example.spaceshooter.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spaceshooter.model.GameRecord
import com.example.spaceshooter.model.Statistics
import com.example.spaceshooter.ui.components.ScreenScaffold
import com.example.spaceshooter.ui.theme.Cyan
import com.example.spaceshooter.ui.theme.Gold
import com.example.spaceshooter.ui.theme.PanelColor
import com.example.spaceshooter.ui.theme.TextPrimary
import com.example.spaceshooter.ui.theme.TextSecondary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Estadísticas y clasificación (HU-05 / T07, HU-12 / T06, T07). */
@Composable
fun RecordsScreen(records: List<GameRecord>, onBack: () -> Unit) {
    val stats = remember(records) { Statistics.from(records) }
    val ranking = remember(records) { Statistics.ranking(records) }
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()) }

    ScreenScaffold("Récords", onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxSize()) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    StatCard("Partidas", stats.gamesPlayed.toString(), Modifier.weight(1f))
                    StatCard("Mejor", stats.bestScore.toString(), Modifier.weight(1f))
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    StatCard("Nivel máx.", stats.maxLevel.toString(), Modifier.weight(1f))
                    StatCard("Victorias", stats.victories.toString(), Modifier.weight(1f))
                }
            }
            item {
                Text("Mejores puntuaciones", color = Cyan, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
            }
            if (ranking.isEmpty()) {
                item { Text("Aún no hay partidas. ¡Juega una!", color = TextSecondary, fontSize = 16.sp) }
            }
            itemsIndexed(ranking) { index, record ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(PanelColor).padding(12.dp),
                ) {
                    Text("${index + 1}.", color = if (index == 0) Gold else TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.width(40.dp))
                    Column(Modifier.weight(1f)) {
                        Text("${record.score} pts" + if (record.victory) "  ★" else "", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Nivel ${record.level} · ${record.enemiesDestroyed} enemigos · ${record.durationSeconds} s",
                            color = TextSecondary, fontSize = 13.sp,
                        )
                    }
                    Text(dateFormat.format(Date(record.dateMillis)), color = TextSecondary, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.clip(RoundedCornerShape(12.dp)).background(PanelColor).padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(value, color = Gold, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(label, color = TextSecondary, fontSize = 14.sp)
    }
}
