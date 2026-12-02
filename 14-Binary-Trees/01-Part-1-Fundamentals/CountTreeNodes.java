/*
 * Problem: Count Total Nodes and Leaf Nodes in a Binary Tree
 * Time complexity: O(n) for each counting method.
 * Space complexity: O(h) recursion stack, where h is tree height.
 */
public class CountTreeNodes {
    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public static int countNodes(Node root) {
        if (root == null) {
            return 0;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public static int countLeaves(Node root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return countLeaves(root.left) + countLeaves(root.right);
    }

    public static void main(String[] args) {
        // Small example tree:
        //       1
        //      / \
        //     2   3
        //    /
        //   4
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);

        System.out.println("Total nodes: " + countNodes(root));
        System.out.println("Leaf nodes: " + countLeaves(root));
    }
}
