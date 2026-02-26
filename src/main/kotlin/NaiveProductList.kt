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
fun NaiveProductList(
    products: List<Product>,
    modifier: Modifier = Modifier
) {
    TrackRecomposition("NaiveList")

    var searchQuery by remember { mutableStateOf("") }
    var sortOrder by remember { mutableStateOf(SortOrder.NAME_ASC) }
    var tickCount by remember { mutableIntStateOf(0) }

    // Ticker runs continuously
    LaunchedEffect(Unit) {
        while (true) {
            delay(500)
            tickCount++
        }
    }

    // Anti-pattern #1: Ticker read in parent body forces full recomposition
    val tickDisplay = "Tick: $tickCount"

    // Anti-pattern #2: Filter/sort as bare code — re-runs every tick
    val filteredProducts = products.filter { product ->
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
            // Ticker displayed in parent — forces whole tree recomposition
            Text(
                tickDisplay,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        LazyColumn {
            // Anti-pattern #3: items(size) with no key — positional matching
            items(filteredProducts.size) { index ->
                val product = filteredProducts[index]
                NaiveProductCard(
                    product = product,
                    // Anti-pattern #4: New lambda in loop every recomposition
                    onFavorite = {
                        product.isFavorite = !product.isFavorite
                    }
                )
            }
        }
    }
}
