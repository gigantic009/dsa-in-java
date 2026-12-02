import java.util.Scanner;

/**
 * Computes x^n with exponentiation by squaring.
 * Throws ArithmeticException when the exact result does not fit in a long.
 * Time: O(log n); recursive stack: O(log n).
 */
public class FastPower {
    public static long power(long x, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }

        // Any number raised to the power 0 is 1.
        if (n == 0) {
            return 1;
        }

        // Compute x^(n/2) once, then reuse it for both halves.
        long half = power(x, n / 2);
        long squared = Math.multiplyExact(half, half);

        // An odd exponent has one extra factor of x.
        return n % 2 == 0 ? squared : Math.multiplyExact(x, squared);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Base: ");
        long x = sc.nextLong();

        System.out.print("Non-negative exponent: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Exponent must be non-negative");
            sc.close();
            return;
        }

        try {
            System.out.println(power(x, n));
        } catch (ArithmeticException exception) {
            System.out.println("The exact result does not fit in a long value.");
        }
        sc.close();
    }
}
