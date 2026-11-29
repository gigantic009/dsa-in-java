/*
 * Problem: Arrange non-negative integers to form the largest possible number.
 * LeetCode: #179
 * Time: O(n log n * k), where k is the maximum token length.
 */

import java.util.Arrays;
import java.util.Scanner;

public class ArrangeNumbersForLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid size");
            sc.close();
            return;
        }
        if (n == 0) {
            System.out.println("");
            sc.close();
            return;
        }

        String[] numbers = new String[n];
        for (int i = 0; i < n; i++) {
            String token = sc.next();

            // Only non-negative integer tokens are accepted.
            if (!token.matches("\\d+")) {
                System.out.println("Inputs must be non-negative integers");
                sc.close();
                return;
            }

            // Remove leading zeros so the final result is in canonical form.
            int firstNonZero = 0;
            while (firstNonZero < token.length() - 1
                    && token.charAt(firstNonZero) == '0') {
                firstNonZero++;
            }
            numbers[i] = token.substring(firstNonZero);
        }

        /*
         * For a pair a and b, compare ab with ba.
         * Whichever concatenation is larger determines which token comes first.
         */
        Arrays.sort(numbers, (first, second) ->
                (second + first).compareTo(first + second));

        if (numbers[0].equals("0")) {
            System.out.println("0");
            sc.close();
            return;
        }

        StringBuilder result = new StringBuilder();
        for (String number : numbers) {
            result.append(number);
        }

        System.out.println(result);
        sc.close();
    }
}
