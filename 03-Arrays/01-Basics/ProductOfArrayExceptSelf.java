/*
 * Problem: For each index, find the product of all array elements
 * except the element at that index. Do not use division.
 * Related LeetCode: #238; this long[] variant is not the exact judge signature.
 * Time Complexity: O(n)
 * Space Complexity: O(1) extra space, excluding the output array.
 */

import java.util.Scanner;

public class ProductOfArrayExceptSelf {
    public static long[] productExceptSelf(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        int n = numbers.length;
        long[] answer = new long[n];
        int zeroCount = 0;
        int zeroIndex = -1;
        for (int i = 0; i < n; i++) {
            if (numbers[i] == 0) {
                zeroCount++;
                zeroIndex = i;
            }
        }

        if (zeroCount > 1) {
            return answer;
        }
        if (zeroCount == 1) {
            long product = 1;
            for (int number : numbers) {
                if (number != 0) {
                    product = Math.multiplyExact(product, number);
                }
            }
            answer[zeroIndex] = product;
            return answer;
        }

        long prefixProduct = 1;
        /*
         * At each index, save the product of values strictly to its left.
         * The prefix is updated only after storing it, so numbers[i] is excluded.
         */
        for (int i = 0; i < n; i++) {
            answer[i] = prefixProduct;
            if (i < n - 1) {
                prefixProduct = Math.multiplyExact(prefixProduct, numbers[i]);
            }
        }

        /*
         * Walk backward with a suffix product (values strictly to the right).
         * Multiply it into the saved prefix to get the product excluding index i.
         * No division is needed. Zero cases were handled before these passes.
         * Math.multiplyExact reports a result that cannot fit in a long.
         */
        long suffixProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] = Math.multiplyExact(answer[i], suffixProduct);
            if (i > 0) {
                suffixProduct = Math.multiplyExact(suffixProduct, numbers[i]);
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        try {
            long[] answer = productExceptSelf(numbers);
            for (long value : answer) {
                System.out.print(value + " ");
            }
            System.out.println();
        } catch (ArithmeticException exception) {
            System.out.println("A required product does not fit in a long value.");
        }
        sc.close();
    }
}
