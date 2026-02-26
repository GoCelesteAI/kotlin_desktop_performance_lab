import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun SearchAndSortBar(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    sortOrder: SortOrder,
    onSortChange: (SortOrder) -> Unit,
    modifier: Modifier = Modifier
) {
    var sortMenuExpanded by remember { mutableStateOf(false) }

    Row(
        modifier = modifier.fillMaxWidth().padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            label = { Text("Search products...") },
            singleLine = true,
            modifier = Modifier.weight(1f).testTag("search_field")
        )

        Box {
            IconButton(
                onClick = { sortMenuExpanded = true },
                modifier = Modifier.testTag("sort_button")
            ) {
                Icon(Icons.AutoMirrored.Filled.Sort, contentDescription = "Sort")
            }
            DropdownMenu(
                expanded = sortMenuExpanded,
                onDismissRequest = { sortMenuExpanded = false }
            ) {
                SortOrder.entries.forEach { order ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                order.label,
                                fontWeight = if (order == sortOrder)
                                    androidx.compose.ui.text.font.FontWeight.Bold else null
                            )
                        },
                        onClick = {
                            onSortChange(order)
                            sortMenuExpanded = false
                        },
                        modifier = Modifier.testTag("sort_${order.name.lowercase()}")
                    )
                }
            }
        }
    }
}

fun categoryColor(category: String): Color {
    return when (category) {
        "Electronics" -> Color(0xFF42A5F5)
        "Clothing" -> Color(0xFFAB47BC)
        "Home & Garden" -> Color(0xFF66BB6A)
        "Sports" -> Color(0xFFEF5350)
        "Books" -> Color(0xFFFFA726)
        "Food & Drink" -> Color(0xFF26C6DA)
        else -> Color(0xFF78909C)
    }
}
