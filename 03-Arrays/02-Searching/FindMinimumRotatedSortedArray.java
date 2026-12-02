/*
 * Problem: Find the minimum element in a rotated sorted array.
 * LeetCode: #154 (this implementation also handles duplicate values).
 * Time Complexity: O(log n) normally; O(n) in the worst case with duplicates.
 * Space Complexity: O(1)
 */

import java.util.Scanner;

public class FindMinimumRotatedSortedArray {
    public static int findMin(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }

        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (numbers[middle] > numbers[right]) {
                left = middle + 1;
            } else if (numbers[middle] < numbers[right]) {
                right = middle;
            } else {
                right--;
            }
        }
        return numbers[left];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array is empty");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println(findMin(numbers));
        sc.close();
    }
}
