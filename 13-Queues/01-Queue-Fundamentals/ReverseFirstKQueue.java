// Reverse the first k elements while preserving the remaining order.
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseFirstKQueue {
    // Time: O(n); auxiliary space: O(k).
    public static void reverse(Queue<Integer> queue, int k) {
        if (queue == null) {
            throw new IllegalArgumentException("Queue must not be null");
        }
        if (k < 0 || k > queue.size()) {
            throw new IllegalArgumentException("Invalid k");
        }

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < k; i++) {
            stack.push(queue.remove());
        }

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        int remaining = queue.size() - k;
        for (int i = 0; i < remaining; i++) {
            queue.add(queue.remove());
        }
    }
}
