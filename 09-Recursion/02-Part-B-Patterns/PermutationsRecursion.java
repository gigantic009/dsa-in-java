// Recursion builds permutations by swapping each candidate into position index.
import java.util.ArrayList;
import java.util.List;

/**
 * Generates positional permutations by swapping each candidate into place.
 * Duplicate input values can produce duplicate value lists; this method does not deduplicate.
 * The input array is restored after generation.
 * Time/output space: O(n * n!); recursive stack: O(n).
 */
public class PermutationsRecursion {
    public static List<List<Integer>> generate(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }
        List<List<Integer>> result = new ArrayList<>();
        permute(nums, 0, result);
        return result;
    }

    private static void permute(int[] nums, int index, List<List<Integer>> result) {
        if (index == nums.length) {
            List<Integer> permutation = new ArrayList<>();
            for (int value : nums) {
                permutation.add(value);
            }
            result.add(permutation);
            return;
        }

        for (int choice = index; choice < nums.length; choice++) {
            swap(nums, index, choice); // Fix one candidate at the current position.
            permute(nums, index + 1, result);
            swap(nums, index, choice); // Undo the swap to explore the next candidate.
        }
    }

    private static void swap(int[] nums, int first, int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}
