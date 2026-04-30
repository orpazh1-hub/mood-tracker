package com.ogen.moodtracker.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.concurrent.TimeUnit
import kotlin.math.max
import kotlin.math.min

@Composable
fun StatsScreen(viewModel: MoodViewModel = viewModel()) {
    val entries by viewModel.entries.collectAsState()
    val avg by viewModel.weekAverage.collectAsState()
    val total by viewModel.totalCount.collectAsState()

    val weekCutoff = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(7)
    val weekEntries = entries.filter { it.timestamp >= weekCutoff }.sortedBy { it.timestamp }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                title = "Total",
                value = total.toString(),
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "7-day avg",
                value = avg?.let { String.format("%.1f", it) } ?: "—",
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "This week",
                value = weekEntries.size.toString(),
                modifier = Modifier.weight(1f)
            )
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Last 7 days",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(12.dp))
                if (weekEntries.isEmpty()) {
                    Text(
                        "No data yet for the past week.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    MoodLineChart(values = weekEntries.map { it.moodLevel })
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Distribution",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(12.dp))
                val buckets = IntArray(5)
                entries.forEach { e ->
                    val idx = (e.moodLevel - 1).coerceIn(0, 4)
                    buckets[idx]++
                }
                val maxCount = max(buckets.max(), 1)
                val emojis = listOf("😢", "😕", "😐", "🙂", "😄")
                buckets.forEachIndexed { i, count ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(emojis[i], fontSize = 20.sp, modifier = Modifier.size(28.dp))
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 8.dp)
                                .height(20.dp)
                                .weight(count.toFloat() / maxCount + 0.001f)
                                .clip(RoundedCornerShape(4.dp))
                                .background(MaterialTheme.colorScheme.primary)
                        )
                        Text(count.toString(), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun MoodLineChart(values: List<Int>) {
    val color = MaterialTheme.colorScheme.primary
    Canvas(modifier = Modifier
        .fillMaxWidth()
        .height(140.dp)
    ) {
        if (values.size < 2) return@Canvas
        val w = size.width
        val h = size.height
        val padX = 8f
        val padY = 8f
        val plotW = w - padX * 2
        val plotH = h - padY * 2
        val stepX = plotW / max(1, values.size - 1)
        val points = values.mapIndexed { i, v ->
            val x = padX + stepX * i
            val y = padY + plotH - (v.toFloat() - 1f) / 4f * plotH
            Offset(x, y)
        }
        for (i in 0 until points.lastIndex) {
            drawLine(
                color = color,
                start = points[i],
                end = points[i + 1],
                strokeWidth = 4f
            )
        }
        points.forEach { p ->
            drawCircle(color = color, radius = 6f, center = p)
        }
    }
}
