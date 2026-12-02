/*
 * Problem: Find the next lexicographically greater permutation.
 * If no greater permutation exists, rearrange the array into ascending order.
 * LeetCode: #31
 * Time: O(n) | Auxiliary space: O(1)
 */

import java.util.Arrays;
import java.util.Scanner;

public class NextPermutation {
    public static void nextPermutation(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        int pivot = numbers.length - 2;
        while (pivot >= 0 && numbers[pivot] >= numbers[pivot + 1]) {
            pivot--;
        }

        if (pivot >= 0) {
            int nextLarger = numbers.length - 1;
            while (numbers[nextLarger] <= numbers[pivot]) {
                nextLarger--;
            }
            int temp = numbers[pivot];
            numbers[pivot] = numbers[nextLarger];
            numbers[nextLarger] = temp;
        }

        int left = pivot + 1;
        int right = numbers.length - 1;
        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        nextPermutation(numbers);
        System.out.println(Arrays.toString(numbers));
        sc.close();
    }
}
