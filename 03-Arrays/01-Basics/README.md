# Array Fundamentals

## Theory
- Declaration, initialization, indexing and traversal.
- Length, update, insertion/deletion by shifting.
- Min/max, reverse, rotate and linear search.
- Reference semantics and arrays as method arguments.

## Implemented solutions
- [Find minimum and maximum](ArrayMinMax.java) — `findMinMax(int[])` returns `{minimum, maximum}` and rejects null/empty input.
- [Second one-pass min/max example](FindMaximumMinimum.java) — exposes `findMinMax(int[])` and uses the same explicit single traversal in its console driver.
- [Right rotate by one](CyclicallyRotateArrayByOne.java) — `rotateRightByOne(int[])` mutates the array in O(n) time and O(1) extra space; empty and single-element arrays are unchanged.
- [Kth smallest and largest](FindKthMinMax.java) — `findKthMinMax(int[], int)` returns `{kthSmallest, kthLargest}` from one sorted copy; O(n log n) time and O(n) extra space.
- [Kth largest by sorting](KthLargestElement.java) — `findKthLargest(int[], int)` is a standalone sorting demonstration; the canonical LeetCode #215 heap mapping is in `16-Heaps-and-Hashing`.
- [Kth smallest by sorting](KthSmallestElement.java) — `findKthSmallest(int[], int)` is a standalone sorting demonstration.
- [Reverse an array in place](ReverseArray.java) — `reverse(int[])` mutates the supplied array and rejects null; empty arrays are allowed.
- [Alternate non-negative and negative values](AlternatingPositiveNegative.java) — `rearrange(int[])` preserves order within each group, treats zero as non-negative, and places any extras at the end; O(n) time and O(n) extra space.
- [Minimize the maximum height difference](MinimizeMaximumHeightDifference.java) — `minimizeDifference(int[], int)` validates non-negative heights and k, sorts a copy, and checks each split; O(n log n) time and O(n) extra space.
- [Move negative values to the front](MoveNegativesToOneSide.java) — `moveNegatives(int[])` uses an in-place partition; it is not stable, and runs in O(n) time/O(1) extra space.
- [Product except self](ProductOfArrayExceptSelf.java) — `productExceptSelf(int[])` uses prefix/suffix products, handles zero counts explicitly, and throws if a required result cannot fit in `long`; O(n) time/O(1) extra space excluding output. The canonical LeetCode #238 `int[]` solution is in the LeetCode folder.
- [Three-way range partition](ThreeWayPartition.java) — `partition(int[], int, int)` places values below, within and above the inclusive range in O(n) time/O(1) extra space.
- [Union and intersection of sorted arrays](UnionIntersectionSortedArrays.java) — `unionAndIntersection(int[], int[])` returns unique sorted results and rejects null or unsorted inputs; O(n + m) time.

## Question checklist (Easy → Medium)
> These are the planned practice questions for this subtopic. A question is marked implemented only when its standalone Java file is committed here.

### Easy
- [x] Find minimum and maximum — `ArrayMinMax.java`
- [x] Reverse an array in place — `ReverseArray.java`
- [ ] Linear search for a target
- [ ] Check whether an array is sorted (non-decreasing)
- [ ] Find the second-largest distinct element
- [ ] Count occurrences of a given element
- [ ] Copy an array
- [ ] Insert an element at a given index (shifting)
- [ ] Delete an element at a given index (shifting)
- [ ] Left rotate an array by one position
- [x] Right rotate an array by one position — `CyclicallyRotateArrayByOne.java`
- [ ] Left rotate an array by k positions
- [ ] Move all zeroes to the end (preserve order)
- [x] Move negative values to one side — `MoveNegativesToOneSide.java`
- [ ] Remove duplicates from a sorted array (in-place)
- [x] Find the kth smallest element — `KthSmallestElement.java`
- [x] Find the kth largest element — `KthLargestElement.java`
- [x] Find the kth smallest and kth largest together — `FindKthMinMax.java`

### Medium
- [ ] Merge two sorted arrays
- [x] Union of two sorted arrays — `UnionIntersectionSortedArrays.java`
- [x] Intersection of two sorted arrays — `UnionIntersectionSortedArrays.java`
- [x] Rearrange non-negative and negative array elements alternately — `AlternatingPositiveNegative.java` (zero is non-negative)
- [ ] Leaders in an array
- [x] Minimize the maximum height difference — `MinimizeMaximumHeightDifference.java`
- [ ] Equilibrium index / pivot index
- [x] Product of array except self — `ProductOfArrayExceptSelf.java`
- [x] Three-way partition around an inclusive range — `ThreeWayPartition.java`

## Combinations of r elements

For [1, 2, 3, 4] and r = 2, choose indices in increasing order:

1. Choose 1, then 2, 3 or 4.
2. Choose 2, then 3 or 4.
3. Choose 3, then 4.

The output is 1 2, 1 3, 1 4, 2 3, 2 4, 3 4. Advancing the next start index prevents reusing an element and avoids permutation duplicates. When r = 0, there is one empty combination (printed as a blank line). If equal values occur at different indices, two different index combinations may print the same values; this example treats positions as distinct.

- **Time:** O(1 + C(n,r) × r), including the base case when r = 0.
- **Working space:** O(r + 1) for the current combination and recursion depth, excluding console output.

## Sources and company tags
- Problem descriptions and constraints should be linked to their original sources when each solution file is added.
- Company tags are added only when supported by credible interview reports or company-tagged problem databases; otherwise marked **Not verified**.


## Mini lesson: traversal and the running maximum

Suppose the input is `[7, 2, 9, 4]` and you want the largest value. Do not sort the array: sorting changes more information than you need and costs more time.

### Idea

Keep a variable named `maximum`. Initialize it using the first element, then visit each remaining element. If the current element is larger, replace `maximum`. After the loop, the variable contains the largest value seen so far.

### Trace

| Index | Value | Maximum before | Action | Maximum after |
|---:|---:|---:|---|---:|
| 0 | 7 | — | initialize | 7 |
| 1 | 2 | 7 | 2 is not larger | 7 |
| 2 | 9 | 7 | update | 9 |
| 3 | 4 | 9 | keep | 9 |

### Java example

```java
public class RunningMaximum {
    public static int maximum(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        int max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;
    }
}
```

### Why it works

After processing index `i`, the variable `max` is the greatest value among indices `0` through `i`. This is the loop invariant. Each new value either becomes the maximum or leaves the current maximum unchanged. When the loop ends, every element has been considered, so `max` is the array's maximum.

- **Time:** O(n), because each element is considered at most once.
- **Extra space:** O(1), because only a fixed number of variables are used.
- **Edge cases:** a single element; all negative values; repeated maximum values; empty array (rejected); null (rejected).

### Try before looking at other solutions

1. Change the method to return the minimum instead.
2. Return both minimum and maximum (decide how you want to represent the result).
3. Find the second-largest distinct value. What should happen when there is no second distinct value?
4. Count how many values are greater than a threshold `k`.

