/*
 * Problem: Find the union and intersection of two sorted arrays.
 * Repeated values are printed only once.
 * LeetCode: Not available
 * Time: O(n + m) | Auxiliary space: O(n + m) for result lists
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UnionIntersectionSortedArrays {
    public static class Result {
        public final List<Integer> union;
        public final List<Integer> intersection;

        private Result(List<Integer> union, List<Integer> intersection) {
            this.union = union;
            this.intersection = intersection;
        }
    }

    public static Result unionAndIntersection(int[] first, int[] second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Input arrays must not be null.");
        }
        if (!isSorted(first) || !isSorted(second)) {
            throw new IllegalArgumentException("Both arrays must be sorted.");
        }

        int i = 0;
        int j = 0;
        List<Integer> union = new ArrayList<>();
        List<Integer> intersection = new ArrayList<>();
        while (i < first.length || j < second.length) {
            int value;
            if (j == second.length || (i < first.length && first[i] < second[j])) {
                value = first[i];
                i++;
            } else if (i == first.length || second[j] < first[i]) {
                value = second[j];
                j++;
            } else {
                value = first[i];
                i++;
                j++;
                if (intersection.isEmpty()
                        || intersection.get(intersection.size() - 1) != value) {
                    intersection.add(value);
                }
            }

            if (union.isEmpty() || union.get(union.size() - 1) != value) {
                union.add(value);
            }
        }
        return new Result(union, intersection);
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
        if (n < 0) {
            System.out.println("First array size must be non-negative.");
            sc.close();
            return;
        }
        int[] first = new int[n];
        for (int i = 0; i < n; i++) {
            first[i] = sc.nextInt();
        }
        int m = sc.nextInt();
        if (m < 0) {
            System.out.println("Second array size must be non-negative.");
            sc.close();
            return;
        }
        int[] second = new int[m];
        for (int i = 0; i < m; i++) {
            second[i] = sc.nextInt();
        }

        try {
            Result result = unionAndIntersection(first, second);
            System.out.println("Union: " + result.union);
            System.out.println("Intersection: " + result.intersection);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        sc.close();
    }
}
