// Remove the nth node from the end with a lead/lag pointer gap.
// Time: O(n); auxiliary space: O(1).
import java.util.Scanner;

public class RemoveNthFromEnd {
    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static Node remove(Node head, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive.");
        }

        Node dummy = new Node(0);
        dummy.next = head;
        Node fast = dummy;
        Node slow = dummy;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
            if (fast == null) {
                throw new IllegalArgumentException("n exceeds list length.");
            }
        }

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return dummy.next;
    }

    private static void printList(Node head) {
        while (head != null) {
            System.out.print(head.value + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter node count: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Node count must be an integer.");
            scanner.close();
            return;
        }

        int size = scanner.nextInt();
        if (size < 0) {
            System.out.println("Count cannot be negative.");
            scanner.close();
            return;
        }

        Node head = null;
        Node tail = null;
        System.out.println("Enter node values:");

        for (int i = 0; i < size; i++) {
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

        System.out.print("Enter n (counted from the end): ");
        if (!scanner.hasNextInt()) {
            System.out.println("n must be an integer.");
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        try {
            head = remove(head, n);
            printList(head);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        scanner.close();
    }
}
