// Check whether every opening bracket is closed in the correct order.
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ValidParentheses {
    // Time: O(n); auxiliary space: O(n).
    public static boolean isValid(String s) {
        if (s == null) {
            throw new IllegalArgumentException("String must not be null");
        }

        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
                continue;
            }

            if (ch != ')' && ch != ']' && ch != '}') {
                return false;
            }
            if (stack.isEmpty()) {
                return false;
            }

            char top = stack.pop();
            if ((ch == ')' && top != '(')
                    || (ch == ']' && top != '[')
                    || (ch == '}' && top != '{')) {
                return false;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter bracket string: ");
        String input = scanner.nextLine();
        System.out.println("Valid: " + isValid(input));
        scanner.close();
    }
}
