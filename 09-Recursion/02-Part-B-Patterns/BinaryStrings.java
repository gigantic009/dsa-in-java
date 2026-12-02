import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Generates binary strings of length n without consecutive 1s.
 * The number of results is F(n + 2); storing the strings takes O(n * F(n + 2)) space.
 */
public class BinaryStrings {
    public static List<String> generate(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Length must not be negative.");
        }

        List<String> results = new ArrayList<>();
        build(n, 0, new StringBuilder(), results);
        return results;
    }

    private static void build(int remaining, int last,
                              StringBuilder current, List<String> results) {
        if (remaining == 0) {
            results.add(current.toString());
            return;
        }

        // Zero is always allowed.
        current.append('0');
        build(remaining - 1, 0, current, results);
        current.setLength(current.length() - 1);

        // One is allowed only when the previous digit was zero.
        if (last == 0) {
            current.append('1');
            build(remaining - 1, 1, current, results);
            current.setLength(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Length: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Length must not be negative.");
            sc.close();
            return;
        }

        for (String value : generate(n)) {
            System.out.println(value);
        }
        sc.close();
    }
}
