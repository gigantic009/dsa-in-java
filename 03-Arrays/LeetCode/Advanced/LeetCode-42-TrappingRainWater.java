/*
 * Problem: Calculate how much rainwater can be trapped between bars.
 * LeetCode: #42
 * Time: O(n) | Auxiliary space: O(1)
 */
import java.util.Scanner;

class LeetCode42TrappingRainWater {
    // LeetCode expects an int result under its stated input constraints.
    public static int trap(int[] heights) {
        return Math.toIntExact(trapLong(heights));
    }

    // The console example keeps a long result for unrestricted int input values.
    private static long trapLong(int[] heights) {
        if (heights == null) {
            throw new IllegalArgumentException("Heights must not be null.");
        }

        for (int height : heights) {
            if (height < 0) {
                throw new IllegalArgumentException("Heights must be non-negative.");
            }
        }

        int left = 0;
        int right = heights.length - 1;
        int leftMaximum = 0;
        int rightMaximum = 0;
        long totalWater = 0;

        while (left < right) {
            if (heights[left] <= heights[right]) {
                leftMaximum = Math.max(leftMaximum, heights[left]);
                totalWater += leftMaximum - heights[left];
                left++;
            } else {
                rightMaximum = Math.max(rightMaximum, heights[right]);
                totalWater += rightMaximum - heights[right];
                right--;
            }
        }
        return totalWater;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }

        int[] heights = new int[n];
        for (int i = 0; i < n; i++) {
            heights[i] = scanner.nextInt();
        }

        try {
            System.out.println(trapLong(heights));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        scanner.close();
    }
}
