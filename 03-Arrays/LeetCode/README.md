# LeetCode Array Problems

This collection maps questions from the Arrays module to LeetCode problem numbers. Each Java file is a **standalone console demonstration**, not necessarily a judge-ready `Solution` class or exact method signature. Adapt the code to the platform's required contract when submitting.

The difficulty folders follow the current LeetCode classifications: **Easy**, **Moderate (Medium)** and **Advanced (Hard)**. Difficulty can change, so official problem pages are the source of truth.

Company interview associations are intentionally omitted from this collection unless independently researched and verified in a separate, clearly sourced reference.

## Easy

| LeetCode | Problem | Solution |
|---|---|---|
| #121 | Best Time to Buy and Sell Stock | [LeetCode-121-BestTimeToBuyAndSellStock.java](Easy/LeetCode-121-BestTimeToBuyAndSellStock.java) |
| #136 | Single Number | [LeetCode-136-SingleNumber.java](Easy/LeetCode-136-SingleNumber.java) |
| #217 | Contains Duplicate | [LeetCode-217-ContainsDuplicate.java](Easy/LeetCode-217-ContainsDuplicate.java) |

## Moderate

| LeetCode | Problem | Solution |
|---|---|---|
| #11 | Container With Most Water | [LeetCode-11-ContainerWithMostWater.java](Moderate/LeetCode-11-ContainerWithMostWater.java) |
| #15 | 3Sum | [LeetCode-15-ThreeSum.java](Moderate/LeetCode-15-ThreeSum.java) |
| #31 | Next Permutation | [LeetCode-31-NextPermutation.java](Moderate/LeetCode-31-NextPermutation.java) |
| #33 | Search in Rotated Sorted Array | [LeetCode-33-SearchInRotatedSortedArray.java](Moderate/LeetCode-33-SearchInRotatedSortedArray.java) |
| #45 | Jump Game II | [LeetCode-45-JumpGameII.java](Moderate/LeetCode-45-JumpGameII.java) |
| #53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | [LeetCode-53-MaximumSubarray.java](Moderate/LeetCode-53-MaximumSubarray.java) |
| #56 | Merge Intervals | [LeetCode-56-MergeIntervals.java](Moderate/LeetCode-56-MergeIntervals.java) |
| #75 | Sort Colors | [LeetCode-75-SortColors.java](Moderate/LeetCode-75-SortColors.java) |
| #128 | Longest Consecutive Sequence | [LeetCode-128-LongestConsecutiveSequence.java](Moderate/LeetCode-128-LongestConsecutiveSequence.java) |
| #152 | Maximum Product Subarray | [LeetCode-152-MaximumProductSubarray.java](Moderate/LeetCode-152-MaximumProductSubarray.java) |
| #179 | Largest Number | [LeetCode-179-LargestNumber.java](Moderate/LeetCode-179-LargestNumber.java) |
| #215 | Kth Largest Element in an Array | [LeetCode-215-KthLargestElementInAnArray.java](Moderate/LeetCode-215-KthLargestElementInAnArray.java) |
| #238 | Product of Array Except Self | [LeetCode-238-ProductOfArrayExceptSelf.java](Moderate/LeetCode-238-ProductOfArrayExceptSelf.java) |
| #287 | Find the Duplicate Number | [LeetCode-287-FindTheDuplicateNumber.java](Moderate/LeetCode-287-FindTheDuplicateNumber.java) |
| #974 | Subarray Sums Divisible by K | [LeetCode-974-SubarraySumsDivisibleByK.java](Moderate/LeetCode-974-SubarraySumsDivisibleByK.java) |

## Advanced

| LeetCode | Problem | Solution |
|---|---|---|
| #4 | Median of Two Sorted Arrays | [LeetCode-4-MedianOfTwoSortedArrays.java](Advanced/LeetCode-4-MedianOfTwoSortedArrays.java) |
| #42 | Trapping Rain Water | [LeetCode-42-TrappingRainWater.java](Advanced/LeetCode-42-TrappingRainWater.java) |
| #123 | Best Time to Buy and Sell Stock III | [LeetCode-123-BestTimeToBuyAndSellStockIII.java](Advanced/LeetCode-123-BestTimeToBuyAndSellStockIII.java) |
| #154 | [Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) | [LeetCode-154-FindMinimumInRotatedSortedArrayII.java](Advanced/LeetCode-154-FindMinimumInRotatedSortedArrayII.java) |

## Judge-signature compatibility

The files above are standalone learning demonstrations. The table below records the Java method expected by the LeetCode judge and whether the repository file currently exposes a reusable method with that shape. A numbered class with a `main` method is not itself a judge-ready `Solution` submission.

| ID | Expected LeetCode method | Current repository entry point |
|---:|---|---|
| #4 | `double findMedianSortedArrays(int[] nums1, int[] nums2)` | `findMedian(int[] first, int[] second)`; rename the method when adapting |
| #11 | `int maxArea(int[] height)` | `long maxArea(int[] heights)`; the widened return type must be adapted to the judge's `int` contract |
| #15 | `List<List<Integer>> threeSum(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #31 | `void nextPermutation(int[] nums)` | Console-only; no reusable method |
| #33 | `int search(int[] nums, int target)` | Console-only; no reusable method |
| #42 | `int trap(int[] height)` | `long trap(int[] heights)`; the widened return type must be adapted |
| #45 | `int jump(int[] nums)` | `int jump(int[] jumps)`; same method name, parameter type and result type; place it in a `Solution` class |
| #53 | `int maxSubArray(int[] nums)` | `long maxSubarraySum(int[] numbers)`; rename and adapt the widened return type |
| #56 | `int[][] merge(int[][] intervals)` | Console-only; no reusable method |
| #75 | `void sortColors(int[] nums)` | Console-only; no reusable method |
| #121 | `int maxProfit(int[] prices)` | `long maxProfit(int[] prices)`; the widened return type must be adapted |
| #123 | `int maxProfit(int[] prices)` | Console-only; no reusable method |
| #128 | `int longestConsecutive(int[] nums)` | Console-only; no reusable method |
| #136 | `int singleNumber(int[] nums)` | Console-only; no reusable method |
| #152 | `int maxProduct(int[] nums)` | Console-only; no reusable method |
| #154 | `int findMin(int[] nums)` | Console-only; no reusable method |
| #179 | `String largestNumber(int[] nums)` | Console-only; no reusable method |
| #215 | `int findKthLargest(int[] nums, int k)` | Console-only; no reusable method |
| #217 | `boolean containsDuplicate(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #238 | `int[] productExceptSelf(int[] nums)` | `long[] productExceptSelf(int[] numbers)`; adapt the result type to the judge's `int[]` contract |
| #287 | `int findDuplicate(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #974 | `int subarraysDivByK(int[] nums, int k)` | Console-only; no reusable method |

**How to use this table:** the expected signatures are the judge contract, not a claim that every repository file already implements that contract. For a direct submission, copy the algorithm into a `Solution` class, use the expected method name and types, and re-check the problem constraints before narrowing any `long` result. Console-only examples must first be refactored into a method. Variable names and the `static` modifier are not the important differences; class/method shape and return/parameter types are.

## Notes
- Difficulty labels follow the current LeetCode classifications; the repository uses **Moderate** for Medium and **Advanced** for Hard.
- Only exact LeetCode problem matches are included. Similar-looking questions with different requirements remain in the main Arrays problem collection.
- Files are intended to be standalone console programs. Class names use problem numbers to avoid naming collisions.
