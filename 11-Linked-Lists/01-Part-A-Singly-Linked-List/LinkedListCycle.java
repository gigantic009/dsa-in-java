// Detect a cycle with Floyd's slow and fast pointers.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LinkedListCycle {
    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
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

        List<Node> nodes = new ArrayList<>();
        System.out.println("Enter node values:");
        for (int i = 0; i < n; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Every node value must be an integer.");
                scanner.close();
                return;
            }
            nodes.add(new Node(scanner.nextInt()));
        }

        for (int i = 0; i + 1 < n; i++) {
            nodes.get(i).next = nodes.get(i + 1);
        }

        System.out.print("Cycle link index (-1 for no cycle): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Cycle index must be an integer.");
            scanner.close();
            return;
        }

        int cycleIndex = scanner.nextInt();
        if (cycleIndex < -1 || cycleIndex >= n) {
            System.out.println("Cycle index must be -1 or between 0 and n - 1.");
            scanner.close();
            return;
        }

        if (cycleIndex != -1) {
            nodes.get(n - 1).next = nodes.get(cycleIndex);
        }

        Node head = n == 0 ? null : nodes.get(0);
        System.out.println("Cycle detected: " + hasCycle(head));
        scanner.close();
    }
}
