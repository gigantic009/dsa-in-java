# Divide and Conquer

Divide and conquer is a strategy: **divide** a problem into smaller parts, **conquer** those parts recursively, and **combine** their results.

## How to recognize it

- The problem can be split into smaller related instances.
- Those instances are often independent.
- A combine step creates the answer for the larger instance.

## Lessons in this module

| Problem | File | Key idea |
|---|---|---|
| Binary search | [BinarySearch.java](./BinarySearch.java) | Halve a sorted search space |
| Merge sort | [MergeSort.java](./MergeSort.java) | Sort halves, then merge |
| Quickselect | [QuickSelect.java](./QuickSelect.java) | Partition to find an order statistic |
| Count inversions | [CountInversions.java](./CountInversions.java) | Count cross-half inversions while merging |
| Majority element | [MajorityElementDivideConquer.java](./MajorityElementDivideConquer.java) | Combine half-candidates and verify |

## Worked traces

### Binary search

Search for 7 in [1, 3, 5, 7, 9].

| Step | low | high | mid | Value | Decision |
|---:|---:|---:|---:|---:|---|
| 1 | 0 | 4 | 2 | 5 | 5 is smaller; move low to 3 |
| 2 | 3 | 4 | 3 | 7 | Target found at index 3 |

The midpoint is calculated as low + (high - low) / 2 to avoid overflowing low + high.

The input must be sorted in ascending order. If duplicates exist, this implementation may return any matching index, not necessarily the first or last.

### Merge sort

For [8, 3, 5, 1]:

1. Split into [8, 3] and [5, 1].
2. Split again into [8], [3], [5], and [1].
3. Merge each pair into [3, 8] and [1, 5].
4. Merge those halves into [1, 3, 5, 8].

The base case is an array of length zero or one: it is already sorted.

### Count inversions

An inversion is a pair of indices i < j where a[i] > a[j]. Equal values are not inversions.

For [2, 4, 1, 3], the inversions are (2, 1), (4, 1), and (4, 3), so the answer is 3. During merging, when a right-half value is smaller than the current left-half value, it is also smaller than every remaining value in the left half. Add the number of remaining left values in one step.

CountInversions.count sorts the supplied array as a side effect.

### Quickselect

To find the 2nd largest value in [7, 2, 5, 3, 9], convert the request to ascending index n - k = 3. Quickselect partitions around a pivot into values smaller than, equal to, and greater than it. It continues only in the group containing index 3; it does not need to sort the other groups.

The implementation chooses a random pivot and changes the input array while selecting. Duplicate values are handled together in the equal group.

### Majority element

A strict majority appears more than n / 2 times. For [2, 2, 1, 2, 3, 2, 2], the candidate is 2 and its final count is 5, which is greater than 7 / 2.

A candidate from a half is not automatically a majority of the full array. The method counts the final candidate across the entire input and rejects the array if no strict majority exists.

## Complexity comparison

| Algorithm | Time | Auxiliary space | Important contract |
|---|---|---|---|
| Binary search | O(log n) | O(1) | Input sorted ascending |
| Merge sort | O(n log n) | O(n) plus O(log n) stack | Sorts input |
| Quickselect | Average O(n), worst O(n^2) | O(1) | Validates k; rearranges input |
| Count inversions | O(n log n) | O(n) plus O(log n) stack | Returns long; sorts input |
| Majority element | O(n log n) | O(log n) stack | Requires a strict majority |

## Practice order

### Warm-up
- Binary search (iterative implementation here); implement recursive binary search as practice.

### Core
- Merge sort
- Quickselect (kth largest)

### Challenge
- Count inversions
- Majority element using divide and conquer
- Closest pair of points (implement as an extension)

## Input and edge-case checklist

- Try empty and one-element arrays where the method permits them.
- For binary search, test a missing target, duplicates, negative values and an unsorted console input.
- For merge sort and inversion counting, test duplicates, already-sorted and reverse-sorted arrays.
- For quickselect, test k = 1, k = n, duplicate-heavy arrays and invalid k.
- For majority element, test all-equal input, a strict majority split across both halves, and an array with no majority.

## Checkpoint

Explain the divide, conquer, and combine steps for merge sort. Trace a 5-element array. Compare quicksort's average and worst-case time. State which methods mutate their input and why a majority candidate must be verified.
