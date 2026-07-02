# Financial Forecasting Example

## Exercise 7: Financial Forecasting

### Scenario
A financial forecasting tool predicts future values based on past data,
using a recursive algorithm based on a constant growth rate.

### Recursion Concept
Recursion is when a method calls itself to solve a smaller version of the
same problem, until it reaches a "base case" that can be answered directly
without further calls. It simplifies problems that have a natural
repeating structure, like calculating compound growth year over year,
since each year's value depends on the previous year's value.

### Files
- `FinancialForecast.java` – Contains the recursive
  `calculateFutureValue()` method and an iterative `calculateFutureValueOptimized()`
  version for comparison.
- `ForecastTest.java` – Test class that runs both versions and prints
  timing and analysis.

### How the recursive algorithm works
Formula: `FV = PV * (1 + rate)^years`

- **Base case**: when `years == 0`, return `presentValue` directly.
- **Recursive case**: `futureValue(years) = (1 + rate) * futureValue(years - 1)`

Each call reduces `years` by 1 until it hits the base case.

### Time Complexity
- **Time**: O(n), where n = number of years — one multiplication per
  recursive call, no repeated subproblems.
- **Space**: O(n), because each recursive call adds a new frame to the
  call stack until the base case is reached.

### Optimization
For large `years` values, deep recursion can cause a `StackOverflowError`
since each call stays on the stack until the base case resolves. The fix
is to convert the recursion into an **iterative loop**
(`calculateFutureValueOptimized()`), which computes the same result with
O(1) extra space instead of O(n) stack space, since it doesn't rely on
the call stack to track each step.

### How to run
\`\`\`
javac FinancialForecast.java ForecastTest.java
java ForecastTest
\`\`\`

### Output
See `output.png` for the execution screenshot.