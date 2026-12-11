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

This supplemental set was assembled from public interview reports and independent pattern guides reviewed on 5 December 2026. Reports are anecdotal and self-reported; they do **not** establish that a company routinely asks a problem or guarantee future questions. Problem statements remain on official platforms; this repository lists links and original pattern notes only.

| Pattern / skill | Problem | Difficulty | What to practise |
|---|---|---|---|
| Binary search on answer + greedy feasibility | [Split Array Largest Sum — LeetCode 410](https://leetcode.com/problems/split-array-largest-sum/) | Hard | Define a monotonic feasibility predicate; compare DP and optimized search |
| Reverse / grid dynamic programming | [Dungeon Game — LeetCode 174](https://leetcode.com/problems/dungeon-game/) | Hard | Work backward; define minimum health required at each cell |
| Data structure design + streaming | [Moving Average from Data Stream — LeetCode 346](https://leetcode.com/problems/moving-average-from-data-stream/) | Easy | Queue/ring-buffer design, rolling sum, fixed-window eviction |
| Merge-sort counting / Fenwick tree | [Count of Smaller Numbers After Self — LeetCode 315](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | Count while merging or use coordinate compression and a Fenwick tree |
| State compression + optimization DP | [Minimum Time to Finish the Race — LeetCode 2188](https://leetcode.com/problems/minimum-time-to-finish-the-race/) | Hard | Precompute stint costs, then optimize race segmentation |
| Prefix sum + event simulation | [Car Pooling — LeetCode 1094](https://leetcode.com/problems/car-pooling/) | Medium | Model pickups/drop-offs as capacity changes; check interval boundaries |
| String DP | [Decode Ways — LeetCode 91](https://leetcode.com/problems/decode-ways/) | Medium | Separate valid one-digit and two-digit transitions; handle zero carefully |
| Hashing + remainder simulation | [Fraction to Recurring Decimal — LeetCode 166](https://leetcode.com/problems/fraction-to-recurring-decimal/) | Medium | Map remainder to output position; detect cycles; handle sign and overflow |

## Research-driven interview follow-ups: modeling before coding (11 Dec 2026)

The 2026 CoderPad hiring survey says interview exercises include algorithmic questions, real-world simulations, system design, pair programming, code review and debugging; it also emphasizes debugging and explaining decisions. A public, self-reported interview roundup mentions graph traversal with extra state, topological reasoning, Trie + HashMap combinations and Union-Find correctness. These are useful **practice directions**, not verified company-wide question frequencies or official question banks.

Try these original follow-up prompts after solving the canonical linked problems:

1. **Grid search with state:** Starting from [Number of Islands — LeetCode 200](https://leetcode.com/problems/number-of-islands/), modify a grid-navigation exercise so a move is legal only if the previous move came from a different direction. Define the BFS state (cell plus previous direction), visited key and termination condition. Explain why marking only the cell visited can lose valid paths.
2. **Dependency ranking:** Starting from [Course Schedule — LeetCode 207](https://leetcode.com/problems/course-schedule/), return a valid ordering and explain how to handle multiple valid answers, duplicate edges and a cycle. State whether adjacency order changes correctness or only which valid order is produced.
3. **Connectivity under repeated unions:** Starting from [Number of Provinces — LeetCode 547](https://leetcode.com/problems/number-of-provinces/), implement DSU with path compression and union by size. Explain the invariant, amortized complexity, and why ordinary DSU does not directly support arbitrary edge deletions.
4. **Prefix search plus ranking:** Starting from [Implement Trie — LeetCode 208](https://leetcode.com/problems/implement-trie-prefix-tree/), store a frequency map for words and return the top-k matching words for a prefix. Discuss where ranking work happens, how ties are ordered, and the trade-off between per-node caches and query-time filtering.
5. **Review/debug exercise:** Inspect a candidate BFS/DSU/Trie implementation with duplicated work, incorrect visited timing, integer overflow or unclear null/empty-input behavior. Identify the smallest counterexample, fix it, then add a regression test and explain complexity before and after.

For every follow-up, write: input contract, brute-force baseline, state representation, invariant, correctness argument, edge cases, test cases, time and space complexity. Avoid memorizing labels without understanding preconditions.

### Research notes and sources
- [CoderPad State of Tech Hiring 2026](https://coderpad.io/survey-reports/coderpad-state-of-tech-hiring-2026/) — survey of 650+ global developers/recruiters; supports the assessment-format and debugging/code-review emphasis, not specific DSA question claims.
- [Public LeetCode Discuss roundup of 2026 interview reports, 29 Sep 2026](https://leetcode.com/discuss/post/8546037/google-2026-interviews-8-leetcode-proble-6c8a/) — community synthesis; exact first-hand reports are limited.
- [Masai DSA interview patterns and practice set, updated 11 Nov 2026](https://www.masaischool.com/resources/dsa-interview-questions) — pattern-oriented practice, not a company question bank.
- [InternDoor interview report summary, 29 Nov 2026](https://blog.interndoor.com/tech-interview-questions-india-candidate-reports) — aggregates candidate reports; treat as self-reported trend data.

No proprietary statements, solutions, provider workbook, or company-frequency table were copied into this repository.

### Self-test: identify the pattern before coding
For each problem, write down (1) input structure, (2) output objective, (3) constraints, (4) brute-force baseline, (5) candidate pattern and preconditions, (6) invariant or recurrence, (7) edge cases, and (8) time/space complexity. Then solve without looking at a pattern label and explain why your approach is valid.
