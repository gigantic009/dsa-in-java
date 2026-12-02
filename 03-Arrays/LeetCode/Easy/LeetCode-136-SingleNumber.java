/*
 * Problem: Find the element that occurs once when every other element
 * occurs exactly twice, using XOR.
 * LeetCode: #136
 * Time: O(n) | Auxiliary space: O(1)
 */

import java.util.Scanner;

class LeetCode136SingleNumber {
    public static int singleNumber(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }

        int answer = 0;
        for (int number : numbers) {
            answer ^= number;
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        System.out.println(singleNumber(numbers));
        sc.close();
    }
}
