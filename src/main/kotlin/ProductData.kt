fun generateProducts(): List<Product> {
    val categories = listOf(
        "Electronics", "Clothing", "Home & Garden",
        "Sports", "Books", "Food & Drink"
    )
    val adjectives = listOf(
        "Premium", "Classic", "Deluxe", "Essential",
        "Pro", "Ultra", "Elite", "Basic",
        "Advanced", "Compact"
    )
    val nouns = mapOf(
        "Electronics" to listOf(
            "Headphones", "Speaker", "Charger", "Cable",
            "Keyboard", "Mouse", "Monitor", "Webcam",
            "Hub", "Drive"
        ),
        "Clothing" to listOf(
            "T-Shirt", "Jacket", "Hoodie", "Pants",
            "Sneakers", "Cap", "Socks", "Scarf",
            "Gloves", "Belt"
        ),
        "Home & Garden" to listOf(
            "Lamp", "Planter", "Candle", "Vase",
            "Cushion", "Rug", "Clock", "Frame",
            "Shelf", "Basket"
        ),
        "Sports" to listOf(
            "Ball", "Racket", "Mat", "Bottle",
            "Band", "Weights", "Rope", "Gloves",
            "Bag", "Timer"
        ),
        "Books" to listOf(
            "Novel", "Guide", "Manual", "Cookbook",
            "Journal", "Planner", "Atlas", "Anthology",
            "Memoir", "Textbook"
        ),
        "Food & Drink" to listOf(
            "Coffee", "Tea", "Chocolate", "Snack Bar",
            "Sauce", "Spice Mix", "Honey", "Jam",
            "Granola", "Dried Fruit"
        )
    )

    val products = mutableListOf<Product>()
    var id = 1

    for (category in categories) {
        val items = nouns[category] ?: continue
        for (adj in adjectives) {
            for (item in items) {
                if (id > 200) return products
                val price = ((id * 7 + adj.length * 3) % 150 + 5) + (id % 100) / 100.0
                val rating = 3.0 + (id * 13 % 20) / 10.0
                products.add(
                    Product(
                        id = id,
                        name = "$adj $item",
                        category = category,
                        price = price,
                        rating = rating.coerceAtMost(5.0),
                        isFavorite = id % 7 == 0
                    )
                )
                id++
            }
        }
    }
    return products
}
