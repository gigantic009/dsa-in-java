// Largest rectangle area in a histogram using a monotonic stack.
import java.util.ArrayDeque;
import java.util.Deque;

public class LargestRectangleHistogram {
    // Time: O(n); auxiliary space: O(n).
    public static long largest(int[] heights) {
        if (heights == null) {
            throw new IllegalArgumentException("Heights must not be null");
        }
        for (int height : heights) {
            if (height < 0) {
                throw new IllegalArgumentException("Heights must be nonnegative");
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        long best = 0;

        // The zero-height sentinel flushes the remaining bars.
        for (int i = 0; i <= heights.length; i++) {
            int currentHeight = i == heights.length ? 0 : heights[i];

            while (!stack.isEmpty() && heights[stack.peek()] > currentHeight) {
                int barHeight = heights[stack.pop()];
                int leftBoundary = stack.isEmpty() ? 0 : stack.peek() + 1;
                long area = (long) barHeight * (i - leftBoundary);
                best = Math.max(best, area);
            }

            stack.push(i);
        }

        return best;
    }
}
