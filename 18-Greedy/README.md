# Greedy Algorithms

Greedy algorithms make a locally preferred choice at each step. They are correct only when that choice can be justified as part of an optimal solution. A plausible local choice is not a proof.

## Learning path

1. [Greedy fundamentals](01-Greedy-Fundamentals/README.md): safe choices and exchange arguments.
2. [Problem patterns](02-Greedy-Problem-Patterns/README.md): reachability, change-making and interval merging.

## A proof checklist

For each proposed greedy rule:

1. State the choice precisely.
2. State the input assumptions.
3. Show that an optimal solution can be changed to include this choice without becoming worse (an exchange argument), or provide another proof.
4. Show that the remaining problem has the same structure.
5. Test small counterexamples to plausible but incorrect choices.

## Worked examples

### Activity selection

Sort activities by finish time and repeatedly take the next activity whose start is at or after the last selected finish. The source uses the convention that activities may touch at an endpoint.

For the sample activities (start/end pairs) (1,2), (3,4), (0,6), (5,7), (8,9), (5,9), the selected set is (1,2), (3,4), (5,7), (8,9): four activities.

**Why earliest finish is safe:** take an optimal schedule and compare its first activity B with the earliest-finishing activity A. Since A finishes no later than B, replacing B with A leaves at least as much time for every later activity. The schedule can therefore include A without reducing its size.

Time O(n log n) for sorting; O(n) extra space for the copied activities.

### Fractional knapsack

When fractions are allowed, sort by value/weight ratio and take as much as possible from the highest-ratio item first.

For capacity 50 and items (value, weight) (60,10), (100,20), (120,30), the ratios are 6, 5 and 4. Take all 10 units of the first item, all 20 of the second, and 20/30 of the third. Total value = 60 + 100 + 80 = 240.

**Why the ratio rule is safe:** if a solution uses weight from a lower-ratio item while a higher-ratio item is still available, exchanging the same weight for the higher-ratio item cannot reduce value. Repeating this exchange produces the greedy order. This proof depends on divisible items and positive weights; it does not prove the 0/1 knapsack rule.

Time O(n log n); O(n) extra space for the sorted copy. The implementation rejects positive ratios that overflow or underflow to zero, uses the stored value for a whole item, fraction × value for normal partial fractions and amount × ratio for zero/subnormal fractions, and throws if the computed IEEE-754 sum becomes non-finite (small contributions can still round away).

### Assign Cookies

Sort copies of the greed factors and cookie sizes. Give the smallest cookie that can satisfy the least-greedy remaining child. A larger cookie cannot help that child more, and may be needed by a child with a larger greed factor. The implementation preserves the caller's arrays.

Time O(n log n + m log m); O(n + m) extra space for the copies.

## Problem patterns

- **Jump Game:** maintain the farthest reachable index. If the scan reaches an index beyond it, the end is unreachable. Time O(n), extra space O(1).
- **Lemonade Change:** maintain counts of $5 and $10 bills. For a $20 bill, prefer one $10 plus one $5 over three $5 bills because $5 bills are more flexible. Time O(n), extra space O(1).
- **Merge Intervals:** sort by start and extend the current interval while the next start is no greater than the current end. This implementation merges touching endpoints and leaves the input unchanged. Time O(n log n), O(n) copy/output space.
- **Minimum Coins:** sorting denominations descending and taking as many as possible is only a demonstration. For coins [1,3,4] and amount 6, it chooses 4+1+1 (three coins), while 3+3 uses two. Use dynamic programming or prove the denomination system has the required greedy property before claiming optimality.

## Complexity summary

| Algorithm | Time | Extra space |
|---|---|---|
| Activity Selection | O(n log n) | O(n) |
| Fractional Knapsack | O(n log n) | O(n) |
| Assign Cookies | O(n log n + m log m) | O(n + m) |
| Jump Game | O(n) | O(1) |
| Lemonade Change | O(n) | O(1) |
| Merge Intervals | O(n log n) | O(n) |
| Minimum Coins | O(d log d + c) | O(d + c) |

Here d is the number of denominations and c is the number of coins returned. The last bound describes this implementation, not a guarantee of minimum coin count.

## Practice

- [ ] N Meetings in One Room
- [ ] Minimum Number of Platforms
- [ ] Job Sequencing
- [ ] Gas Station
- [ ] Huffman Coding

## Checkpoint

For each implemented algorithm, state the greedy choice, its proof or limitation, its input contract, and its time/space complexity.


## Verified LeetCode mappings

Problem IDs, titles and difficulty labels were checked against the official problem pages on 2026-12-02.

| Problem | Difficulty | Repository method | Judge method |
|---|---|---|---|
| [#455 Assign Cookies](https://leetcode.com/problems/assign-cookies/) | Easy | `AssignCookies.findContentChildren(g, s)` | `findContentChildren(int[] g, int[] s)` |
| [#55 Jump Game](https://leetcode.com/problems/jump-game/) | Medium | `JumpGame.canJump(nums)` | `canJump(int[] nums)` |
| [#860 Lemonade Change](https://leetcode.com/problems/lemonade-change/) | Easy | `LemonadeChange.lemonadeChange(bills)` | `lemonadeChange(int[] bills)` |
| [#56 Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | `MergeIntervals.merge(intervals)` | `merge(int[][] intervals)` |

The algorithm method names and parameter/return types now match these judge methods. The examples still use named classes and static methods; a submission needs the platform's `Solution` wrapper. The other Greedy examples (Activity Selection, Fractional Knapsack and Minimum Coins) are not LeetCode mappings in this module.
