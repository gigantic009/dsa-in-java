/*
 * Problem: Rearrange an array so all negative elements appear on one side.
 * LeetCode: Not available
 * Time: O(n) | Auxiliary space: O(1)
 * Note: The relative order of elements is not preserved.
 */
import java.util.Arrays;
import java.util.Scanner;

public class MoveNegativesToOneSide {
    public static void moveNegatives(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        int nextNegativePosition = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                int temp = numbers[i];
                numbers[i] = numbers[nextNegativePosition];
                numbers[nextNegativePosition] = temp;
                nextNegativePosition++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        moveNegatives(numbers);
        System.out.println(Arrays.toString(numbers));
        scanner.close();
    }
}
