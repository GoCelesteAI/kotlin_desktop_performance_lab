import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.runtime.SideEffect
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger

object RecompositionTracker {
    private val counts = ConcurrentHashMap<String, AtomicInteger>()

    fun track(name: String) {
        counts.getOrPut(name) { AtomicInteger(0) }.incrementAndGet()
    }

    fun getAllCounts(): Map<String, Int> {
        return counts.mapValues { it.value.get() }
    }

    fun reset() {
        counts.clear()
    }
}

@NonRestartableComposable
@Composable
fun TrackRecomposition(name: String) {
    SideEffect {
        RecompositionTracker.track(name)
    }
}

