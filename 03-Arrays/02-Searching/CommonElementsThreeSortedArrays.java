/*
 * Problem: Print the common elements present in three sorted arrays.
 * LeetCode: Not available
 * Time: O(n + m + k) | Auxiliary space: O(c), where c is the number of common values
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommonElementsThreeSortedArrays {
    public static List<Integer> findCommon(int[] first, int[] second, int[] third) {
        if (first == null || second == null || third == null) {
            throw new IllegalArgumentException("Input arrays must not be null.");
        }
        if (!isSorted(first) || !isSorted(second) || !isSorted(third)) {
            throw new IllegalArgumentException("All three arrays must be sorted.");
        }

        int i = 0;
        int j = 0;
        int p = 0;
        List<Integer> common = new ArrayList<>();
        while (i < first.length && j < second.length && p < third.length) {
            if (first[i] == second[j] && second[j] == third[p]) {
                int value = first[i];
                if (common.isEmpty() || common.get(common.size() - 1) != value) {
                    common.add(value);
                }
                i++;
                j++;
                p++;
            } else {
                int smallest = Math.min(first[i], Math.min(second[j], third[p]));
                while (i < first.length && first[i] == smallest) {
                    i++;
                }
                while (j < second.length && second[j] == smallest) {
                    j++;
                }
                while (p < third.length && third[p] == smallest) {
                    p++;
                }
            }
        }
        return common;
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
            System.out.println("Array size must be non-negative.");
            sc.close();
            return;
        }
        int[] first = new int[n];
        for (int i = 0; i < n; i++) {
            first[i] = sc.nextInt();
        }
        int m = sc.nextInt();
        if (m < 0) {
            System.out.println("Array size must be non-negative.");
            sc.close();
            return;
        }
        int[] second = new int[m];
        for (int i = 0; i < m; i++) {
            second[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        if (k < 0) {
            System.out.println("Array size must be non-negative.");
            sc.close();
            return;
        }
        int[] third = new int[k];
        for (int i = 0; i < k; i++) {
            third[i] = sc.nextInt();
        }

        try {
            System.out.println(findCommon(first, second, third));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        sc.close();
    }
}
