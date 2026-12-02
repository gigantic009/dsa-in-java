/*
 * Problem: Find the maximum product of a contiguous subarray.
 * LeetCode: #152
 * Time: O(n) | Auxiliary space: O(1)
 */
import java.util.Scanner;

class LeetCode152MaximumProductSubarray {
    public static int maxProduct(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one element.");
        }

        long maxEndingHere = numbers[0];
        long minEndingHere = numbers[0];
        long maximumProduct = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            long value = numbers[i];
            if (value < 0) {
                long temp = maxEndingHere;
                maxEndingHere = minEndingHere;
                minEndingHere = temp;
            }

            maxEndingHere = Math.max(value, Math.multiplyExact(maxEndingHere, value));
            minEndingHere = Math.min(value, Math.multiplyExact(minEndingHere, value));
            maximumProduct = Math.max(maximumProduct, maxEndingHere);
        }
        return Math.toIntExact(maximumProduct);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array must contain at least one element.");
            scanner.close();
            return;
        }

        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }
        try {
            System.out.println(maxProduct(numbers));
        } catch (ArithmeticException exception) {
            System.out.println("The result does not fit in an int value.");
        }
        scanner.close();
    }
}
