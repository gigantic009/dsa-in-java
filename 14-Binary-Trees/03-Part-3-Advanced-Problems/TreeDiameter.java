/*
 * Problem: Diameter of a Binary Tree
 * Difficulty: Easy
 * LeetCode: 543 - Diameter of Binary Tree
 *
 * Diameter is measured in edges, not nodes.
 * Time complexity: O(n), because height is calculated once per node.
 * Space complexity: O(h) due to recursion.
 */
public class TreeDiameter {
    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    // Returns subtree height in nodes and updates the best diameter in edges.
    private static int height(Node root, int[] bestDiameter) {
        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left, bestDiameter);
        int rightHeight = height(root.right, bestDiameter);

        bestDiameter[0] = Math.max(bestDiameter[0], leftHeight + rightHeight);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static int diameter(Node root) {
        int[] bestDiameter = {0};
        height(root, bestDiameter);
        return bestDiameter[0];
    }

    public static void main(String[] args) {
        // Example:
        //       1
        //      / \
        //     2   3
        //    /
        //   4
        //  /
        // 5
        // Diameter is 4 edges (5 -> 4 -> 2 -> 1 -> 3).
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.left.left = new Node(5);

        System.out.println("Diameter: " + diameter(root));
    }
    public static int diameterOfBinaryTree(Node root) {
        return diameter(root);
    }

}
