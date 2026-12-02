/*
 * Problem: Find the median of two sorted arrays of possibly different lengths.
 * LeetCode: #4
 * Time: O(log(min(n, m))) | Auxiliary space: O(1)
 */
import java.util.Scanner;

class LeetCode4MedianOfTwoSortedArrays {
    // Both input arrays must be sorted in non-decreasing order.
    public static double findMedian(int[] first, int[] second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Arrays must not be null.");
        }
        if (first.length == 0 && second.length == 0) {
            throw new IllegalArgumentException("At least one array must be non-empty.");
        }

        // Binary search must be performed on the smaller array.
        if (first.length > second.length) {
            return findMedian(second, first);
        }

        int n = first.length;
        int m = second.length;
        long totalLength = (long) n + m;
        int left = 0;
        int right = n;

        while (left <= right) {
            int firstPartition = left + (right - left) / 2;
            int secondPartition = (int) ((totalLength + 1) / 2) - firstPartition;

            int firstLeft = firstPartition == 0
                    ? Integer.MIN_VALUE : first[firstPartition - 1];
            int firstRight = firstPartition == n
                    ? Integer.MAX_VALUE : first[firstPartition];
            int secondLeft = secondPartition == 0
                    ? Integer.MIN_VALUE : second[secondPartition - 1];
            int secondRight = secondPartition == m
                    ? Integer.MAX_VALUE : second[secondPartition];

            if (firstLeft <= secondRight && secondLeft <= firstRight) {
                if (totalLength % 2 == 1) {
                    return Math.max(firstLeft, secondLeft);
                }

                long middleLeft = Math.max(firstLeft, secondLeft);
                long middleRight = Math.min(firstRight, secondRight);
                return (middleLeft + middleRight) / 2.0;
            }

            if (firstLeft > secondRight) {
                right = firstPartition - 1;
            } else {
                left = firstPartition + 1;
            }
        }

        throw new IllegalArgumentException("Arrays must be sorted.");
    }

    public static double findMedianSortedArrays(int[] first, int[] second) {
        return findMedian(first, second);
    }

    private static boolean isSorted(int[] values) {
        for (int i = 1; i < values.length; i++) {
            if (values[i] < values[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }

        int[] first = new int[n];
        for (int i = 0; i < n; i++) {
            first[i] = scanner.nextInt();
        }

        int m = scanner.nextInt();
        if (m < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }

        int[] second = new int[m];
        for (int i = 0; i < m; i++) {
            second[i] = scanner.nextInt();
        }

        if (n == 0 && m == 0) {
            System.out.println("Both arrays are empty.");
            scanner.close();
            return;
        }

        if (!isSorted(first) || !isSorted(second)) {
            System.out.println("Both arrays must be sorted in non-decreasing order.");
            scanner.close();
            return;
        }

        System.out.println(findMedianSortedArrays(first, second));
        scanner.close();
    }
}
