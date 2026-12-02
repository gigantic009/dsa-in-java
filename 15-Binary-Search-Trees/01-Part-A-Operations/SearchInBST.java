/*
 * Problem: Search for a Value in a Binary Search Tree
 * Difficulty: Easy
 * LeetCode: 700 - Search in a Binary Search Tree
 * Interview practice: Standard BST search.
 *
 * Time: O(h); recursive stack: O(h).
 */

public class SearchInBST {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public static Node searchNode(Node root, int key) {
        if (root == null || root.value == key) {
            return root;
        }

        // A smaller key can only be in the left subtree.
        if (key < root.value) {
            return searchNode(root.left, key);
        }

        // A larger key can only be in the right subtree.
        return searchNode(root.right, key);
    }

    // Keep the boolean form for exercises that only need membership.
    public static boolean search(Node root, int key) {
        return searchNode(root, key) != null;
    }

    public static void main(String[] args) {
        Node root = new Node(8);
        root.left = new Node(3);
        root.right = new Node(10);
        root.left.left = new Node(1);
        root.left.right = new Node(6);

        System.out.println(search(root, 6));  // true
        System.out.println(search(root, 12)); // false
    }
    public static Node searchBST(Node root, int key) {
        return searchNode(root, key);
    }

}
