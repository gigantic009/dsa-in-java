import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Generates all subsets by treating each bitmask as a subset selection. */
public class GenerateSubsetsBitmask {

    // Time and output space: O(n * 2^n).
    public static List<List<Integer>> subsets(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }
        // A lower cap avoids excessive output and memory for exponential growth.
        if (nums.length > 16) {
            throw new IllegalArgumentException("Bitmask subset generation is limited to 16 elements.");
        }
        List<List<Integer>> result = new ArrayList<>();
        int limit = 1 << nums.length; // n elements produce 2^n subset masks.

        for (int mask = 0; mask < limit; mask++) {
            List<Integer> subset = new ArrayList<>();

            for (int i = 0; i < nums.length; i++) {
                // If bit i is set, include nums[i] in this subset.
                if ((mask & (1 << i)) != 0) {
                    subset.add(nums[i]);
                }
            }

            result.add(subset);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size (at most 16 for bitmask enumeration): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Array size must be an integer.");
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        if (n < 0 || n > 16) {
            System.out.println("Please enter a size between 0 and 16.");
            scanner.close();
            return;
        }

        int[] nums = new int[n];
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Every array element must be an integer.");
                scanner.close();
                return;
            }
            nums[i] = scanner.nextInt();
        }

        System.out.println("Subsets: " + subsets(nums));
        scanner.close();
    }
}
