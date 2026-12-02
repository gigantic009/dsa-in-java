/*
 * Problem: Arrange non-negative integers to form the largest possible number.
 * LeetCode: #179
 * Time: O(n log n * k) | Space: O(n * k), where k is max token length
 */
import java.util.Arrays;
import java.util.Scanner;

class LeetCode179LargestNumber {
    public static String largestNumber(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one number.");
        }

        String[] tokens = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) {
                throw new IllegalArgumentException("Numbers must be non-negative.");
            }
            tokens[i] = String.valueOf(numbers[i]);
        }

        Arrays.sort(tokens, (first, second) ->
                (second + first).compareTo(first + second));
        if (tokens[0].equals("0")) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        for (String token : tokens) {
            result.append(token);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n == 0) {
            System.out.println("");
            scanner.close();
            return;
        }
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        try {
            System.out.println(largestNumber(numbers));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        scanner.close();
                return;
            }
            // Strings let the comparator test concatenated orders without overflow.
            numbers[i] = String.valueOf(value);
        }

        /*
         * Compare a+b against b+a. If b+a is larger, b should precede a.
         * This pairwise ordering maximizes the full concatenated result.
         */
        Arrays.sort(numbers, (first, second) ->
                (second + first).compareTo(first + second));
        if (n == 0) {
            System.out.println("");
            scanner.close();
            return;
        }
        // If the leading token is zero, all tokens must be zero.
        if (numbers[0].equals("0")) {
            System.out.println("0");
            scanner.close();
            return;
        }
        // Concatenate the sorted tokens to form the final number.
        StringBuilder result = new StringBuilder();
        for (String number : numbers) {
            result.append(number);
        }
        System.out.println(result);
        scanner.close();
    }
}
