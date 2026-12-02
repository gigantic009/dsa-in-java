/*
 * Problem: Partition an array into values below a, from a through b,
 * and values above b.
 * LeetCode: Not available
 * Time: O(n) | Auxiliary space: O(1)
 */

import java.util.Arrays;
import java.util.Scanner;

public class ThreeWayPartition {
    public static void partition(int[] numbers, int low, int high) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }
        if (low > high) {
            throw new IllegalArgumentException("low must not exceed high.");
        }

        int left = 0;
        int middle = 0;
        int right = numbers.length - 1;
        while (middle <= right) {
            if (numbers[middle] < low) {
                int temp = numbers[left];
                numbers[left] = numbers[middle];
                numbers[middle] = temp;
                left++;
                middle++;
            } else if (numbers[middle] > high) {
                int temp = numbers[middle];
                numbers[middle] = numbers[right];
                numbers[right] = temp;
                right--;
            } else {
                middle++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        int low = sc.nextInt();
        int high = sc.nextInt();
        if (low > high) {
            System.out.println("Invalid range");
            sc.close();
            return;
        }

        partition(numbers, low, high);
        System.out.println(Arrays.toString(numbers));
        sc.close();
    }
}
