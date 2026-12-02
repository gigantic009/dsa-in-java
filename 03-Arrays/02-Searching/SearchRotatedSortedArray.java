/*
 * Problem: Search for a target in a rotated sorted array with distinct values.
 * Print its index, or -1 if it is absent.
 * LeetCode: #33
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class SearchRotatedSortedArray {
    public static int search(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        int left = 0;
        int right = numbers.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (numbers[middle] == target) {
                return middle;
            }

            if (numbers[left] <= numbers[middle]) {
                if (numbers[left] <= target && target < numbers[middle]) {
                    right = middle - 1;
                } else {
                    left = middle + 1;
                }
            } else if (numbers[middle] < target && target <= numbers[right]) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        int target = sc.nextInt();

        System.out.println(search(numbers, target));
        sc.close();
    }
}
