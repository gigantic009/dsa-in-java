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


## Research update: data-structure design and search-state practice (13 Dec 2026)

A targeted coverage check against recent pattern-first interview curricula suggests useful practice in **API-style data structure design** and **search where the state is more than a single node/cell**. These are learning recommendations—not claims about company question frequency. Use canonical public problem pages for requirements; this repository adds only original study prompts and pattern notes.

| Pattern / skill | Problem | Difficulty | What to practise |
|---|---|---|---|
| Hash map + doubly linked list; O(1) operations | [LRU Cache — LeetCode 146](https://leetcode.com/problems/lru-cache/) | Medium | Define recency precisely; handle update vs insert, eviction, capacity one and repeated keys; explain why a plain queue cannot support O(1) promotion |
| Ordered map / binary search over timestamps | [Time Based Key-Value Store — LeetCode 981](https://leetcode.com/problems/time-based-key-value-store/) | Medium | Multiple values for one key, non-exact timestamp lookup, monotonic timestamp assumption, and binary-search boundary behavior |
| BFS over implicit word graph | [Word Ladder — LeetCode 127](https://leetcode.com/problems/word-ladder/) | Hard | Define neighbors without materializing every edge; visitation timing, shortest-path guarantee, absent end word and complexity of wildcard buckets |
| Trie + backtracking on a grid | [Word Search II — LeetCode 212](https://leetcode.com/problems/word-search-ii/) | Hard | Combine prefix pruning with visited-cell restoration; avoid duplicate output; discuss trie pruning after a word is found and board/word constraints |

### Interview follow-up drills

- **LRU Cache:** What changes if capacity is zero? Which operations must update recency? Why must map and list updates remain consistent after eviction?
- **TimeMap:** Why is binary search valid only if per-key timestamps are ordered? What should a lookup return when the query precedes the first timestamp?
- **Word Ladder:** Compare ordinary BFS with bidirectional BFS. What is the correct visited key when using wildcard buckets, and how do you avoid repeatedly expanding a bucket?
- **Word Search II:** What invariant guarantees that the current path contains no repeated cell? When is it safe to remove a trie branch? Explain the worst-case search cost and why pruning helps without changing correctness?

### Sources and provenance

- [Masai — DSA interview patterns and practice problems, updated 12 Dec 2026](https://www.masaischool.com/resources/dsa-interview-questions): pattern-led practice and coverage guidance.
- [TeachTrails — 100 DSA problems by pattern, published 8 Dec 2026](https://teachtrails.com/dsa/dsa-interview-problem-list/): beginner-oriented study sequencing and problem coverage.
- [InterviewTech — coding pattern learning path](https://www.interviewtech.in/series/coding/): concept-first explanations for hashing, windows, DSU, intervals, DP and search patterns.

Sources are study guides, not official employer question banks. Titles, IDs and difficulty labels above refer to the linked LeetCode catalog entries; verify the platform's current metadata when using them in a formal tracker. No problem statements, editorial solutions or proprietary workbook content are reproduced.
