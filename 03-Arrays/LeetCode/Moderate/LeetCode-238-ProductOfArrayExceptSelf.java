/*
 * Problem: For each index, find the product of all array elements except that index.
 * LeetCode: #238
 * Time: O(n) | Auxiliary space: O(1) excluding the output array
 */
import java.util.Scanner;

class LeetCode238ProductOfArrayExceptSelf {
    // LeetCode signature: every returned element must fit in an int.
    public static int[] productExceptSelf(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Numbers must not be null.");
        }

        int zeroCount = 0;
        int zeroIndex = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                zeroCount++;
                zeroIndex = i;
            }
        }

        int[] answer = new int[numbers.length];
        if (zeroCount >= 2) {
            return answer;
        }

        if (zeroCount == 1) {
            int product = 1;
            for (int number : numbers) {
                if (number != 0) {
                    product = Math.multiplyExact(product, number);
                }
            }
            answer[zeroIndex] = product;
            return answer;
        }

        int prefixProduct = 1;
        for (int i = 0; i < numbers.length; i++) {
            answer[i] = prefixProduct;
            if (i < numbers.length - 1) {
                prefixProduct = Math.multiplyExact(prefixProduct, numbers[i]);
            }
        }

        int suffixProduct = 1;
        for (int i = numbers.length - 1; i >= 0; i--) {
            answer[i] = Math.multiplyExact(answer[i], suffixProduct);
            if (i > 0) {
                suffixProduct = Math.multiplyExact(suffixProduct, numbers[i]);
            }
        }
        return answer;
    }

    // Long-valued console helper for inputs outside LeetCode's int-result contract.
    private static long[] productExceptSelfLong(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Numbers must not be null.");
        }

        int zeroCount = 0;
        int zeroIndex = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                zeroCount++;
                zeroIndex = i;
            }
        }

        long[] answer = new long[numbers.length];
        if (zeroCount >= 2) {
            return answer;
        }

        if (zeroCount == 1) {
            long product = 1;
            for (int number : numbers) {
                if (number != 0) {
                    product = Math.multiplyExact(product, number);
                }
            }
            answer[zeroIndex] = product;
            return answer;
        }

        long prefixProduct = 1;
        for (int i = 0; i < numbers.length; i++) {
            answer[i] = prefixProduct;
            if (i < numbers.length - 1) {
                prefixProduct = Math.multiplyExact(prefixProduct, numbers[i]);
            }
        }

        long suffixProduct = 1;
        for (int i = numbers.length - 1; i >= 0; i--) {
            answer[i] = Math.multiplyExact(answer[i], suffixProduct);
            if (i > 0) {
                suffixProduct = Math.multiplyExact(suffixProduct, numbers[i]);
            }
        }
        return answer;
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

        try {
            long[] answer = productExceptSelfLong(numbers);
            for (long value : answer) {
                System.out.print(value + " ");
            }
            System.out.println();
        } catch (ArithmeticException exception) {
            System.out.println("A product does not fit in a long value.");
        }
        scanner.close();
    }
}
