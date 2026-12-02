/*
 * Problem: Print every combination of r elements selected from an array of n elements.
 * Combinations are selected by index, so equal values at different positions may
 * produce identical-looking output lines.
 * LeetCode: Not available
 * Time: O(1 + C(n,r) * r) | Auxiliary space: O(r + 1) for the current combination and recursion
 */

import java.util.Scanner;

public class CombinationsOfR {

    public static void generateCombinations(int[] numbers, int r) {
        if (numbers == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }
        if (r < 0 || r > numbers.length) {
            throw new IllegalArgumentException("r must be between 0 and n.");
        }

        int[] current = new int[r];
        generate(numbers, r, 0, 0, current);
    }

    private static void generate(int[] numbers, int r, int start, int depth, int[] current) {
        // depth is how many choices are stored; once it reaches r, print the result.
        if (depth == r) {
            for (int i = 0; i < r; i++) {
                System.out.print(current[i] + " ");
            }
            System.out.println();
            return;
        }

        /*
         * Choose an index at or after start. The loop bound leaves enough elements
         * to fill all remaining positions; i + 1 prevents reusing an element and
         * ensures combinations are generated without permutation duplicates.
         */
        for (int i = start; i <= numbers.length - (r - depth); i++) {
            current[depth] = numbers[i];
            generate(numbers, r, i + 1, depth + 1, current);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        if (!sc.hasNextInt()) {
            System.out.println("Array size must be an integer.");
            sc.close();
            return;
        }

        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            sc.close();
            return;
        }

        int[] numbers = new int[n];
        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++) {
            if (!sc.hasNextInt()) {
                System.out.println("Every array value must be an integer.");
                sc.close();
                return;
            }
            numbers[i] = sc.nextInt();
        }

        System.out.print("Enter r: ");
        if (!sc.hasNextInt()) {
            System.out.println("r must be an integer.");
            sc.close();
            return;
        }

        int r = sc.nextInt();
        try {
            generateCombinations(numbers, r);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        sc.close();
    }
}
