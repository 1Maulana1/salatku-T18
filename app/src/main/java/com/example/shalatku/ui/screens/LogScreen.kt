package com.example.shalatku.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Simple activity log: today's completed prayers and tasbih rounds. */
@Composable
fun LogScreen(
    donePrayers: List<String>,
    completedRounds: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Log", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Text("Prayers done today", style = MaterialTheme.typography.titleMedium)
        if (donePrayers.isEmpty()) {
            Text("No prayers recorded yet")
        } else {
            donePrayers.forEach { Text("• $it") }
        }
        Spacer(Modifier.height(16.dp))
        Text("Tasbih rounds completed: $completedRounds", style = MaterialTheme.typography.bodyLarge)
    }
}
