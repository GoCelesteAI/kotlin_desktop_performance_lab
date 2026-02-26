import androidx.compose.runtime.Immutable

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val rating: Double,
    var isFavorite: Boolean = false
)

@Immutable
data class StableProduct(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val rating: Double,
    val isFavorite: Boolean = false
)

enum class SortOrder(val label: String) {
    NAME_ASC("Name A-Z"),
    NAME_DESC("Name Z-A"),
    PRICE_ASC("Price Low-High"),
    PRICE_DESC("Price High-Low"),
    RATING_DESC("Top Rated")
}

fun Product.toStable() = StableProduct(
    id = id,
    name = name,
    category = category,
    price = price,
    rating = rating,
    isFavorite = isFavorite
)
