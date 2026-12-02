/*
 * Problem: Rearrange an array so non-negative and negative values alternate.
 * Start with a non-negative value. Zero is treated as non-negative; extra values go at the end.
 * LeetCode: Not available
 * Time: O(n) | Auxiliary space: O(n)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AlternatingPositiveNegative {
    public static void rearrange(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }

        // Separate values so alternating placement does not lose either group.
        List<Integer> nonNegativeNumbers = new ArrayList<>();
        List<Integer> negativeNumbers = new ArrayList<>();
        // Zero is treated as non-negative in this implementation.
        for (int number : numbers) {
            if (number >= 0) {
                nonNegativeNumbers.add(number);
            } else {
                negativeNumbers.add(number);
            }
        }

        // Read each separated list with its own pointer and write into the original array.
        int index = 0;
        int nonNegativeIndex = 0;
        int negativeIndex = 0;
        // Place non-negative then negative values while both groups have values.
        while (nonNegativeIndex < nonNegativeNumbers.size()
                && negativeIndex < negativeNumbers.size()) {
            numbers[index] = nonNegativeNumbers.get(nonNegativeIndex);
            nonNegativeIndex++;
            index++;
            numbers[index] = negativeNumbers.get(negativeIndex);
            negativeIndex++;
            index++;
        }
        // If one group is larger, its remaining values are placed at the end.
        while (nonNegativeIndex < nonNegativeNumbers.size()) {
            numbers[index] = nonNegativeNumbers.get(nonNegativeIndex);
            nonNegativeIndex++;
            index++;
        }
        while (negativeIndex < negativeNumbers.size()) {
            numbers[index] = negativeNumbers.get(negativeIndex);
            negativeIndex++;
            index++;
        }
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
        rearrange(numbers);
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
        sc.close();
    }
}
