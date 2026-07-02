public class ForecastTest {

    public static void main(String[] args) {

        double presentValue = 10000;  
        double growthRate = 0.08;      
        int years = 5;

        System.out.println("---- Financial Forecasting (Recursive) ----");
        System.out.println("Present Value : " + presentValue);
        System.out.println("Growth Rate   : " + (growthRate * 100) + "%");
        System.out.println("Years         : " + years);

        long startRecursive = System.nanoTime();
        double futureValueRecursive = FinancialForecast.calculateFutureValue(presentValue, growthRate, years);
        long endRecursive = System.nanoTime();

        System.out.println("\nFuture Value (Recursive)  : " + futureValueRecursive);
        System.out.println("Time taken                : " + (endRecursive - startRecursive) + " ns");

        long startOptimized = System.nanoTime();
        double futureValueOptimized = FinancialForecast.calculateFutureValueOptimized(presentValue, growthRate, years);
        long endOptimized = System.nanoTime();

        System.out.println("\nFuture Value (Optimized)  : " + futureValueOptimized);
        System.out.println("Time taken                : " + (endOptimized - startOptimized) + " ns");

        System.out.println("\n---- Analysis ----");
        System.out.println("Recursive approach time complexity : O(n) - one call per year, no repeated subproblems");
        System.out.println("Each recursive call does constant work, so total work grows linearly with 'years'.");
        System.out.println("Space complexity is O(n) too, due to the call stack depth from recursion.");
        System.out.println("For very large 'years' values, the recursive version risks a StackOverflowError,");
        System.out.println("so converting it to an iterative loop (as shown in the optimized version)");
        System.out.println("avoids unnecessary stack usage while still producing the same result.");
    }
}