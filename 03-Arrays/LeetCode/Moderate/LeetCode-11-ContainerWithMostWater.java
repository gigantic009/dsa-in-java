/*
 * Problem: Find the maximum water a pair of vertical lines can contain.
 * LeetCode: #11
 * Time: O(n) | Auxiliary space: O(1)
 */
import java.util.Scanner;

class LeetCode11ContainerWithMostWater {
    // LeetCode expects an int result under its stated input constraints.
    public static int maxArea(int[] heights) {
        return Math.toIntExact(maxAreaLong(heights));
    }

    // The console example keeps a long result for unrestricted int input values.
    private static long maxAreaLong(int[] heights) {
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
        long maximumArea = 0;
        while (left < right) {
            int width = right - left;
            int smallerHeight = Math.min(heights[left], heights[right]);
            long currentArea = (long) width * smallerHeight;
            maximumArea = Math.max(maximumArea, currentArea);

            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maximumArea;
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
            System.out.println(maxAreaLong(heights));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        scanner.close();
    }
}
