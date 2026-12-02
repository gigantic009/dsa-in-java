/*
 * Problem: Find the maximum profit from at most two buy-and-sell transactions.
 * LeetCode: #123
 * Time: O(n) | Auxiliary space: O(1)
 */
import java.util.Scanner;

class LeetCode123BestTimeToBuyAndSellStockIII {
    public static int maxProfit(int[] prices) {
        if (prices == null) {
            throw new IllegalArgumentException("Prices must not be null.");
        }

        long firstBuy = Long.MIN_VALUE;
        long firstSell = 0;
        long secondBuy = Long.MIN_VALUE;
        long secondSell = 0;

        for (int price : prices) {
            if (price < 0) {
                throw new IllegalArgumentException("Prices must be non-negative.");
            }
            firstBuy = Math.max(firstBuy, -(long) price);
            firstSell = Math.max(firstSell, firstBuy + price);
            secondBuy = Math.max(secondBuy, firstSell - price);
            secondSell = Math.max(secondSell, secondBuy + price);
        }
        return Math.toIntExact(secondSell);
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
            System.out.println(maxProfit(prices));
        } catch (IllegalArgumentException | ArithmeticException exception) {
            System.out.println(exception.getMessage());
        }
        scanner.close();
    }
}
