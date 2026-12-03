# LeetCode Array Problems

This collection maps questions from the Arrays module to LeetCode problem numbers. Each Java file is a **standalone console demonstration**, not necessarily a judge-ready `Solution` class or exact method signature. Adapt the code to the platform's required contract when submitting.

The difficulty folders follow the current LeetCode classifications: **Easy**, **Moderate (Medium)** and **Advanced (Hard)**. Difficulty can change, so official problem pages are the source of truth. All 22 problem links, titles and difficulty labels below were checked against the official LeetCode pages on **2026-12-02**.

Company interview associations are intentionally omitted from this collection unless independently researched and verified in a separate, clearly sourced reference.

## Easy

| LeetCode | Problem | Solution |
|---|---|---|
| #121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | [LeetCode-121-BestTimeToBuyAndSellStock.java](Easy/LeetCode-121-BestTimeToBuyAndSellStock.java) |
| #136 | [Single Number](https://leetcode.com/problems/single-number/) | [LeetCode-136-SingleNumber.java](Easy/LeetCode-136-SingleNumber.java) |
| #217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | [LeetCode-217-ContainsDuplicate.java](Easy/LeetCode-217-ContainsDuplicate.java) |

## Moderate

| LeetCode | Problem | Solution |
|---|---|---|
| #11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | [LeetCode-11-ContainerWithMostWater.java](Moderate/LeetCode-11-ContainerWithMostWater.java) |
| #15 | [3Sum](https://leetcode.com/problems/3sum/) | [LeetCode-15-ThreeSum.java](Moderate/LeetCode-15-ThreeSum.java) |
| #31 | [Next Permutation](https://leetcode.com/problems/next-permutation/) | [LeetCode-31-NextPermutation.java](Moderate/LeetCode-31-NextPermutation.java) |
| #33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | [LeetCode-33-SearchInRotatedSortedArray.java](Moderate/LeetCode-33-SearchInRotatedSortedArray.java) |
| #45 | [Jump Game II](https://leetcode.com/problems/jump-game-ii/) | [LeetCode-45-JumpGameII.java](Moderate/LeetCode-45-JumpGameII.java) |
| #53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | [LeetCode-53-MaximumSubarray.java](Moderate/LeetCode-53-MaximumSubarray.java) |
| #56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | [LeetCode-56-MergeIntervals.java](Moderate/LeetCode-56-MergeIntervals.java) |
| #75 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | [LeetCode-75-SortColors.java](Moderate/LeetCode-75-SortColors.java) |
| #128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | [LeetCode-128-LongestConsecutiveSequence.java](Moderate/LeetCode-128-LongestConsecutiveSequence.java) |
| #152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | [LeetCode-152-MaximumProductSubarray.java](Moderate/LeetCode-152-MaximumProductSubarray.java) |
| #179 | [Largest Number](https://leetcode.com/problems/largest-number/) | [LeetCode-179-LargestNumber.java](Moderate/LeetCode-179-LargestNumber.java) |
| #215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | [LeetCode-215-KthLargestElementInAnArray.java](Moderate/LeetCode-215-KthLargestElementInAnArray.java) |
| #238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | [LeetCode-238-ProductOfArrayExceptSelf.java](Moderate/LeetCode-238-ProductOfArrayExceptSelf.java) |
| #287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | [LeetCode-287-FindTheDuplicateNumber.java](Moderate/LeetCode-287-FindTheDuplicateNumber.java) |
| #974 | [Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) | [LeetCode-974-SubarraySumsDivisibleByK.java](Moderate/LeetCode-974-SubarraySumsDivisibleByK.java) |

## Advanced

| LeetCode | Problem | Solution |
|---|---|---|
| #4 | [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | [LeetCode-4-MedianOfTwoSortedArrays.java](Advanced/LeetCode-4-MedianOfTwoSortedArrays.java) |
| #42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | [LeetCode-42-TrappingRainWater.java](Advanced/LeetCode-42-TrappingRainWater.java) |
| #123 | [Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | [LeetCode-123-BestTimeToBuyAndSellStockIII.java](Advanced/LeetCode-123-BestTimeToBuyAndSellStockIII.java) |
| #154 | [Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) | [LeetCode-154-FindMinimumInRotatedSortedArrayII.java](Advanced/LeetCode-154-FindMinimumInRotatedSortedArrayII.java) |

## Judge-signature compatibility

The files above are standalone learning demonstrations. The table below records the Java method expected by the LeetCode judge and whether the repository file currently exposes a reusable method with that shape. A numbered class with a `main` method is not itself a judge-ready `Solution` submission.

| ID | Expected LeetCode method | Current repository entry point |
|---:|---|---|
| #4 | `double findMedianSortedArrays(int[] nums1, int[] nums2)` | Exact alias exists; place it in a `Solution` class |
| #11 | `int maxArea(int[] height)` | Exact method and return type; long helper retained for the console demo |
| #15 | `List<List<Integer>> threeSum(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #31 | `void nextPermutation(int[] nums)` | LeetCode-folder copy is console-only; reusable method exists in `03-Arrays/02-Searching/NextPermutation.java` |
| #33 | `int search(int[] nums, int target)` | LeetCode-folder copy is console-only; reusable method exists in `04-Searching-and-Sorting/01-Binary-Search/SearchRotatedArray.java` |
| #42 | `int trap(int[] height)` | Exact method and return type; long helper retained for the console demo |
| #45 | `int jump(int[] nums)` | `int jump(int[] jumps)`; same method name, parameter type and result type; place it in a `Solution` class |
| #53 | `int maxSubArray(int[] nums)` | Exact alias exists; long helper retained for the console demo |
| #56 | `int[][] merge(int[][] intervals)` | LeetCode-folder copy is console-only; reusable method exists in `18-Greedy/02-Greedy-Problem-Patterns/MergeIntervals.java` |
| #75 | `void sortColors(int[] nums)` | Related module has `sort(int[])`; exact judge method name still needs an adapter |
| #121 | `int maxProfit(int[] prices)` | Exact method and return type; long helper retained for the console demo |
| #123 | `int maxProfit(int[] prices)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #128 | `int longestConsecutive(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #136 | `int singleNumber(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #152 | `int maxProduct(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #154 | `int findMin(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #179 | `String largestNumber(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #215 | `int findKthLargest(int[] nums, int k)` | LeetCode-folder copy is console-only; matching reusable method exists in `16-Heaps-and-Hashing/02-Heaps-and-Priority-Queues/KthLargestElement.java` |
| #217 | `boolean containsDuplicate(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #238 | `int[] productExceptSelf(int[] nums)` | Exact method and return type; checked multiplication enforces the int-result contract |
| #287 | `int findDuplicate(int[] nums)` | Same method name, parameter type and result type; place it in a `Solution` class |
| #974 | `int subarraysDivByK(int[] nums, int k)` | Reusable method exists in `03-Arrays/04-Subarrays-and-Prefix-Sum/SubarraySumDivisibleByK.java`; LeetCode-folder copy remains a console demo |

**How to use this table:** the expected signatures are the judge contract, not a claim that every repository file already implements that contract. For a direct submission, copy the algorithm into a `Solution` class, use the expected method name and types, and re-check the problem constraints before narrowing any `long` result. Console-only examples must first be refactored into a method. Variable names and the `static` modifier are not the important differences; class/method shape and return/parameter types are.

## Notes
- Difficulty labels follow the current LeetCode classifications; the repository uses **Moderate** for Medium and **Advanced** for Hard.
- Only exact LeetCode problem matches are included. Similar-looking questions with different requirements remain in the main Arrays problem collection.
- Files are intended to be standalone console programs. Class names use problem numbers to avoid naming collisions.


## Numeric-contract notes

- **#238 Product of Array Except Self:** the judge-shaped method returns `int[]`. It counts zeros before multiplying, so two or more zeros return an all-zero array without overflowing an unused product. `Math.multiplyExact` makes an out-of-contract result explicit instead of silently wrapping.
- **#974 Subarray Sums Divisible by K:** the judge method converts k to a positive `long` divisor before using `Math.floorMod`, handling negative k and `Integer.MIN_VALUE`. The console driver deliberately retains `long[]` input and a `long` result count, so values beyond int range and counts above `Integer.MAX_VALUE` are not truncated.

## Algorithm follow-up notes

- **#215 Kth Largest Element:** the current numbered example sorts the array in O(n log n). It is a valid introductory solution, but it does not address the problem's follow-up asking whether selection can be done without sorting. The separate Divide-and-Conquer QuickSelect example demonstrates the partition-based idea; adapt it to the judge signature and test it against duplicate-heavy inputs before submitting.
- **#4 Median of Two Sorted Arrays:** the implementation searches the smaller array, giving O(log(min(n, m))) time, which is within the official O(log(m + n)) requirement.
- **#154 Find Minimum in Rotated Sorted Array II:** duplicates can make the comparison inconclusive, so shrinking one endpoint at a time may take O(n) in the worst case. The source header records this rather than claiming unconditional logarithmic time.
