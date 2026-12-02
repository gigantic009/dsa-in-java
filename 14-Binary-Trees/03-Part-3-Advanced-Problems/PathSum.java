/*
 * Problem: Path Sum (Root-to-Leaf)
 * Difficulty: Easy
 * LeetCode: 112 - Path Sum
 *
 * Only paths ending at a leaf are accepted.
 * Time complexity: O(n).
 * Space complexity: O(h) due to recursion.
 */

public class PathSum {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public static boolean exists(Node root, int target) {
        return exists(root, (long) target);
    }

    private static boolean exists(Node root, long remainingTarget) {
        if (root == null) {
            return false;
        }

        // Widen before subtracting so paths using extreme int values do not wrap.
        remainingTarget -= root.value;

        // A path counts only if it reaches a leaf with no remainder.
        if (root.left == null && root.right == null) {
            return remainingTarget == 0;
        }

        // Check either child; one matching path is enough.
        return exists(root.left, remainingTarget)
                || exists(root.right, remainingTarget);
    }
    public static boolean hasPathSum(Node root, int targetSum) {
        return exists(root, targetSum);
    }

}
