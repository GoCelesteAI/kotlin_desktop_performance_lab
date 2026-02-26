import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun MetricsPanel(modifier: Modifier = Modifier) {
    var counts by remember { mutableStateOf(emptyMap<String, Int>()) }

    LaunchedEffect(Unit) {
        while (true) {
            counts = RecompositionTracker.getAllCounts()
            delay(500)
        }
    }

    Card(
        modifier = modifier.fillMaxHeight(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Recomposition Counts",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                TextButton(
                    onClick = { RecompositionTracker.reset() },
                    modifier = Modifier.testTag("reset_button")
                ) {
                    Text("Reset")
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            if (counts.isEmpty()) {
                Text(
                    "No data yet...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                val totalCount = counts.values.sum()
                Text(
                    "Total: $totalCount",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = countColor(totalCount / counts.size.coerceAtLeast(1))
                )
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn {
                    items(
                        counts.entries.sortedByDescending { it.value }.toList()
                    ) { (name, count) ->
                        MetricRow(name, count)
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricRow(name: String, count: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            name,
            style = MaterialTheme.typography.bodySmall,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.weight(1f)
        )
        Text(
            count.toString(),
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            fontSize = 14.sp,
            color = countColor(count)
        )
    }
}

private fun countColor(count: Int): Color {
    return when {
        count < 50 -> Color(0xFF4CAF50)
        count < 200 -> Color(0xFFFF9800)
        else -> Color(0xFFF44336)
    }
}

