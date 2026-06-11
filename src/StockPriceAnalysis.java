import java.util.ArrayList;

public class StockPriceAnalysis {
    // This program analyzes stock price data using both arrays and ArrayLists.
    public static void main(String[] args){ 
        // Sample stock price data for 10 days
        float[] stockPricesArray = {
            120.5f, 122.0f, 121.5f, 123.0f, 122.0f,
            125.5f, 124.0f, 126.5f, 128.0f, 127.5f
        };
        ArrayList<Float> stockPricesList = new ArrayList<>();
        stockPricesList.add(120.5f);
        stockPricesList.add(122.0f);
        stockPricesList.add(121.5f);
        stockPricesList.add(123.0f);
        stockPricesList.add(122.0f);
        stockPricesList.add(125.5f);
        stockPricesList.add(124.0f);
        stockPricesList.add(126.5f);
        stockPricesList.add(128.0f);
        stockPricesList.add(127.5f);

        float targetPrice = 122.0f;

        // Calculate and display average stock price, maximum stock price, and occurrences of target price for both array and ArrayList
        System.out.println("Average stock price (array): " 
        + calculateAveragePrice(stockPricesArray));

        System.out.println("Average stock price (ArrayList): " 
        + calculateAveragePrice(stockPricesList));

        System.out.println("Maximum stock price (array): " 
        + findMaximumPrice(stockPricesArray));

        System.out.println("Maximum stock price (ArrayList): " 
        + findMaximumPrice(stockPricesList));
        
        System.out.println("Occurrences of " + targetPrice+ " in array: " 
        + countOccurrences(stockPricesArray, targetPrice));

        System.out.println("Occurrences of " + targetPrice + " in ArrayList: "
        + countOccurences(stockPricesList, targetPrice));

        // Compute and display cumulative sums for the ArrayList day by day
        ArrayList<Float> cumulativeSums = computeCumulativeSum(stockPricesList);
        for (int i = 0; i < cumulativeSums.size(); i++) {
            System.out.println("Day " + (i + 1) + " cumulative sum: " + cumulativeSums.get(i));
        }
    }

    // Method to calculate the average stock price from an array
    public static float calculateAveragePrice(float[] prices) {
        float total = 0.0f;
        for (int i = 0; i < prices.length; i++){
            total += prices[i];
        }
        return total / prices.length;
    }

    // Method to calculate the average stock price from an ArrayList
    public static float calculateAveragePrice(ArrayList<Float> prices){
        float total = 0.0f;
        for (int i = 0; i < prices.size(); i++){
            total += prices.get(i);

        }
        return total / prices.size();
    }

    // Method to find the maximum stock price from an array
    public static float findMaximumPrice(float[] prices){
        float max = prices[0];
        for (int i = 1; i < prices.length; i++){
            if (prices[i] >  max) {
                max = prices[i];
            }
        }
        return max;
    }

    // Method to find the maximum stock price from an ArrayList
    public static float findMaximumPrice(ArrayList<Float> prices){
        float max = prices.get(0);
        for (int i = 1; i < prices.size(); i++){
            if (prices.get(i) > max){
                max = prices.get(i);
            }
        }
        return max;
    }

    // Method to count occurrences of a target price in an array
    public static int countOccurrences(float[] stockPrices, float targetPrice){
        
        int countOccurrence = 0;
        for (int i = 0; i < stockPrices.length; i++){
            if (stockPrices[i] == targetPrice){
                countOccurrence++;
            }
        }
        return countOccurrence;
    }

    // Method to count occurrences of a target price in an ArrayList
    public static int countOccurences(ArrayList<Float> prices, float targetPrice){
        int countOccurence = 0;
        for (int i = 0; i < prices.size(); i++){
            if (prices.get(i) == targetPrice) {
                countOccurence++;
            }
        }
        return countOccurence;
    }

    // Method to compute cumulative sum of stock prices in an ArrayList
    public static ArrayList<Float> computeCumulativeSum(ArrayList<Float> prices) {
        ArrayList<Float> cumulativeSum = new ArrayList<>();
        float runningTotal = 0;
        for (int i = 0; i < prices.size(); i++){
            runningTotal += prices.get(i);
            cumulativeSum.add(runningTotal);
        }
        return cumulativeSum;

    }
    
}












