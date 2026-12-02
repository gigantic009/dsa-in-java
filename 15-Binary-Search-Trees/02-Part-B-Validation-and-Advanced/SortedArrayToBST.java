/*
 * Problem: Convert a Sorted Array to a Height-Balanced BST
 * Difficulty: Easy
 * Interview practice: Divide-and-conquer tree construction.
 *
 * Assumption: The selected range is strictly increasing.
 * Time: O(n) for the full array.
 * Recursion space: O(log n) for the balanced result.
 */

public class SortedArrayToBST {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    /**
     * Builds a height-balanced BST from the inclusive range [low, high].
     * An empty range is represented by low == high + 1.
     */
    public static Node build(int[] values, int low, int high) {
        if (values == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }

        if (low < 0 || low > values.length
                || high < -1 || high >= values.length
                || (low > high && low != high + 1)) {
            throw new IllegalArgumentException("Invalid array range.");
        }

        for (int i = low + 1; i <= high; i++) {
            if (values[i] <= values[i - 1]) {
                throw new IllegalArgumentException("The selected range must be strictly increasing.");
            }
        }

        return buildRange(values, low, high);
    }

    private static Node buildRange(int[] values, int low, int high) {
        if (low > high) {
            return null;
        }

        // Choosing the middle value keeps the left and right sides balanced.
        int middle = low + (high - low) / 2;
        Node root = new Node(values[middle]);

        root.left = buildRange(values, low, middle - 1);
        root.right = buildRange(values, middle + 1, high);

        return root;
    }

    // Inorder traversal should reproduce the original sorted range.
    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.value + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5, 6, 7};

        Node root = build(values, 0, values.length - 1);
        inorder(root); // Expected: 1 2 3 4 5 6 7
        System.out.println();
    }
}
