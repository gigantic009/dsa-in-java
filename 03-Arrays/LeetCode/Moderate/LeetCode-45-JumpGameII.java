/*
 * Problem: Find the minimum jumps to reach the last index.
 * Each element gives the maximum jump length from that position.
 * LeetCode #45: Jump Game II.
 * Time: O(n) | Auxiliary space: O(1)
 */

import java.util.Scanner;

class LeetCode45JumpGameII {

    public static int jump(int[] jumps) {
        if (jumps == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }

        int n = jumps.length;
        for (int jumpLength : jumps) {
            if (jumpLength < 0) {
                throw new IllegalArgumentException("Jump lengths must be non-negative.");
            }
        }

        if (n <= 1) {
            return 0;
        }

        /*
         * Treat the reachable indices as BFS layers. currentEnd marks the
         * end of the current layer; farthestReach marks the next layer's end.
         */
        int jumpCount = 0;
        int currentEnd = 0;
        int farthestReach = 0;

        for (int i = 0; i < n - 1; i++) {
            // Use long before adding so a large jump length cannot overflow.
            long reach = (long) i + jumps[i];
            int lastReachable = (int) Math.min(reach, n - 1L);
            farthestReach = Math.max(farthestReach, lastReachable);

            if (i == currentEnd) {
                // The current layer is exhausted; start the next jump.
                if (farthestReach == currentEnd) {
                    return -1;
                }

                jumpCount++;
                currentEnd = farthestReach;

                if (currentEnd >= n - 1) {
                    break;
                }
            }
        }

        return jumpCount;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Array size must be non-negative.");
            scanner.close();
            return;
        }

        int[] jumps = new int[n];
        for (int i = 0; i < n; i++) {
            jumps[i] = scanner.nextInt();
        }

        try {
            System.out.println(jump(jumps));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        scanner.close();
    }
}
