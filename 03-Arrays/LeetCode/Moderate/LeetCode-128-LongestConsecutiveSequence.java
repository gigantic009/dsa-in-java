/*
 * Problem: Find the length of the longest consecutive sequence
 * in an unsorted array.
 * LeetCode: #128
 * Time: O(n) average | Auxiliary space: O(n)
 */

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class LeetCode128LongestConsecutiveSequence {
    public static int longestConsecutive(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            sc.close();
            return;
        }
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
        }
        System.out.println(longestConsecutive(values));
        sc.close();
    }
}
