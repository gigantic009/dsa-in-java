/*
 * Problem: Count subarrays whose sum is divisible by k.
 * LeetCode: #974
 * Time: O(n) average | Auxiliary space: O(n)
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SubarraySumDivisibleByK {
    public static int subarraysDivByK(int[] numbers, int k) {
        if (numbers == null) {
            throw new IllegalArgumentException("Numbers must not be null.");
        }
        if (k == 0) {
            throw new IllegalArgumentException("k must not be zero.");
        }

        long divisor = Math.abs((long) k);
        Map<Long, Long> remainderFrequency = new HashMap<>();
        remainderFrequency.put(0L, 1L);

        long prefixSum = 0;
        long answer = 0;
        for (int number : numbers) {
            prefixSum = Math.addExact(prefixSum, number);
            long remainder = Math.floorMod(prefixSum, divisor);
            long previousCount = remainderFrequency.getOrDefault(remainder, 0L);
            answer = Math.addExact(answer, previousCount);
            remainderFrequency.put(remainder, Math.addExact(previousCount, 1));
        }
        return Math.toIntExact(answer);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }
        if (k == 0) {
            System.out.println("k must not be zero.");
            scanner.close();
            return;
        }

        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        try {
            System.out.println(subarraysDivByK(numbers, k));
        } catch (ArithmeticException exception) {
            System.out.println("The result does not fit in an int value.");
        }
        scanner.close();
    }
}
