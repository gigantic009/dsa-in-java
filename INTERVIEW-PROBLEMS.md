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


## New design and streaming practice (research snapshot: 15 Dec 2026)

This original supplemental set extends the roadmap into online algorithms, event feeds, frequency-based eviction and interval-query reasoning. The research sources below are broad curriculum/interview-preparation references; they are not official employer question banks, and popularity claims should be treated as editorial or anecdotal.

| Skill | Public problem | Difficulty | Practice objective |
|---|---|---|---|
| Two heaps + online median | [Find Median from Data Stream — LeetCode 295](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | Maintain lower/upper heap size and ordering invariants; discuss duplicates, even counts and numeric representation |
| Hashing + ordered feed design | [Design Twitter — LeetCode 355](https://leetcode.com/problems/design-twitter/) | Medium | Merge per-user timelines, bound retrieval work, preserve ordering and discuss follow/unfollow semantics |
| LFU cache + recency tie-break | [LFU Cache — LeetCode 460](https://leetcode.com/problems/lfu-cache/) | Hard | Track frequency buckets and recency within a frequency; prove expected O(1) operations and handle capacity zero |
| Prefix counts + combinatorics | [Count Number of Nice Subarrays — LeetCode 1248](https://leetcode.com/problems/count-number-of-nice-subarrays/) | Medium | Compare prefix-frequency counting with a two-window difference; explain why the window preconditions hold |
| Offline queries + sorting | [Minimum Interval to Include Each Query — LeetCode 1851](https://leetcode.com/problems/minimum-interval-to-include-each-query/) | Hard | Sort intervals and queries, use a min-heap with lazy expiry, and preserve original query order |

### Follow-up drill

For each problem, first write the data-structure invariant and the operations it must support. Then state whether the complexity is worst-case, amortized or expected; identify what input distribution or implementation assumption is needed. Build tests for empty input, repeated values, ties, capacity limits, stale entries and adversarial operation order before optimizing.

### Research and attribution

- [Java DSA Interview Notes — pattern-based problem index](https://github.com/rahul22mrk/DSA-Interview-Notes-Java) (public community repository; use as a topic-discovery aid, not as proof of company frequency).
- [Java Interview Handbook](https://srisairevanth.github.io/java-interview-handbook/) (published 2026; compiled/run examples are explicitly distinguished from unexecuted snippets).
- [Masai Java interview questions](https://www.masaischool.com/resources/java-interview-questions) (updated 14 Dec 2026; explicitly notes that no company publishes its rubric and that its frequency framing is editorial).

Only problem titles, IDs and links are listed; official statements remain on their platforms. The follow-up prompts and learning objectives here are original.
