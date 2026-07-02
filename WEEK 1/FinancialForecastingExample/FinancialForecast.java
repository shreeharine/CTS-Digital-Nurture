public class FinancialForecast {

    public static double calculateFutureValue(double presentValue, double growthRate, int years) {
        
        if (years == 0) {
            return presentValue;
        }
        
        return (1 + growthRate) * calculateFutureValue(presentValue, growthRate, years - 1);
    }

    
    public static double calculateFutureValueOptimized(double presentValue, double growthRate, int years) {
        double result = presentValue;
        for (int i = 0; i < years; i++) {
            result *= (1 + growthRate);
        }
        return result;
    }
}