/*
 * Problem: Maximum Depth of a Binary Tree
 * Difficulty: Easy
 * LeetCode: 104 - Maximum Depth of Binary Tree
 *
 * Time complexity: O(n), because each node is visited once.
 * Space complexity: O(h), due to the recursion stack.
 */
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class MaximumDepth {
    static class Node {
        int value;
        Node left;
        Node right;
        Node(int value) {
            this.value = value;
        }
    }

    // Depth is measured in nodes along the longest root-to-leaf path.
    public static int maxDepth(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    /*
     * Builds a tree from level-order values.
     * -1 represents a missing child and is therefore reserved.
     * Extra entries without a parent are rejected.
     */
    private static Node buildTree(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Level-order values must not be null.");
        }
        if (values.length == 0) {
            return null;
        }
        if (values[0] == -1) {
            if (values.length > 1) {
                throw new IllegalArgumentException("A missing root cannot have child entries.");
            }
            return null;
        }

        Node root = new Node(values[0]);
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        int index = 1;

        while (index < values.length) {
            if (queue.isEmpty()) {
                throw new IllegalArgumentException("Extra level-order values have no parent.");
            }

            Node parent = queue.remove();
            if (values[index] != -1) {
                parent.left = new Node(values[index]);
                queue.add(parent.left);
            }
            index++;

            if (index < values.length) {
                if (values[index] != -1) {
                    parent.right = new Node(values[index]);
                    queue.add(parent.right);
                }
                index++;
            }
        }

        return root;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of level-order entries: ");
        if (!scanner.hasNextInt()) {
            System.out.println("The number of entries must be an integer.");
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("The number of entries cannot be negative.");
            scanner.close();
            return;
        }

        int[] values = new int[n];
        System.out.println("Enter level-order values (-1 for missing nodes):");
        for (int i = 0; i < n; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Every level-order value must be an integer.");
                scanner.close();
                return;
            }
            values[i] = scanner.nextInt();
        }

        try {
            Node root = buildTree(values);
            System.out.println("Maximum depth: " + maxDepth(root));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        scanner.close();
    }
}
