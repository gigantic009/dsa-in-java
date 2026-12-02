import java.util.Scanner;

/** Finds the element occurring once when every other element occurs twice. */
public class SingleNumber {

    // XOR cancels pairs: x ^ x = 0, and 0 ^ x = x.
    public static int find(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Input array must not be empty.");
        }

        int answer = 0;

        for (int value : nums) {
            answer ^= value;
        }

        return answer;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Array size must be an integer.");
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            scanner.close();
            return;
        }

        int[] nums = new int[n];
        System.out.println("Enter array elements (one value occurs once, others twice):");

        for (int i = 0; i < n; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Every array element must be an integer.");
                scanner.close();
                return;
            }
            nums[i] = scanner.nextInt();
        }

        System.out.println("Unique value: " + find(nums));
        scanner.close();
    }
}
