/*
 * Problem: Find the length of the longest consecutive sequence in an unsorted array.
 * LeetCode: #128
 * Time: O(n) average | Auxiliary space: O(n)
 */
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class LeetCode128LongestConsecutiveSequence {
    public static int longestConsecutive(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        Set<Integer> numbers = new HashSet<>();
        for (int value : values) {
            numbers.add(value);
        }

        int longestLength = 0;
        for (int number : numbers) {
            if (number == Integer.MIN_VALUE || !numbers.contains(number - 1)) {
                int currentLength = 1;
                long nextNumber = (long) number + 1;
                while (nextNumber <= Integer.MAX_VALUE
                        && numbers.contains((int) nextNumber)) {
                    currentLength++;
                    nextNumber++;
                }
                longestLength = Math.max(longestLength, currentLength);
            }
        }
        return longestLength;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }

        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }
        System.out.println(longestConsecutive(values));
        scanner.close();
    }
}
