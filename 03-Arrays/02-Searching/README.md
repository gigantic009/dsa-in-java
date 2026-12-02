# Searching in Arrays

Searching algorithms rely on the shape of the input. Before choosing binary search, identify whether the data is sorted, rotated, or split across multiple sorted arrays.

## Implemented examples

| Problem | Testable method | Preconditions | Time | Auxiliary space |
|---|---|---|---|---|
| Binary search | `BinarySearch.search(int[], int)` | Ascending sorted array | O(log n) | O(1) |
| Common values in three arrays | `CommonElementsThreeSortedArrays.findCommon(int[], int[], int[])` | All three arrays sorted | O(n + m + k) | O(c) output |
| Minimum in a rotated array | `FindMinimumRotatedSortedArray.findMin(int[])` | Non-empty rotation of a non-decreasing array | O(log n) typical; O(n) worst with duplicates | O(1) |
| Median of equal-length arrays | `MedianOfEqualSortedArrays.findMedian(int[], int[])` | Equal-length, non-empty sorted arrays | O(n) | O(1) |
| Median of two sorted arrays | `MedianOfTwoSortedArrays.findMedian(int[], int[])` | Both sorted; at least one non-empty | O(log(min(n, m))) | O(1) |
| Next permutation | `NextPermutation.nextPermutation(int[])` | Any integer array; mutates input | O(n) | O(1) |
| Search rotated array | `SearchRotatedSortedArray.search(int[], int)` | Rotated ascending array with distinct values | O(log n) | O(1) |
| Sort 0, 1 and 2 | `Sort012.sort(int[])` | Every value is 0, 1 or 2; mutates input | O(n) | O(1) |

All examples expose a method so the algorithm can be tested without reading console input. The `main` methods are small demonstrations of input and output.

## How to choose the method

- **Binary search:** use only when the array is already sorted. The loop maintains an inclusive candidate interval `[left, right]`; every iteration removes a half that cannot contain the target.
- **Rotated-array search:** with distinct values, one half is sorted at every step. Check whether the target lies inside that half before discarding it.
- **Minimum in a rotated array:** compare the middle value with the rightmost value. Equality is ambiguous when duplicates exist, so the algorithm shrinks the right boundary and can degrade to O(n).
- **Median of two sorted arrays:** partition the smaller array and balance the total left partition. Sentinels represent missing values at partition edges. Do not merge the arrays.
- **Next permutation:** find the rightmost ascending pair, swap the pivot with the smallest larger suffix value, then reverse the suffix. If no pivot exists, reversing the whole array returns the first permutation.
- **Sort 0, 1 and 2:** maintain three regions for 0s, 1s and 2s. When a 2 is swapped from the right, re-check the value moved into the middle position.
- **Common values in three arrays:** advance the pointer at the smallest current value. Skip its duplicate run so the returned list contains each common value once.

## Worked traces

### Binary search

Search for 7 in [1, 3, 5, 7, 9].

| Step | left | right | mid | Value | Decision |
|---:|---:|---:|---:|---:|---|
| 1 | 0 | 4 | 2 | 5 | Move left to 3 |
| 2 | 3 | 4 | 3 | 7 | Found at index 3 |

Calculate the midpoint as `left + (right - left) / 2` to avoid overflowing `left + right`.

### Next permutation

For [1, 3, 2]:

1. The rightmost ascending pair has pivot 1.
2. The smallest suffix value greater than 1 is 2; swap them to get [2, 3, 1].
3. Reverse the suffix to get [2, 1, 3], the next lexicographic permutation.

For [3, 2, 1], no pivot exists, so reverse the entire array to [1, 2, 3].

### Median partition

For first = [1, 3] and second = [2, 4], a valid partition has left values [1, 2] and right values [3, 4]. The median is (2 + 3) / 2 = 2.5.

## Related LeetCode mappings

Some files here are console demonstrations rather than the canonical judge wrappers:
- #4 Median of Two Sorted Arrays — canonical mapping in the LeetCode Advanced folder; this file demonstrates the same partition algorithm.
- #31 Next Permutation — this file exposes the `nextPermutation` method; check the LeetCode folder for the canonical wrapper.
- #33 Search in Rotated Sorted Array — the dedicated judge wrapper is `../LeetCode/Moderate/LeetCode-33-SearchInRotatedSortedArray.java`.
- #75 Sort Colors — this file demonstrates the Dutch National Flag method.
- #154 Find Minimum in Rotated Sorted Array II — this file handles duplicates; the canonical judge mapping is in the LeetCode Advanced folder.

## Input and edge-case checklist

- Binary search: empty/single-element arrays, duplicates, negative values, absent target and unsorted console input.
- Common elements: empty arrays, duplicates in one or all arrays, no common value, and unsorted input.
- Rotated minimum: one element, no rotation, duplicates around the pivot, and all-equal values.
- Median: either input empty, both empty, equal lengths, odd/even combined length, integer extremes and unsorted console input.
- Next permutation: empty/single-element arrays, repeated values, descending input and integer extremes.
- Rotated search: empty array, pivot at either end, target absent and distinct-value precondition.
- Sort 0/1/2: empty array, all one value, alternating values and invalid values.

## Practice order

1. Binary search and rotated-array search.
2. Minimum in a rotated array and next permutation.
3. Sort 0/1/2 and common elements in three arrays.
4. Median of equal-length arrays, then the logarithmic partition method.

**Checkpoint:** Explain why the smaller array is used for the median partition, why duplicates make rotated-minimum search O(n) in the worst case, and why the next-permutation suffix must be reversed after the pivot swap.
