/*
 * Problem: Find the maximum and minimum values in an array in one traversal.
 * LeetCode: Not available
 */

import java.util.Scanner;

public class FindMaximumMinimum {
    public static int[] findMinMax(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }

        int minimum = numbers[0];
        int maximum = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            minimum = Math.min(minimum, numbers[i]);
            maximum = Math.max(maximum, numbers[i]);
        }
        return new int[] {minimum, maximum};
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

        int[] result = findMinMax(numbers);
        System.out.println("Minimum: " + result[0]);
        System.out.println("Maximum: " + result[1]);
        sc.close();
    }
}
