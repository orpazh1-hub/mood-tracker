package com.ogen.moodtracker.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

private val moodEmojis = listOf("😢", "😕", "😐", "🙂", "😄")
private val moodLabels = listOf("Awful", "Low", "Okay", "Good", "Great")

@Composable
fun HomeScreen(viewModel: MoodViewModel = viewModel()) {
    var selected by rememberSaveable { mutableIntStateOf(2) }
    var note by rememberSaveable { mutableStateOf("") }
    var saved by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "How are you feeling?",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Tap an emoji to log your mood",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            moodEmojis.forEachIndexed { idx, emoji ->
                val isSelected = idx == selected
                val bg by animateColorAsState(
                    if (isSelected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant,
                    label = "moodBg"
                )
                Box(
                    modifier = Modifier
                        .size(if (isSelected) 64.dp else 56.dp)
                        .clip(CircleShape)
                        .background(bg)
                        .clickable {
                            selected = idx
                            saved = false
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(emoji, fontSize = if (isSelected) 32.sp else 28.sp)
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(
            text = moodLabels[selected],
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = note,
            onValueChange = { note = it; saved = false },
            label = { Text("Add a note (optional)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            maxLines = 6
        )

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                viewModel.add(selected + 1, note)
                note = ""
                saved = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(if (saved) "Saved ✓" else "Save Mood", fontSize = 16.sp)
        }

        Spacer(Modifier.height(24.dp))
        if (saved) {
            Text(
                text = "Your mood was saved. Come back tomorrow.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
