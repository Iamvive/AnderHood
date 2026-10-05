# Graph Report - /Users/appworx/Desktop/AnderHood  (2026-07-18)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 70 nodes · 79 edges · 13 communities (10 shown, 3 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 3 edges (avg confidence: 0.8)
- Token cost: 364 input · 36 output

## Graph Freshness
- Built from commit: `faee3734`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Product State Management
- Product Data Repository
- UI Screens and Themes
- NetworkModule
- gradlew
- ExampleInstrumentedTest
- AnderHoodApplication
- ExampleUnitTest

## God Nodes (most connected - your core abstractions)
1. `ProductViewModel` - 10 edges
2. `SortOrder` - 6 edges
3. `NetworkModule` - 5 edges
4. `ProductUiState` - 5 edges
5. `ProductListScreen()` - 4 edges
6. `Success` - 4 edges
7. `AnderHoodActivity` - 3 edges
8. `ProductResponse` - 3 edges
9. `Product` - 3 edges
10. `ApiService` - 3 edges

## Surprising Connections (you probably didn't know these)
- `GreetingPreview()` --calls--> `AnderHoodTheme()`  [INFERRED]
  app/src/main/java/com/anderhood/AnderHoodActivity.kt → app/src/main/java/com/anderhood/ui/theme/Theme.kt
- `ProductItem()` --references--> `Product`  [EXTRACTED]
  app/src/main/java/com/anderhood/presentation/products/ProductListScreen.kt → app/src/main/java/com/anderhood/data/model/Product.kt
- `ProductListScreen()` --references--> `ProductViewModel`  [EXTRACTED]
  app/src/main/java/com/anderhood/presentation/products/ProductListScreen.kt → app/src/main/java/com/anderhood/presentation/products/ProductViewModel.kt

## Import Cycles
- None detected.

## Communities (13 total, 3 thin omitted)

### Community 0 - "Product State Management"
Cohesion: 0.20
Nodes (12): Error, Loading, ProductUiState, ProductViewModel, SortOrder, NONE, RATING_ASC, RATING_DESC (+4 more)

### Community 1 - "Product Data Repository"
Cohesion: 0.15
Nodes (8): Dimensions, Meta, Product, ProductResponse, Review, ApiService, ProductRepository, Result

### Community 2 - "UI Screens and Themes"
Cohesion: 0.22
Nodes (7): AnderHoodActivity, GreetingPreview(), ProductItem(), ProductListScreen(), AnderHoodTheme(), Bundle, ComponentActivity

### Community 3 - "NetworkModule"
Cohesion: 0.27
Nodes (5): NetworkModule, Context, Json, OkHttpClient, Retrofit

### Community 4 - "gradlew"
Cohesion: 0.60
Nodes (3): gradlew script, die(), warn()

## Knowledge Gaps
- **6 isolated node(s):** `Dimensions`, `Review`, `Meta`, `NONE`, `RATING_DESC` (+1 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **3 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Product` connect `Product Data Repository` to `Product State Management`, `UI Screens and Themes`?**
  _High betweenness centrality (0.266) - this node is a cross-community bridge._
- **Why does `ApiService` connect `Product Data Repository` to `NetworkModule`?**
  _High betweenness centrality (0.187) - this node is a cross-community bridge._
- **What connects `Dimensions`, `Review`, `Meta` to the rest of the system?**
  _6 weakly-connected nodes found - possible documentation gaps or missing edges._