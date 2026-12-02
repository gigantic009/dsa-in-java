/*
 * Problem: Sort an array containing only 0, 1 and 2.
 * Do not use a comparison-based sorting algorithm.
 * LeetCode: #75
 * Time: O(n) | Auxiliary space: O(1)
 */

import java.util.Arrays;
import java.util.Scanner;

public class Sort012 {
    public static void sort(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }
        for (int number : numbers) {
            if (number < 0 || number > 2) {
                throw new IllegalArgumentException("Only 0, 1 and 2 are allowed.");
            }
        }

        int low = 0;
        int middle = 0;
        int high = numbers.length - 1;
        while (middle <= high) {
            if (numbers[middle] == 0) {
                int temp = numbers[low];
                numbers[low] = numbers[middle];
                numbers[middle] = temp;
                low++;
                middle++;
            } else if (numbers[middle] == 1) {
                middle++;
            } else {
                int temp = numbers[middle];
                numbers[middle] = numbers[high];
                numbers[high] = temp;
                high--;
            }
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
            if (numbers[i] < 0 || numbers[i] > 2) {
                System.out.println("Only 0, 1 and 2 are allowed");
                sc.close();
                return;
            }
        }

        try {
            sort(numbers);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            sc.close();
            return;
        }
        System.out.println(Arrays.toString(numbers));
        sc.close();
    }
}
