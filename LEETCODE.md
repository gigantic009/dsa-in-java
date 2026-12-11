# LeetCode & Interview Problem Index

This index is a curated practice roadmap, not a claim that every listed problem has a repository solution. Exact IDs, official links, company tags, file paths, and test status are added only after verification. Problem names below are intended as topic targets; check the official platform listing before recording an ID.

## How to use this tracker
1. Attempt each problem independently before viewing a solution.
2. Record your attempt and review date.
3. When a solution exists in this repo, link its path.
4. Mark testing separately from understanding.
5. Use a revisit schedule; solved once is not mastery.

## Status definitions
- **Plan:** not attempted.
- **Attempted:** tried independently.
- **Understood:** studied a solution, not yet reproduced.
- **Reproduced:** solved independently and tested.
- **Mastered:** re-solved later and explained/solved a variation.
- **Mapping verified:** official ID/title/difficulty and a repository source path were checked; this is not a claim of full correctness.
- **Signature aligned:** the method name, parameter types and return type match the judge API after any documented adapter; a `Solution` wrapper may still be required.
- **Repo verified:** solution file audited and representative correctness/edge-case test evidence recorded.

## Starter practice ladder (curated by topic)

| Topic | Starter problems | Follow-up / stretch |
|---|---|---|
| Arrays | Two Sum; Best Time to Buy and Sell Stock; Contains Duplicate; Maximum Subarray | Product of Array Except Self; 3Sum; Container With Most Water |
| Searching | Binary Search; Search Insert Position; First and Last Position | Search in Rotated Sorted Array; Find Minimum in Rotated Array |
| Sorting | Sort Colors; Merge Sorted Array | Merge Sort implementation; Quick Sort implementation |
| 2D Arrays | Search a 2D Matrix; Set Matrix Zeroes; Spiral Matrix | Rotate Image; Number of Islands |
| Strings | Valid Palindrome; Valid Anagram; Reverse String | Longest Substring Without Repeating Characters; Group Anagrams |
| Bit Manipulation | Single Number; Number of 1 Bits; Power of Two | Counting Bits; Subsets via bitmask |
| Recursion | Factorial; Fibonacci; Binary Search recursively | Subsets; Combination Sum |
| Linked Lists | Reverse Linked List; Middle of Linked List; Merge Two Sorted Lists | Linked List Cycle II; Remove Nth Node; Reverse Nodes in K-Group |
| Stacks | Valid Parentheses; Min Stack | Daily Temperatures; Largest Rectangle in Histogram |
| Queues | Implement Queue/Stack; Moving Average | Sliding Window Maximum |
| Trees | Maximum Depth; Invert Tree; Level Order Traversal | Diameter; Lowest Common Ancestor; Serialize/Deserialize |
| BST | Search; Validate BST; Kth Smallest | Delete Node; Recover BST |
| Heap | Kth Largest; Top K Frequent Elements | Merge K Sorted Lists; Find Median from Data Stream |
| Hashing | Two Sum; Contains Duplicate; Valid Anagram | Longest Consecutive Sequence; Subarray Sum Equals K |
| Greedy | Assign Cookies; Jump Game; Non-overlapping Intervals | Gas Station; Candy |
| Backtracking | Subsets; Permutations | N-Queens; Sudoku Solver |
| Graphs | BFS/DFS; Number of Islands; Clone Graph | Course Schedule; Dijkstra; MST |
| DP | Climbing Stairs; House Robber; Min Cost Stairs | Coin Change; LIS; LCS; Edit Distance |
| Tries | Implement Trie | Word Search II |
| Range queries | Range Sum / Segment Tree implementation | Lazy propagation; Fenwick Tree |

## LeetCode mapping and verification ledger

The following mappings were checked against official problem pages and the repository source paths on 2026-12-02. “Mapping verified” is deliberately separate from “Repo verified”: several source files still need dedicated tests or a judge adapter. Company attribution is left unverified unless independently substantiated.

| Platform ID | Exact title | Topic | Difficulty | Repository path | Company attribution | Test evidence | Status |
|---|---|---|---|---|---|---|---|
| 1 | Two Sum | Hashing | Easy | [TwoSum.java](./16-Heaps-and-Hashing/01-Hashing/TwoSum.java) | Not independently verified | PR #26 overflow/boundary/null edge batch | Alias `twoSum` added in PR #58; class wrapper required |
| 217 | Contains Duplicate | Hashing | Easy | [ContainsDuplicate.java](./16-Heaps-and-Hashing/01-Hashing/ContainsDuplicate.java) | Not independently verified | PR #26 duplicate/null/boundary edge batch | Existing method matches; class wrapper required |
| 704 | Binary Search | Searching | Easy | [BinarySearch.java](./04-Searching-and-Sorting/01-Binary-Search/BinarySearch.java) | Not independently verified | Null/empty contract reviewed; dedicated randomized test pending | Public `search`; class wrapper required |
| 34 | Find First and Last Position of Element in Sorted Array | Searching | Medium | [FirstLastPosition.java](./04-Searching-and-Sorting/01-Binary-Search/FirstLastPosition.java) | Not independently verified | 5,000 randomized sorted-array comparisons against a linear reference (source-equivalent) | Public `searchRange`; class wrapper required |
| 33 | Search in Rotated Sorted Array | Searching | Medium | [SearchRotatedArray.java](./04-Searching-and-Sorting/01-Binary-Search/SearchRotatedArray.java) | Not independently verified | 3,000 randomized logic-reference cases (source-equivalent) | Public `search`; class wrapper required |
| 153 | Find Minimum in Rotated Sorted Array | Searching | Medium | [RotatedArrayMinimum.java](./04-Searching-and-Sorting/01-Binary-Search/RotatedArrayMinimum.java) | Not independently verified | 3,000 randomized logic-reference cases (source-equivalent) | Public `findMin`; class wrapper required |
| 53 | Maximum Subarray | Arrays | Medium | [LeetCode-53-MaximumSubarray.java](./03-Arrays/LeetCode/Moderate/LeetCode-53-MaximumSubarray.java) | Not independently verified | Randomized Kadane logic-mirror batch; exact-source property tests pending | Added `maxSubArray(int[])`; long helper retained; class wrapper required |
| 4 | Median of Two Sorted Arrays | Arrays | Hard | [LeetCode-4-MedianOfTwoSortedArrays.java](./03-Arrays/LeetCode/Advanced/LeetCode-4-MedianOfTwoSortedArrays.java) | Not independently verified | 100,021 exact-source comparisons in PR #33 | Added `findMedianSortedArrays`; class wrapper required |
| 287 | Find the Duplicate Number | Arrays / Hashing | Medium | [FindDuplicateNPlusOne.java](./03-Arrays/05-Hashing-and-Frequency/FindDuplicateNPlusOne.java) | Not independently verified | 5,000 randomized/reference cases in PR #27 (source-equivalent) | `findDuplicate` matches; class wrapper required |
| 49 | Group Anagrams | Hashing | Medium | [GroupAnagrams.java](./16-Heaps-and-Hashing/01-Hashing/GroupAnagrams.java) | Not independently verified | Signature/character-domain review; dedicated randomized test pending | Added `groupAnagrams`; lowercase a-z contract matches problem |
| 215 | Kth Largest Element in an Array | Heap | Medium | [KthLargestElement.java](./16-Heaps-and-Hashing/02-Heaps-and-Priority-Queues/KthLargestElement.java) | Not independently verified | Signature/heap complexity reviewed; dedicated randomized test pending | Added `findKthLargest`; class wrapper required |
| 347 | Top K Frequent Elements | Heap | Medium | [TopKFrequent.java](./16-Heaps-and-Hashing/02-Heaps-and-Priority-Queues/TopKFrequent.java) | Not independently verified | Top-K unique-answer/tie contract reviewed; dedicated randomized test pending | Added `topKFrequent`; class wrapper required |
| 455 | Assign Cookies | Greedy | Easy | [AssignCookies.java](./18-Greedy/01-Greedy-Fundamentals/AssignCookies.java) | Not independently verified | 20,000 randomized/reference comparisons across four Greedy solutions (source-equivalent) | Added `findContentChildren`; judge method types align; class wrapper required |
| 55 | Jump Game | Greedy | Medium | [JumpGame.java](./18-Greedy/02-Greedy-Problem-Patterns/JumpGame.java) | Not independently verified | 20,000 randomized/reference comparisons across four Greedy solutions (source-equivalent) | Added `canJump`; judge method types align; class wrapper required |
| 860 | Lemonade Change | Greedy | Easy | [LemonadeChange.java](./18-Greedy/02-Greedy-Problem-Patterns/LemonadeChange.java) | Not independently verified | 20,000 randomized/reference comparisons across four Greedy solutions (source-equivalent) | Added `lemonadeChange`; judge method types align; class wrapper required |
| 56 | Merge Intervals | Greedy | Medium | [MergeIntervals.java](./18-Greedy/02-Greedy-Problem-Patterns/MergeIntervals.java) | Not independently verified | 20,000 randomized/reference comparisons across four Greedy solutions (source-equivalent) | `merge` name/types align; class wrapper required |
| 94 | Binary Tree Inorder Traversal | Binary Trees | Easy | [InorderTraversal.java](./14-Binary-Trees/02-Part-2-Traversals/InorderTraversal.java) | Not independently verified | Iterative traversal reference tests in PR #54; recursive source-specific tests pending | Added `inorderTraversal`; nested `Node` still needs `TreeNode` adapter |
| 102 | Binary Tree Level Order Traversal | Binary Trees | Medium | [LevelOrderTraversal.java](./14-Binary-Trees/02-Part-2-Traversals/LevelOrderTraversal.java) | Not independently verified | Source reviewed; dedicated test pending | Added `levelOrder`; nested `Node` still needs `TreeNode` adapter |
| 226 | Invert Binary Tree | Binary Trees | Easy | [InvertBinaryTree.java](./14-Binary-Trees/03-Part-3-Advanced-Problems/InvertBinaryTree.java) | Not independently verified | Source reviewed; dedicated test pending | Added `invertTree`; nested `Node` still needs `TreeNode` adapter |
| 236 | Lowest Common Ancestor of a Binary Tree | Binary Trees | Medium | [LowestCommonAncestor.java](./14-Binary-Trees/03-Part-3-Advanced-Problems/LowestCommonAncestor.java) | Not independently verified | Source reviewed; dedicated test pending | Added `lowestCommonAncestor`; assumes both targets exist; nested `Node` needs `TreeNode` adapter |
| 112 | Path Sum | Binary Trees | Easy | [PathSum.java](./14-Binary-Trees/03-Part-3-Advanced-Problems/PathSum.java) | Not independently verified | Overflow hardening in PR #29; broader property tests pending | Added `hasPathSum`; nested `Node` still needs `TreeNode` adapter |
| 104 | Maximum Depth of Binary Tree | Binary Trees | Easy | [MaximumDepth.java](./14-Binary-Trees/01-Part-1-Fundamentals/MaximumDepth.java) | Not independently verified | Valid/malformed level-order parser cases in PR #54; depth property tests pending | `maxDepth` name matches; nested `Node` still needs `TreeNode` adapter |
| 543 | Diameter of Binary Tree | Binary Trees | Easy | [TreeDiameter.java](./14-Binary-Trees/03-Part-3-Advanced-Problems/TreeDiameter.java) | Not independently verified | 3,000 random trees compared with brute-force diameter in PR #54 | Added `diameterOfBinaryTree`; nested `Node` still needs `TreeNode` adapter |
| 98 | Validate Binary Search Tree | BST | Medium | [ValidateBST.java](./15-Binary-Search-Trees/02-Part-B-Validation-and-Advanced/ValidateBST.java) | Not independently verified | Included in 169,085 BST reference checks in PR #55 | Added `isValidBST`; nested `Node` still needs `TreeNode` adapter |
| 108 | Convert Sorted Array to Binary Search Tree | BST | Easy | [SortedArrayToBST.java](./15-Binary-Search-Trees/02-Part-B-Validation-and-Advanced/SortedArrayToBST.java) | Not independently verified | Included in 169,085 BST reference checks in PR #55 | Added `sortedArrayToBST`; returns null for empty input; nested `Node` needs `TreeNode` adapter |
| 230 | Kth Smallest Element in a BST | BST | Medium | [KthSmallestBST.java](./15-Binary-Search-Trees/02-Part-B-Validation-and-Advanced/KthSmallestBST.java) | Not independently verified | Included in 169,085 BST reference checks in PR #55 | `kthSmallest` name matches; nested `Node` still needs `TreeNode` adapter |
| 700 | Search in a Binary Search Tree | BST | Easy | [SearchInBST.java](./15-Binary-Search-Trees/01-Part-A-Operations/SearchInBST.java) | Not independently verified | Included in 169,085 BST reference checks in PR #55 | Added `searchBST`; nested `Node` still needs `TreeNode` adapter |
| 701 | Insert into a Binary Search Tree | BST | Medium | [InsertIntoBST.java](./15-Binary-Search-Trees/01-Part-A-Operations/InsertIntoBST.java) | Not independently verified | Included in 169,085 BST reference checks in PR #55 | Added `insertIntoBST`; nested `Node` still needs `TreeNode` adapter |
| 450 | Delete Node in a BST | BST | Medium | [DeleteFromBST.java](./15-Binary-Search-Trees/01-Part-A-Operations/DeleteFromBST.java) | Not independently verified | Included in 169,085 BST reference checks in PR #55 | Added `deleteNode`; nested `Node` still needs `TreeNode` adapter |

| 123 | [Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | Dynamic Programming | Hard | [LeetCode-123-BestTimeToBuyAndSellStockIII.java](./03-Arrays/LeetCode/Advanced/LeetCode-123-BestTimeToBuyAndSellStockIII.java) | Not independently verified | PR #68: 2,000 brute-force two-transaction comparisons | `maxProfit(int[])` matches; class wrapper required; CI pending |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Hashing | Medium | [LeetCode-128-LongestConsecutiveSequence.java](./03-Arrays/LeetCode/Moderate/LeetCode-128-LongestConsecutiveSequence.java) | Not independently verified | PR #68: 5,000 sorted-reference comparisons incl. integer boundaries | `longestConsecutive(int[])` matches; class wrapper required; CI pending |
| 136 | [Single Number](https://leetcode.com/problems/single-number/) | Bit Manipulation | Easy | [LeetCode-136-SingleNumber.java](./03-Arrays/LeetCode/Easy/LeetCode-136-SingleNumber.java) | Not independently verified | PR #68: 3,000 randomized pair/unique cases | `singleNumber(int[])` matches; class wrapper required; CI pending |
| 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Dynamic Programming | Medium | [LeetCode-152-MaximumProductSubarray.java](./03-Arrays/LeetCode/Moderate/LeetCode-152-MaximumProductSubarray.java) | Not independently verified | PR #68: 5,000 brute-force subarray comparisons | `maxProduct(int[])` matches; class wrapper required; CI pending |
| 154 | [Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) | Binary Search | Hard | [LeetCode-154-FindMinimumInRotatedSortedArrayII.java](./03-Arrays/LeetCode/Advanced/LeetCode-154-FindMinimumInRotatedSortedArrayII.java) | Not independently verified | PR #68: 5,000 rotated-array comparisons with duplicates | `findMin(int[])` matches; class wrapper required; CI pending |
| 179 | [Largest Number](https://leetcode.com/problems/largest-number/) | Greedy / Sorting | Medium | [LeetCode-179-LargestNumber.java](./03-Arrays/LeetCode/Moderate/LeetCode-179-LargestNumber.java) | Not independently verified | PR #68: 1,000 comparator/reference comparisons | `largestNumber(int[])` matches; class wrapper required; CI pending |

| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Two Pointers | Medium | [LeetCode-11-ContainerWithMostWater.java](./03-Arrays/LeetCode/Moderate/LeetCode-11-ContainerWithMostWater.java) | Not independently verified | PR #70: 5,000 brute-force area comparisons | `int maxArea(int[])` matches; class wrapper required; CI pending |
| 42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Two Pointers | Hard | [LeetCode-42-TrappingRainWater.java](./03-Arrays/LeetCode/Advanced/LeetCode-42-TrappingRainWater.java) | Not independently verified | PR #70: 5,000 brute-force water comparisons | `int trap(int[])` matches; class wrapper required; CI pending |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Greedy | Easy | [LeetCode-121-BestTimeToBuyAndSellStock.java](./03-Arrays/LeetCode/Easy/LeetCode-121-BestTimeToBuyAndSellStock.java) | Not independently verified | PR #70: 5,000 brute-force single-transaction comparisons | `int maxProfit(int[])` matches; class wrapper required; CI pending |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Prefix / Suffix Products | Medium | [LeetCode-238-ProductOfArrayExceptSelf.java](./03-Arrays/LeetCode/Moderate/LeetCode-238-ProductOfArrayExceptSelf.java) | Not independently verified | PR #70: 5,000 BigInteger reference comparisons incl. zero cases | `int[] productExceptSelf(int[])` matches; checked multiplication enforces the int-result contract; class wrapper required; CI pending |
| 974 | [Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) | Prefix Sum / Hashing | Medium | [SubarraySumDivisibleByK.java](./03-Arrays/04-Subarrays-and-Prefix-Sum/SubarraySumDivisibleByK.java) | Not independently verified | PR #70: 5,009 int-method cases plus 5,004 wide-console cases (including a count above int range) | `int subarraysDivByK(int[], int)` matches; class wrapper required; CI pending |

## Repository reconciliation
Existing topic folders and branches contain additional practice and solutions. Their existence does not automatically mean they have been audited, tested or linked here. Reconcile them incrementally and retain evidence.

## Starter set with official problem links

These IDs and titles are provided as a starter practice list. The list is not a claim that corresponding repository solutions have been audited. Links are to the official problem pages.

| Topic | ID | Problem | Difficulty |
|---|---:|---|---|
| Arrays | 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy |
| Arrays | 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy |
| Arrays | 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy |
| Arrays | 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium |
| Arrays | 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium |
| Arrays | 15 | [3Sum](https://leetcode.com/problems/3sum/) | Medium |
| Arrays | 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium |
| Searching | 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | Easy |
| Searching | 35 | [Search Insert Position](https://leetcode.com/problems/search-insert-position/) | Easy |
| Searching | 34 | [Find First and Last Position of Element](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | Medium |
| Searching | 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium |
| Searching | 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium |
| Sorting | 75 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium |
| Sorting | 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Easy |
| 2D Arrays | 74 | [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium |
| 2D Arrays | 73 | [Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) | Medium |
| 2D Arrays | 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | Medium |
| 2D Arrays | 48 | [Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium |
| Strings | 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy |
| Strings | 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy |
| Strings | 344 | [Reverse String](https://leetcode.com/problems/reverse-string/) | Easy |
| Strings | 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium |
| Bit Manipulation | 136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy |
| Bit Manipulation | 191 | [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy |
| Bit Manipulation | 231 | [Power of Two](https://leetcode.com/problems/power-of-two/) | Easy |
| Recursion / DP | 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy |
| DP | 198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium |
| DP | 746 | [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) | Easy |
| DP | 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium |
| DP | 300 | [Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium |
| DP | 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium |

| Container With Most Water (#11) | [LeetCode-11-ContainerWithMostWater.java](./03-Arrays/LeetCode/Moderate/LeetCode-11-ContainerWithMostWater.java) | `maxArea(int[])` now matches the judge return type; 5,000 brute-force checks; wrapper required |
| Trapping Rain Water (#42) | [LeetCode-42-TrappingRainWater.java](./03-Arrays/LeetCode/Advanced/LeetCode-42-TrappingRainWater.java) | `trap(int[])` now matches the judge return type; 5,000 brute-force checks; wrapper required |
| Best Time to Buy and Sell Stock (#121) | [LeetCode-121-BestTimeToBuyAndSellStock.java](./03-Arrays/LeetCode/Easy/LeetCode-121-BestTimeToBuyAndSellStock.java) | `maxProfit(int[])` now matches the judge return type; 5,000 brute-force checks; wrapper required |
| Product of Array Except Self (#238) | [LeetCode-238-ProductOfArrayExceptSelf.java](./03-Arrays/LeetCode/Moderate/LeetCode-238-ProductOfArrayExceptSelf.java) | `int[] productExceptSelf(int[])` now matches; 5,000 BigInteger reference checks; wrapper required |
| Subarray Sums Divisible by K (#974) | [SubarraySumDivisibleByK.java](./03-Arrays/04-Subarrays-and-Prefix-Sum/SubarraySumDivisibleByK.java) | `subarraysDivByK(int[], int)` added; 5,009 int checks plus 5,004 wide-console checks; long[] input and long count retained; wrapper required |

### Personal tracking template

Copy this table into your own notes as you work:

| Date | Problem | Attempted alone? | Approach | Result | Revisit date | Can explain? |
|---|---|---|---|---|---|---|
| | | | | | | |




### Canonical-file notes

- #217 uses the LeetCode-tagged Hashing copy in `16-Heaps-and-Hashing`; the similarly named Arrays Basics file is a separate console example.
- #215 uses the heap implementation in `16-Heaps-and-Hashing`; the Arrays Basics copy is a sort-based demonstration.
- #56 uses the reusable method in `18-Greedy`; the Arrays Basics copy is a console-only exercise.
- #49, #215 and #347 use the Hashing/Heap implementations in `16-Heaps-and-Hashing`; similarly named Arrays Basics files are separate demonstrations.
- The #53 implementation uses a `long` helper for general safety and exposes an `int maxSubArray(int[])` adapter for LeetCode's constraints.

## Repository solution cross-reference (path inventory, not judge verification)

The following topics have matching implementation files in this repository. These are **topic-learning implementations**, and may not use LeetCode's exact `Solution` signature or judge format. Presence of a path is not a claim that the solution passed LeetCode.

| Problem | Candidate repository file | Status |
|---|---|---|
| Two Sum (#1) | [TwoSum.java](./16-Heaps-and-Hashing/01-Hashing/TwoSum.java) | `twoSum` alias merged in PR #58; wrapper required |
| Contains Duplicate (#217) | [ContainsDuplicate.java](./16-Heaps-and-Hashing/01-Hashing/ContainsDuplicate.java) | Canonical LeetCode-tagged copy; method matches; wrapper required |
| Binary Search (#704) | [BinarySearch.java](./04-Searching-and-Sorting/01-Binary-Search/BinarySearch.java) | Public `search`; null guard; dedicated randomized test pending |
| Search Insert Position (#35) | [SearchInsertPosition.java](./04-Searching-and-Sorting/01-Binary-Search/SearchInsertPosition.java) | Path located; verification pending |
| First/Last Position (#34) | [FirstLastPosition.java](./04-Searching-and-Sorting/01-Binary-Search/FirstLastPosition.java) | Public `searchRange`; randomized reference test recorded in PR #61 |
| Search Rotated Array (#33) | [SearchRotatedArray.java](./04-Searching-and-Sorting/01-Binary-Search/SearchRotatedArray.java) | Public `search`; 3,000 randomized reference cases |
| Find Minimum Rotated (#153) | [RotatedArrayMinimum.java](./04-Searching-and-Sorting/01-Binary-Search/RotatedArrayMinimum.java) | Public `findMin`; 3,000 randomized reference cases |
| Merge Sorted Array (#88) | [MergeSortedArrays.java](./04-Searching-and-Sorting/02-Sorting/MergeSortedArrays.java) | Path located; verification pending |
| Search 2D Matrix (#74) | [SearchMatrix.java](./05-Two-D-Arrays/01-Matrix-Fundamentals/SearchMatrix.java) | Path located; verification pending |
| Set Matrix Zeroes (#73) | [SetMatrixZeroes.java](./05-Two-D-Arrays/01-Matrix-Fundamentals/SetMatrixZeroes.java) | Path located; verification pending |
| Spiral Matrix (#54) | [SpiralMatrix.java](./05-Two-D-Arrays/01-Matrix-Fundamentals/SpiralMatrix.java) | Path located; verification pending |
| Rotate Image (#48) | [RotateMatrix90.java](./05-Two-D-Arrays/01-Matrix-Fundamentals/RotateMatrix90.java) | Path located; verification pending |
| Reverse String (#344) | [ReverseString.java](./06-Strings/ReverseString.java) | Path located; verification pending |
| Valid Palindrome (#125) | [ValidPalindrome.java](./06-Strings/ValidPalindrome.java) | Path located; verification pending |
| Single Number (#136) | [LeetCode-136-SingleNumber.java](./03-Arrays/LeetCode/Easy/LeetCode-136-SingleNumber.java) | `singleNumber(int[])` added in PR #68; 3,000 randomized pair/unique cases; class wrapper required; CI pending |
| Power of Two (#231) | [PowerOfTwo.java](./07-Bit-Manipulation/02-Bitwise-Problem-Patterns/PowerOfTwo.java) | Path located; verification pending |
| Linked List Cycle (#141) | [LinkedListCycle.java](./11-Linked-Lists/01-Part-A-Singly-Linked-List/LinkedListCycle.java) | Path located; verification pending |
| Reverse Linked List (#206) | [ReverseLinkedList.java](./11-Linked-Lists/01-Part-A-Singly-Linked-List/ReverseLinkedList.java) | Path located; verification pending |
| Middle of Linked List (#876) | [MiddleOfLinkedList.java](./11-Linked-Lists/01-Part-A-Singly-Linked-List/MiddleOfLinkedList.java) | Path located; verification pending |
| Remove Nth from End (#19) | [RemoveNthFromEnd.java](./11-Linked-Lists/01-Part-A-Singly-Linked-List/RemoveNthFromEnd.java) | Path located; verification pending |
| Group Anagrams (#49) | [GroupAnagrams.java](./16-Heaps-and-Hashing/01-Hashing/GroupAnagrams.java) | `groupAnagrams` alias merged in PR #58; lowercase a-z contract |
| Kth Largest (#215) | [KthLargestElement.java](./16-Heaps-and-Hashing/02-Heaps-and-Priority-Queues/KthLargestElement.java) | `findKthLargest` alias merged in PR #58; heap implementation |
| Top K Frequent (#347) | [TopKFrequent.java](./16-Heaps-and-Hashing/02-Heaps-and-Priority-Queues/TopKFrequent.java) | `topKFrequent` alias merged in PR #58; tie contract documented |
| Median of Two Sorted Arrays (#4) | [LeetCode-4-MedianOfTwoSortedArrays.java](./03-Arrays/LeetCode/Advanced/LeetCode-4-MedianOfTwoSortedArrays.java) | `findMedianSortedArrays` alias; driver now checks `n == 0 && m == 0` without sum overflow and validates sorted input; 100,021 reference checks |
| Maximum Subarray (#53) | [LeetCode-53-MaximumSubarray.java](./03-Arrays/LeetCode/Moderate/LeetCode-53-MaximumSubarray.java) | `maxSubArray` int adapter merged in PR #58 |
| Find Duplicate Number (#287) | [FindDuplicateNPlusOne.java](./03-Arrays/05-Hashing-and-Frequency/FindDuplicateNPlusOne.java) | `findDuplicate` method matches; 5,000 reference checks |
| Assign Cookies (#455) | [AssignCookies.java](./18-Greedy/01-Greedy-Fundamentals/AssignCookies.java) | `findContentChildren` alias merged in PR #56 |
| Jump Game (#55) | [JumpGame.java](./18-Greedy/02-Greedy-Problem-Patterns/JumpGame.java) | `canJump` alias merged in PR #56 |
| Lemonade Change (#860) | [LemonadeChange.java](./18-Greedy/02-Greedy-Problem-Patterns/LemonadeChange.java) | `lemonadeChange` alias merged in PR #56 |
| Merge Intervals (#56) | [MergeIntervals.java](./18-Greedy/02-Greedy-Problem-Patterns/MergeIntervals.java) | Reusable `merge` method; 20,000 Greedy reference comparisons |
| Climbing Stairs (#70) | [ClimbingStairs.java](./20-Dynamic-Programming/02-Part-2-1D-DP/ClimbingStairs.java) | Path located; verification pending |
| House Robber (#198) | [HouseRobber.java](./20-Dynamic-Programming/02-Part-2-1D-DP/HouseRobber.java) | Path located; verification pending |


**Verification policy:** Mark a problem solution verified only after checking algorithm correctness, edge cases, and compiling/testing against a representative harness or judge. Company tags are omitted unless independently substantiated.
