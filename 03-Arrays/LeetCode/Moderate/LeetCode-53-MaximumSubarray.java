/*
 * Problem: Find the maximum sum of a non-empty contiguous subarray.
 * LeetCode: #53
 * Time: O(n) | Auxiliary space: O(1)
 */

import java.util.Scanner;

class LeetCode53MaximumSubarray {
    public static long maxSubarraySum(int[] numbers) {\n        if (numbers == null || numbers.length == 0) {\n            throw new IllegalArgumentException(\"Array must contain at least one element.\");\n        }
        // Start with the first element so all-negative arrays work correctly.
        long currentSum = numbers[0];
        long maximumSum = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            // Either extend the current subarray or start a new one at this index.
            currentSum = Math.max(numbers[i], currentSum + numbers[i]);
            // Track the best subarray sum seen across all ending positions.
            if (currentSum > maximumSum) {
                maximumSum = currentSum;
            }
        }
        return maximumSum;
    }

    // LeetCode method name and int return type; the problem constraints fit in int.\n    public static int maxSubArray(int[] numbers) {\n        return Math.toIntExact(maxSubarraySum(numbers));\n    }\n\n    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array must contain at least one element.");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        System.out.println(maxSubarraySum(numbers));
        sc.close();
    }
}
