/*
 * Problem: Find the maximum profit from one stock purchase and one later sale.
 * LeetCode: #121
 * Time: O(n) | Auxiliary space: O(1)
 */
import java.util.Scanner;

class LeetCode121BestTimeToBuyAndSellStock {
    // LeetCode expects an int result under its stated price constraints.
    public static int maxProfit(int[] prices) {
        return Math.toIntExact(maxProfitLong(prices));
    }

    // The console example keeps a long result for unrestricted int input values.
    private static long maxProfitLong(int[] prices) {
        if (prices == null) {
            throw new IllegalArgumentException("Prices must not be null.");
        }

        for (int price : prices) {
            if (price < 0) {
                throw new IllegalArgumentException("Prices must be non-negative.");
            }
        }

        if (prices.length < 2) {
            return 0;
        }

        int minimumPrice = prices[0];
        long maximumProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            long currentProfit = (long) prices[i] - minimumPrice;
            maximumProfit = Math.max(maximumProfit, currentProfit);
            minimumPrice = Math.min(minimumPrice, prices[i]);
        }
        return maximumProfit;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }

        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = scanner.nextInt();
        }

        try {
            System.out.println(maxProfitLong(prices));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        scanner.close();
    }
}
