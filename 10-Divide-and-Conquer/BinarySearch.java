// Binary search on an array sorted in ascending order.
// Time Complexity: O(log n) | Auxiliary Space: O(1).
import java.util.Scanner;

public class BinarySearch {
    public static int search(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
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
        System.out.println("Enter elements in ascending order:");

        for (int i = 0; i < n; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Every array element must be an integer.");
                scanner.close();
                return;
            }

            nums[i] = scanner.nextInt();
            if (i > 0 && nums[i] < nums[i - 1]) {
                System.out.println("Array elements must be sorted in ascending order.");
                scanner.close();
                return;
            }
        }

        System.out.print("Enter target: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Target must be an integer.");
            scanner.close();
            return;
        }

        int target = scanner.nextInt();
        System.out.println("Index: " + search(nums, target));
        scanner.close();
    }
}
