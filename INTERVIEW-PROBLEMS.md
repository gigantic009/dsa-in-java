# Independent DSA Practice Roadmap

This practice roadmap is independently organized around common algorithmic concepts and publicly available problem descriptions. It does not reproduce a private course workbook, its ordering, company labels, or proprietary metadata. Use the linked public problem platforms for their official statements.

## Arrays and fundamentals
- [Two Sum — LeetCode 1](https://leetcode.com/problems/two-sum/)
- [Best Time to Buy and Sell Stock — LeetCode 121](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
- [Contains Duplicate — LeetCode 217](https://leetcode.com/problems/contains-duplicate/)
- [Maximum Subarray — LeetCode 53](https://leetcode.com/problems/maximum-subarray/)
- [Product of Array Except Self — LeetCode 238](https://leetcode.com/problems/product-of-array-except-self/)
- [Single Number — LeetCode 136](https://leetcode.com/problems/single-number/)

## Two pointers and windows
- [Container With Most Water — LeetCode 11](https://leetcode.com/problems/container-with-most-water/)
- [3Sum — LeetCode 15](https://leetcode.com/problems/3sum/)
- [Longest Consecutive Sequence — LeetCode 128](https://leetcode.com/problems/longest-consecutive-sequence/)
- [Trapping Rain Water — LeetCode 42](https://leetcode.com/problems/trapping-rain-water/)

## Searching and sorting
- [Binary Search — LeetCode 704](https://leetcode.com/problems/binary-search/)
- [Search in Rotated Sorted Array — LeetCode 33](https://leetcode.com/problems/search-in-rotated-sorted-array/)
- [Find Minimum in Rotated Sorted Array — LeetCode 153](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
- [Sort Colors — LeetCode 75](https://leetcode.com/problems/sort-colors/)
- [Next Permutation — LeetCode 31](https://leetcode.com/problems/next-permutation/)

## Recursion and backtracking
- [Permutations — LeetCode 46](https://leetcode.com/problems/permutations/)
- [Subsets — LeetCode 78](https://leetcode.com/problems/subsets/)
- [N-Queens — LeetCode 51](https://leetcode.com/problems/n-queens/)

## Linked lists
- [Reverse Linked List — LeetCode 206](https://leetcode.com/problems/reverse-linked-list/)
- [Linked List Cycle — LeetCode 141](https://leetcode.com/problems/linked-list-cycle/)
- [Remove Nth Node From End — LeetCode 19](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)

## Stacks and queues
- [Valid Parentheses — LeetCode 20](https://leetcode.com/problems/valid-parentheses/)
- [Next Greater Element I — LeetCode 496](https://leetcode.com/problems/next-greater-element-i/)
- [Sliding Window Maximum — LeetCode 239](https://leetcode.com/problems/sliding-window-maximum/)

## Trees
- [Maximum Depth of Binary Tree — LeetCode 104](https://leetcode.com/problems/maximum-depth-of-binary-tree/)
- [Invert Binary Tree — LeetCode 226](https://leetcode.com/problems/invert-binary-tree/)
- [Lowest Common Ancestor of a Binary Tree — LeetCode 236](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/)

## Graphs
- [Number of Islands — LeetCode 200](https://leetcode.com/problems/number-of-islands/)
- [Course Schedule — LeetCode 207](https://leetcode.com/problems/course-schedule/)
- [Clone Graph — LeetCode 133](https://leetcode.com/problems/clone-graph/)

## Dynamic programming
- [Climbing Stairs — LeetCode 70](https://leetcode.com/problems/climbing-stairs/)
- [House Robber — LeetCode 198](https://leetcode.com/problems/house-robber/)
- [Coin Change — LeetCode 322](https://leetcode.com/problems/coin-change/)
- [Longest Common Subsequence — LeetCode 1143](https://leetcode.com/problems/longest-common-subsequence/)

## How to use
1. Learn the pattern from the topic lesson.
2. Attempt the linked problem independently.
3. Write down your reasoning and complexity.
4. Test edge cases and compare your implementation against the official problem requirements.
5. Record your own progress; this list contains no company-frequency claims.

Problem statements and platform trademarks belong to their respective owners. Links point to public problem pages; this repository does not reproduce their full statements.


## Newer pattern-focused practice (research snapshot: 5 Dec 2026)

This section is a supplemental practice set assembled from publicly shared interview reports and independent pattern guides reviewed on 5 December 2026. These reports are anecdotal and self-reported; they do **not** establish that a company routinely asks a problem or guarantee future interview questions. Problem statements remain on their official platforms; this repository lists links and original pattern notes only.

| Pattern / skill | Problem | Difficulty | What to practise |
|---|---|---|---|
| Binary search on answer + greedy feasibility | [Split Array Largest Sum — LeetCode 410](https://leetcode.com/problems/split-array-largest-sum/) | Hard | Define a monotonic feasibility predicate; compare DP and optimized search |
| Reverse / grid dynamic programming | [Dungeon Game — LeetCode 174](https://leetcode.com/problems/dungeon-game/) | Hard | Work backward; define minimum health required at each cell |
| Data structure design + streaming | [Moving Average from Data Stream — LeetCode 346](https://leetcode.com/problems/moving-average-from-data-stream/) | Easy | Queue/ring-buffer design, rolling sum, fixed-window eviction |
| Merge-sort counting / Fenwick tree | [Count of Smaller Numbers After Self — LeetCode 315](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | Count while merging or use coordinate compression and a Fenwick tree |
| State compression + optimization DP | [Minimum Time to Finish the Race — LeetCode 2188](https://leetcode.com/problems/minimum-time-to-finish-the-race/) | Hard | Precompute stint costs, then optimize race segmentation |
| Prefix sum + difference / simulation | [Car Pooling — LeetCode 1094](https://leetcode.com/problems/car-pooling/) | Medium | Treat pickups/drop-offs as capacity changes; check every interval boundary |
| String DP | [Decode Ways — LeetCode 91](https://leetcode.com/problems/decode-ways/) | Medium | Separate valid one-digit and two-digit transitions; handle zero carefully |
| Hashing + remainder simulation | [Fraction to Recurring Decimal — LeetCode 166](https://leetcode.com/problems/fraction-to-recurring-decimal/) | Medium | Map remainder to output position; detect repeating cycles; handle sign and overflow |

### Interview reports and research notes

- A public LeetCode Discuss roundup of 2026 Google interview reports names graph/grid traversal, LC 410, trie + hash-map combinations and union-find invariants as reported patterns. It also cautions that exact first-hand reports are limited: [community roundup, 29 Sep 2026](https://leetcode.com/discuss/post/8546037/google-2026-interviews-8-leetcode-proble-6c8a/).
- A separate 2026 pattern-based practice guide recommends learning problem structures rather than relying on large undifferentiated lists: [Masai DSA interview patterns and practice set, updated 11 Nov 2026](https://www.masaischool.com/resources/dsa-interview-questions).
- Use these as leads for practice coverage, not as official company question banks. No proprietary statement, solution, company frequency table or provider workbook was copied into this repository.

### Self-test: identify the pattern before coding

For each new problem, write down (1) input structure, (2) output objective, (3) constraints, (4) brute-force baseline, (5) candidate pattern and its preconditions, (6) invariant or recurrence, (7) edge cases, and (8) time/space complexity. Then solve without looking at a pattern label and explain why your chosen approach is valid.


## Research-driven coverage gaps (reviewed 12 Dec 2026)

This small add-on deliberately targets patterns that are easy to under-practise in broad beginner lists. It is a practice suggestion, not a claim that a particular employer will ask these exact questions. Recent public pattern guides emphasize explaining constraints, invariants, and trade-offs rather than memorizing a fixed company question list ([Masai pattern guide, updated 12 Dec 2026](https://www.masaischool.com/resources/dsa-interview-questions); [DSA Tracker topic distribution, updated 5 Dec 2026](https://dsatracker.tech/blog/most-important-dsa-topics-for-interviews)).

| Skill gap | Public problem | Difficulty | Interview follow-up |
|---|---|---|---|
| Monotonic stack + next-greater reasoning | [Daily Temperatures — LeetCode 739](https://leetcode.com/problems/daily-temperatures/) | Medium | Explain why each index is pushed and popped at most once; test equal temperatures |
| Multi-source BFS and layer distance | [Rotting Oranges — LeetCode 994](https://leetcode.com/problems/rotting-oranges/) | Medium | Define the minute boundary; distinguish unreachable fresh cells from an empty queue |
| Graph traversal with visited-state correctness | [Clone Graph — LeetCode 133](https://leetcode.com/problems/clone-graph/) | Medium | Why memoize a clone before traversing neighbors? Handle cycles and shared neighbors |
| Greedy interval selection | [Non-overlapping Intervals — LeetCode 435](https://leetcode.com/problems/non-overlapping-intervals/) | Medium | Prove earliest-finish selection; clarify touching endpoints |
| DP state and transition design | [Longest Increasing Subsequence — LeetCode 300](https://leetcode.com/problems/longest-increasing-subsequence/) | Medium | Compare O(n²) DP with O(n log n) tails; explain why tails is not itself the final subsequence |
| Binary search on a monotone feasibility predicate | [Capacity To Ship Packages Within D Days — LeetCode 1011](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) | Medium | Derive lower/upper bounds; prove feasibility monotonicity and avoid overflow in midpoint |

### How to review yourself

For each problem, record the brute-force approach, chosen invariant/state, proof sketch, complexity, and at least three edge cases before checking an editorial. Do not label a solution interview-ready solely because it passes sample cases. Problem titles and links are pointers to the platform's canonical descriptions; no full statement or editorial solution is reproduced here.
