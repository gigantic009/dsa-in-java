/*
 * Problem: Find the median of two sorted arrays of equal size.
 * LeetCode: Not available
 * Time: O(n) | Auxiliary space: O(1)
 */

import java.util.Scanner;

public class MedianOfEqualSortedArrays {
    public static double findMedian(int[] first, int[] second) {
        if (first == null || second == null || first.length == 0
                || first.length != second.length) {
            throw new IllegalArgumentException("Arrays must be non-null, non-empty and equal in length.");
        }
        if (!isSorted(first) || !isSorted(second)) {
            throw new IllegalArgumentException("Both arrays must be sorted.");
        }

        int n = first.length;
        int firstIndex = 0;
        int secondIndex = 0;
        int previous = 0;
        int current = 0;
        for (int count = 0; count <= n; count++) {
            previous = current;
            if (firstIndex < n
                    && (secondIndex >= n || first[firstIndex] <= second[secondIndex])) {
                current = first[firstIndex++];
            } else {
                current = second[secondIndex++];
            }
        }
        return ((long) previous + current) / 2.0;
    }

    private static boolean isSorted(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < numbers[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Arrays must be non-empty");
            sc.close();
            return;
        }
        int[] first = new int[n];
        int[] second = new int[n];
        for (int i = 0; i < n; i++) {
            first[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            second[i] = sc.nextInt();
        }

        System.out.println(findMedian(first, second));
        sc.close();
    }
}
