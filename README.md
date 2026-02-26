# Performance Lab

A Compose Desktop app for visualizing recomposition optimization — toggle between Naive and Optimized implementations with live metrics showing recomposition counts.

**Kotlin Desktop Lesson 19: Performance & Profiling**

## Features

- **Naive vs Optimized Toggle** — SegmentedButtonRow switches between 5 anti-patterns and 5 fixes
- **200 Product Catalog** — LazyColumn with search, sorting, and category filtering
- **Live Metrics Panel** — Real-time recomposition counts with color-coded severity (green/orange/red)
- **Recomposition Tracker** — SideEffect + ConcurrentHashMap for thread-safe counting
- **Real-Time Ticker** — 500ms updating ticker to stress-test recomposition behavior

## Optimizations Demonstrated

1. `@Immutable` annotation on data classes
2. `derivedStateOf` for computed values
3. `key()` in LazyColumn for identity-based diffing
4. `remember` for lambda callbacks
5. Isolating volatile state into dedicated composables

## Tech Stack

- Kotlin 2.1.0
- Compose Multiplatform 1.7.3
- Material 3
- Material Icons Extended
- Compose Runtime (@Immutable, derivedStateOf, SideEffect)

## Run

```bash
./gradlew run
```

## Taught by CelesteAI
