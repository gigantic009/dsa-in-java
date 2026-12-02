# Greedy Problem Patterns

## Jump Game — LeetCode 55

Maintain the farthest index reachable from any position scanned so far.

For [2, 3, 1, 1, 4]:

| Index | Jump | Farthest after processing |
|---:|---:|---:|
| 0 | 2 | 2 |
| 1 | 3 | 4 |

The last index is reachable. If the scan ever reaches i greater than farthest, no earlier position can reach i, so return false.

- Time O(n), extra space O(1).
- Empty input returns false; negative jump lengths are rejected.

## Lemonade Change — LeetCode 860

Track counts of $5 and $10 bills. For a $20 bill, use $10 + $5 when possible; otherwise use three $5 bills. This preserves the more flexible $5 bills.

For [5, 5, 5, 10, 20]:

1. Three $5 bills arrive.
2. The $10 customer consumes one $5.
3. The $20 customer consumes one $10 and one $5.
4. Change is possible; one $5 remains.

- Time O(n), extra space O(1).
- Only $5, $10 and $20 bills are accepted.

## Merge Intervals — LeetCode 56

Sort intervals by start. Keep one current interval. If the next start is at most the current end, extend the end; otherwise emit the current interval and begin a new one.

For [[1,3], [2,6], [8,10], [15,18]], the result is [[1,6], [8,10], [15,18]].

This implementation merges touching endpoints (for example [1,2] and [2,3]) and copies the input before sorting.

- Time O(n log n), O(n) copy/output space.
- Rejects null rows, wrong-length rows and start > end.

## Minimum Coins — illustrative, not generally optimal

The implementation takes larger denominations first. This is optimal only for coin systems with a proven greedy property.

Counterexample: denominations [1,3,4], amount 6. Greedy chooses 4+1+1 (three coins); the optimal answer is 3+3 (two coins). A successful representation is not proof of a minimum representation.

- Sorting d denominations: O(d log d).
- The loop also runs once per returned coin c, so total time O(d log d + c).
- The returned list uses O(c) space.

## Practice

- [ ] Jump Game II
- [ ] Partition Labels
- [ ] Meeting Rooms
- [ ] Minimum Arrows to Burst Balloons
- [ ] Huffman Coding

## Checkpoint

For each pattern, trace the maintained state, explain why the local choice is safe (or state why it is only a heuristic), and include empty, boundary and invalid-input tests.
