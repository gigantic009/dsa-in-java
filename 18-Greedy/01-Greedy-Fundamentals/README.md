# Greedy Fundamentals

A greedy algorithm commits to a locally preferred choice. The hard part is not writing the loop; it is proving that the choice can belong to an optimal solution.

## A reusable proof pattern

An exchange argument often works like this:

1. Take an optimal solution.
2. Find the first place where it differs from the greedy choice.
3. Replace that choice with the greedy one.
4. Show feasibility is preserved and the objective does not get worse.
5. Repeat until an optimal solution follows the greedy choices.

## Activity Selection

**Choice:** among activities that can still be scheduled, select the one with the earliest finish time.

**Trace:** for (1,2), (3,4), (0,6), (5,7), (8,9), (5,9), sort by finish and select (1,2), (3,4), (5,7), (8,9). The result contains four activities.

**Proof idea:** the earliest-finishing activity leaves at least as much time for every later activity as the first activity in any other optimal schedule. Replacing that first activity cannot reduce the number of remaining compatible activities.

The implementation accepts start == end and treats touching endpoints as compatible. It sorts copied pairs, so the caller's arrays are unchanged.

Time O(n log n); extra space O(n).

## Fractional Knapsack

**Choice:** take available capacity from the item with the highest value/weight ratio.

**Trace:** capacity 50; items (60,10), (100,20), (120,30). Ratios are 6, 5 and 4. Take 10, then 20, then 20 units. Value = 60 + 100 + 80 = 240.

**Proof idea:** if a solution takes weight from a lower-ratio item while a higher-ratio item is available, exchanging equal weight for the higher-ratio item cannot decrease total value. Repeat until the highest ratios are used first.

This proof requires divisible items and positive weights. It does not apply to 0/1 knapsack. The implementation copies the item array and requires finite values, positive weights and a positive ratio representable as a finite double. For a whole item it uses the stored value directly. For a partial item it uses (amount/weight) × value when the fraction is representable, and falls back to amount × (value/weight) only when the fraction underflows to zero. Positive ratios that overflow or underflow to zero are rejected, and the method throws if the computed IEEE-754 sum becomes non-finite. A positive contribution smaller than the running total's unit in the last place can round away; use BigDecimal when exact decimal accumulation is required.

Time O(n log n); extra space O(n).

## Assign Cookies

**Choice:** sort both copies and try the smallest cookie against the least-greedy remaining child. If it is large enough, assign it; otherwise discard that cookie and try the next one.

**Proof idea:** a larger cookie is not needed to satisfy a child that can already take a smaller cookie; save it for a child with a larger greed factor.

The implementation sorts copies and does not mutate the input arrays.

Time O(n log n + m log m); extra space O(n + m).

## Common counterexample: 0/1 knapsack

A fractional-knapsack ratio proof cannot be reused when an item must be taken whole. The 0/1 problem needs a different argument, commonly dynamic programming.

## Practice

- [ ] Write the exchange argument for activity selection.
- [ ] Explain why fractional knapsack permits exchanging equal weights.
- [ ] Give a counterexample to a greedy 0/1 knapsack choice.
- [ ] Compare the sorted-copy behavior of Assign Cookies with in-place sorting.

## Checkpoint

Do not label a strategy optimal until you can state its assumptions and justify why replacing an optimal solution's first choice with the greedy choice is safe.
