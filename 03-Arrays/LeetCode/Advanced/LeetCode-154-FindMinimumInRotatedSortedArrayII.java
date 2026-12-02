/*
 * Problem: Find the minimum element in a rotated sorted array that may contain duplicates.
 * LeetCode: #154
 * Time: O(log n) average | O(n) worst case with duplicates
 * Auxiliary space: O(1)
 */
import java.util.Scanner;

class LeetCode154FindMinimumInRotatedSortedArrayII {
    public static int findMin(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }

        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (numbers[middle] > numbers[right]) {
                left = middle + 1;
            } else if (numbers[middle] < numbers[right]) {
                right = middle;
            } else {
                right--;
            }
        }
        return numbers[left];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            scanner.close();
            return;
        }

        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }
        System.out.println(findMin(numbers));
        scanner.close();
    }
}
