/*
 * Problem: Given tower heights and a non-negative integer k, add or subtract
 * k from each height to minimize the difference between maximum and minimum.
 * LeetCode: Not available
 * Time: O(n log n) | Auxiliary space: O(n) for the sorted copy
 */

import java.util.Arrays;
import java.util.Scanner;

public class MinimizeMaximumHeightDifference {

    public static long minimizeDifference(int[] heights, int k) {
        if (heights == null || heights.length == 0) {
            throw new IllegalArgumentException("At least one tower height is required.");
        }
        if (k < 0) {
            throw new IllegalArgumentException("k must be non-negative.");
        }

        // Work on a copy so the caller's array keeps its original order.
        int[] sortedHeights = Arrays.copyOf(heights, heights.length);

        for (int height : sortedHeights) {
            if (height < 0) {
                throw new IllegalArgumentException("Tower heights must be non-negative.");
            }
        }

        if (sortedHeights.length == 1) {
            return 0;
        }

        Arrays.sort(sortedHeights);

        // Doing nothing is always a valid baseline answer.
        int n = sortedHeights.length;
        long answer = (long) sortedHeights[n - 1] - sortedHeights[0];

        /*
         * At each split i, raise the smaller-side values by k and lower the
         * larger-side values by k. The resulting extremes can only be:
         * max(original maximum - k, previous value + k) and
         * min(original minimum + k, current value - k).
         */
        for (int i = 1; i < n; i++) {
            // Reject a lowering operation that would create a negative height.
            if ((long) sortedHeights[i] - k < 0) {
                continue;
            }

            long possibleMaximum = Math.max(
                    (long) sortedHeights[n - 1] - k,
                    (long) sortedHeights[i - 1] + k
            );
            long possibleMinimum = Math.min(
                    (long) sortedHeights[0] + k,
                    (long) sortedHeights[i] - k
            );

            long difference = possibleMaximum - possibleMinimum;
            answer = Math.min(answer, difference);
        }

        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of towers and k: ");
        if (!sc.hasNextInt()) {
            System.out.println("Array size must be an integer.");
            sc.close();
            return;
        }
        int n = sc.nextInt();

        if (!sc.hasNextInt()) {
            System.out.println("k must be an integer.");
            sc.close();
            return;
        }
        int k = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }
        if (k < 0) {
            System.out.println("k must be non-negative.");
            sc.close();
            return;
        }

        int[] heights = new int[n];
        System.out.println("Enter " + n + " non-negative heights:");
        for (int i = 0; i < n; i++) {
            if (!sc.hasNextInt()) {
                System.out.println("Every tower height must be an integer.");
                sc.close();
                return;
            }
            heights[i] = sc.nextInt();
        }

        try {
            System.out.println(minimizeDifference(heights, k));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        sc.close();
    }
}
