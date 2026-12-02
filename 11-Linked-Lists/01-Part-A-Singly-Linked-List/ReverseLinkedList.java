// Reverse a singly linked list iteratively by changing link directions.
import java.util.Scanner;

public class ReverseLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node reverse(Node head) {
        Node previous = null;
        Node current = head;

        while (current != null) {
            Node nextNode = current.next;
            current.next = previous;
            previous = current;
            current = nextNode;
        }

        return previous;
    }

    private static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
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

        System.out.print("Original list: ");
        printList(head);
        System.out.print("Reversed list: ");
        printList(reverse(head));
        scanner.close();
    }
}
