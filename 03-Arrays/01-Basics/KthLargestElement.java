/*
 * Problem: Find the kth largest element in an unsorted array.
 * Related LeetCode problem: #215. The canonical heap-based mapping is in 16-Heaps-and-Hashing.
 */

import java.util.Arrays;
import java.util.Scanner;

public class KthLargestElement {
    public static int findKthLargest(int[] numbers, int k) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }
        if (k < 1 || k > numbers.length) {
            throw new IllegalArgumentException("k must be between 1 and the array length.");
        }

        int[] sortedNumbers = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sortedNumbers);
        return sortedNumbers[sortedNumbers.length - k];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        if (k < 1 || k > n) {
            System.out.println("Invalid k");
            sc.close();
            return;
        }

        System.out.println(findKthLargest(numbers, k));
        sc.close();
    }
}
