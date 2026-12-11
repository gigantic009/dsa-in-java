# Interview Follow-up Practice: Graphs, Trees, Prefix Sums and Variations

This is an **original practice set** built from broad topic patterns mentioned in public 2026 interview-experience summaries. It does not reproduce candidate-reported prompts or claim these exact exercises were asked at any company.

Research checked on **8 December 2026**:
- FastPrep, *Google India SWE Intern Interview Questions: 8 Experiences* (reports dated Jul–Sep 2026; updated 18 Nov 2026): https://www.fastprep.io/experience/google-india-swe-intern-interview-questions-8-experiences-zn7i4kukc7
- LeetCode Discuss, *Google 2026 interviews — 8 LeetCode problems confirmed sighted + the patterns behind them* (29 Sep 2026; community-collected reports, not official company material): https://leetcode.com/discuss/post/8546037/google-2026-interviews-8-leetcode-proble-6c8a/
- InternDoor, *What Indian tech interviews ask: 233 reports show* (29 Nov 2026; candidate-report synthesis): https://blog.interndoor.com/tech-interview-questions-india-candidate-reports

The reports are small or self-selected samples. Treat them as inspiration for coverage, not a prediction, guaranteed company question bank, or statistically representative ranking.

## How to use this set

For each exercise:
1. Clarify constraints and whether input mutation is allowed.
2. State a brute-force approach first.
3. Identify the pattern and its preconditions.
4. Write an invariant or recurrence before coding.
5. Test a normal case, a boundary case, duplicates, and a follow-up.
6. Explain time and auxiliary space, including the data structures used.

## Exercise 1 — Equal split after one removal

Given an integer array, determine whether removing **at most one** element can leave a non-empty prefix and suffix whose sums are equal. Return the removed index, or a clear no-solution result. Define how the answer should behave for arrays shorter than three elements.

**Practice goals**
- Prefix/suffix sums; avoid recomputing both sides for every index.
- Use long if input values or aggregate sums can exceed int.
- Explain whether the removal is optional or mandatory and avoid ambiguous return values.

**Follow-up:** return all valid removal indices in ascending order. Discuss output-sensitive complexity.

## Exercise 2 — Minimum-cost cuts to disconnect every root-to-leaf path

A rooted tree has a non-negative cost on each edge. Find the minimum total cost of deleting edges so that no original leaf remains reachable from the root. The root itself is not considered a leaf when it has children; define the single-node tree case explicitly.

**Practice goals**
- Tree DP or a carefully justified bottom-up greedy recurrence.
- State whether deleting an edge disconnects its entire descendant subtree.
- Prove why independently solving child subtrees combines correctly.

**Follow-up:** return one optimal set of edges as well as the cost. Compare memory needed to reconstruct a solution.

## Exercise 3 — Count pairs with equal index-adjusted values

For an array a, count pairs i < j satisfying a[i] - i == a[j] - j.

**Practice goals**
- Transform the equality before selecting a data structure.
- Count earlier matching keys with a frequency map in one pass.
- Discuss integer width, zero-based indexing and answer overflow.

**Follow-up:** count pairs satisfying abs(a[i] - a[j]) == j - i. Explain why the transformed key or counting strategy changes and prove the new condition.

## Exercise 4 — Submatrix sum equals a target

Given an integer matrix and target k, count all non-empty rectangular submatrices whose sum is exactly k.

**Practice goals**
- Compress a pair of row boundaries (or column boundaries) into a one-dimensional array.
- Reuse the prefix-sum + frequency-map method for counting subarrays.
- Compare complexity when the matrix is much taller than it is wide; choose which dimension to pair.

**Follow-up:** return the coordinates of one matching rectangle. State the extra storage and tie-breaking rule.

## Exercise 5 — Topological ordering with duplicate edges

Given a directed graph, return a topological order or report that a cycle exists. Input may contain repeated copies of the same edge.

**Practice goals**
- Kahn's algorithm and indegree bookkeeping.
- Decide whether duplicate edges represent distinct constraints; for this exercise, duplicates are redundant and must not inflate indegree.
- Use a stable deterministic tie-break (smallest available vertex first) if required by the contract.

**Follow-up:** if multiple valid orders exist, return the lexicographically smallest. Explain why a min-heap changes the complexity.

## Exercise 6 — Shortest path with zero- and one-cost edges

Given a directed or undirected graph whose edge weights are only 0 or 1, find shortest distances from a source or report unreachable vertices.

**Practice goals**
- 0–1 BFS with a deque: push zero-cost relaxations to the front and one-cost relaxations to the back.
- Explain why ordinary FIFO BFS does not guarantee shortest weighted paths.
- Compare with Dijkstra and state the graph representation and complexity assumptions.

**Follow-up:** reconstruct one shortest path to a requested target, handling equal-length alternatives with a documented tie rule.

## Reflection checklist

- Which exercise changed most when a follow-up altered its contract?
- Which data structure was selected because of an invariant rather than habit?
- Which inputs can overflow an int sum or pair count?
- Did the implementation distinguish invalid input from a valid no-solution result?
- Can you prove correctness without relying only on sample outputs?
