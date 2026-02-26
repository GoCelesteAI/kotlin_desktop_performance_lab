import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

enum class LabMode(val label: String) {
    NAIVE("Naive"),
    OPTIMIZED("Optimized")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppContent() {
    var mode by remember { mutableStateOf(LabMode.NAIVE) }
    val products = remember { generateProducts() }
    val stableProducts = remember(products) { products.map { it.toStable() } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Performance Lab",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    SingleChoiceSegmentedButtonRow(
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        LabMode.entries.forEachIndexed { index, labMode ->
                            SegmentedButton(
                                selected = mode == labMode,
                                onClick = {
                                    mode = labMode
                                    RecompositionTracker.reset()
                                },
                                shape = SegmentedButtonDefaults.itemShape(
                                    index = index,
                                    count = LabMode.entries.size
                                ),
                                modifier = Modifier.testTag(
                                    "mode_${labMode.name.lowercase()}"
                                )
                            ) {
                                Text(labMode.label)
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (mode) {
                LabMode.NAIVE -> NaiveProductList(
                    products = products,
                    modifier = Modifier.weight(1f)
                )
                LabMode.OPTIMIZED -> OptimizedProductList(
                    products = stableProducts,
                    modifier = Modifier.weight(1f)
                )
            }

            MetricsPanel(
                modifier = Modifier.width(280.dp)
            )
        }
    }
}
