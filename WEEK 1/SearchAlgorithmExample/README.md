# Search Algorithm Example

## Exercise 2: E-commerce Platform Search Function

### Scenario
The search functionality of an e-commerce platform needs to be optimized
for fast performance. This exercise implements and compares Linear Search
and Binary Search.

### Asymptotic Notation (Big O)
Big O notation describes how the runtime (or space) of an algorithm grows
as the input size grows, ignoring constant factors. It helps compare
algorithms independent of hardware or implementation details.

- **Best case**: the fewest steps possible (e.g. target is the first
  element checked).
- **Average case**: expected performance over typical/random inputs.
- **Worst case**: the maximum number of steps possible (e.g. target is
  missing, or at the very end).

### Files
- `Product.java` – Model class with `productId`, `productName`, `category`.
- `SearchAlgorithms.java` – Contains `linearSearch()` and `binarySearch()`.
- `SearchTest.java` – Test class that runs both searches and prints timing
  and complexity analysis.

### Time Complexity Comparison
| Algorithm      | Best Case | Average Case | Worst Case | Requires Sorted Data? |
|----------------|-----------|---------------|------------|------------------------|
| Linear Search  | O(1)      | O(n)          | O(n)       | No                     |
| Binary Search  | O(1)      | O(log n)      | O(log n)   | Yes                    |

### Which is more suitable?
For an e-commerce platform with a large product catalog, **Binary Search**
is generally more suitable, since O(log n) scales far better than O(n) as
the number of products grows. The trade-off is that the product data must
be kept sorted by the search key (e.g. `productId`), which usually means
maintaining a sorted index or using a database index instead of a plain
array in a real system.

### How to run
\`\`\`
javac Product.java SearchAlgorithms.java SearchTest.java
java SearchTest
\`\`\`

### Output
See `output.png` for the execution screenshot.