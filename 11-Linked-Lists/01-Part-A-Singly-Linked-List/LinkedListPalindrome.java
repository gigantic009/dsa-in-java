// Checks a list palindrome in O(n) time and O(1) auxiliary space.
// The second half is reversed temporarily and restored before returning.
import java.util.Scanner;

public class LinkedListPalindrome {
    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) {
            return true;
        }

        Node slow = head;
        Node fast = head;

        // Find the last node of the first half.
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondHalf = reverse(slow.next);
        slow.next = secondHalf;

        Node first = head;
        Node second = secondHalf;
        boolean result = true;

        while (second != null) {
            if (first.value != second.value) {
                result = false;
                break;
            }

            first = first.next;
            second = second.next;
        }

        // Restore the original links even when a mismatch was found.
        slow.next = reverse(secondHalf);
        return result;
    }

    private static Node reverse(Node head) {
        Node previous = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }

        return previous;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter node count: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Node count must be an integer.");
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Count cannot be negative.");
            scanner.close();
            return;
        }

        Node head = null;
        Node tail = null;
        System.out.println("Enter node values:");

        for (int i = 0; i < n; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Every node value must be an integer.");
                scanner.close();
                return;
            }

            Node node = new Node(scanner.nextInt());
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }

        System.out.println("Palindrome: " + isPalindrome(head));
        scanner.close();
    }
}
