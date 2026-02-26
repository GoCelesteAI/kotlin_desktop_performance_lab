import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun OptimizedProductList(
    products: List<StableProduct>,
    modifier: Modifier = Modifier
) {
    TrackRecomposition("OptList")

    var searchQuery by remember { mutableStateOf("") }
    var sortOrder by remember { mutableStateOf(SortOrder.NAME_ASC) }
    var tickCount by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(500)
            tickCount++
        }
    }

    // Fix #2: derivedStateOf — only recomputes when search/sort actually change
    val filteredProducts by remember(products) {
        derivedStateOf {
            products.filter { product ->
                product.name.contains(searchQuery, ignoreCase = true) ||
                        product.category.contains(searchQuery, ignoreCase = true)
            }.let { filtered ->
                when (sortOrder) {
                    SortOrder.NAME_ASC -> filtered.sortedBy { it.name }
                    SortOrder.NAME_DESC -> filtered.sortedByDescending { it.name }
                    SortOrder.PRICE_ASC -> filtered.sortedBy { it.price }
                    SortOrder.PRICE_DESC -> filtered.sortedByDescending { it.price }
                    SortOrder.RATING_DESC -> filtered.sortedByDescending { it.rating }
                }
            }
        }
    }

    // Fix #4: Remembered callback — same instance across recompositions
    val onFavorite = remember<(Int) -> Unit> {
        { id -> println("Favorite toggled: $id") }
    }

    Column(modifier = modifier.padding(16.dp)) {
        SearchAndSortBar(
            searchQuery = searchQuery,
            onSearchChange = { searchQuery = it },
            sortOrder = sortOrder,
            onSortChange = { sortOrder = it }
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "${filteredProducts.size} products",
                style = MaterialTheme.typography.bodySmall
            )
            // Bonus: Isolated TickerDisplay — only this composable recomposes on tick
            TickerDisplay(tickCount)
        }

        LazyColumn {
            // Fix #3: key = { id } for identity-based diffing
            items(
                count = filteredProducts.size,
                key = { filteredProducts[it].id }
            ) { index ->
                OptimizedProductCard(
                    product = filteredProducts[index],
                    onFavorite = onFavorite
                )
            }
        }
    }
}

@Composable
private fun TickerDisplay(tickCount: Int) {
    TrackRecomposition("TickerDisplay")
    Text(
        "Tick: $tickCount",
        style = MaterialTheme.typography.bodySmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
}
