/*
 * Problem: Iterative Preorder, Inorder and Postorder Traversals
 * Difficulty: Easy
 *
 * Preorder: Node -> Left -> Right
 * Inorder: Left -> Node -> Right
 * Postorder: Left -> Right -> Node
 *
 * Time complexity: O(n) per traversal.
 * Auxiliary space: O(h) for preorder/inorder; O(n) for two-stack postorder.
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class IterativeTraversals {
    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public static List<Integer> preorder(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            Node node = stack.pop();
            result.add(node.value);

            // Push right first so left is processed first.
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }

        return result;
    }

    public static List<Integer> inorder(Node root) {
        List<Integer> result = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        Node current = root;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            result.add(current.value);
            current = current.right;
        }

        return result;
    }

    public static List<Integer> postorder(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Deque<Node> first = new ArrayDeque<>();
        Deque<Node> second = new ArrayDeque<>();
        first.push(root);

        // The second stack reverses root-right-left into left-right-root.
        while (!first.isEmpty()) {
            Node node = first.pop();
            second.push(node);

            if (node.left != null) {
                first.push(node.left);
            }
            if (node.right != null) {
                first.push(node.right);
            }
        }

        while (!second.isEmpty()) {
            result.add(second.pop().value);
        }

        return result;
    }

    public static void main(String[] args) {
        // Example tree:
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.println("Preorder: " + preorder(root));
        System.out.println("Inorder: " + inorder(root));
        System.out.println("Postorder: " + postorder(root));
    }
}
