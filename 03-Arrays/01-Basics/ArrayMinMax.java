/*
 * Problem: Find the minimum and maximum values in an array in one traversal.
 * Time: O(n) | Auxiliary space: O(1), excluding the returned pair.
 */
import java.util.Scanner;

public class ArrayMinMax {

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

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Size must be positive.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = findMinMax(arr);
        System.out.println("Minimum: " + result[0]);
        System.out.println("Maximum: " + result[1]);

        sc.close();
    }
}
