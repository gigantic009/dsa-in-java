# Heaps and Hashing — Fast Lookup and Priority

Hashing is useful when a problem needs fast membership or frequency lookup. A heap is useful when the next smallest or largest candidate is needed repeatedly. They solve different problems and are often combined.

## Learning path

1. Learn how HashMap and HashSet use hashing, equality and collision handling.
2. Use a frequency map for counting and grouping.
3. Understand the min-heap property and Java PriorityQueue.
4. Apply a size-k heap to Top-K and kth-largest problems.

## Part A — Hashing

[Hashing lessons](01-Hashing/README.md)

A HashMap stores key/value pairs; a HashSet stores unique values. Under typical hash distribution, lookup, insertion and removal are expected O(1), but this is not a sorted structure and its iteration order is not a contract.

### Worked trace: Two Sum

For values [2, 7, 11, 15] and target 9:

| Index | Value | Needed | Map before lookup | Result |
|---:|---:|---:|---|---|
| 0 | 2 | 7 | {} | 7 is absent; store 2 → 0 |
| 1 | 7 | 2 | {2 → 0} | 2 is present; answer is indices [0, 1] |

Store a value only after checking its complement. Otherwise, when the target is twice the current value, the same element could be used twice.

## Part B — Heaps and Priority Queues

[Heap lessons](02-Heaps-and-Priority-Queues/README.md)

A binary min-heap keeps each parent no greater than its children. The root is the minimum, but the rest of the array is not fully sorted. Java's PriorityQueue is a min-heap by default.

### Worked trace: kth largest with a size-k min-heap

For [3, 2, 1, 5, 6, 4] and k = 2:

1. Add 3, then 2. The heap contains two candidates; its root is 2.
2. Add 1. The heap is too large, so remove the smallest value 1.
3. Add 5, then remove 2.
4. Add 6, then remove 3.
5. Add 4, then remove 4.

The remaining candidates are 5 and 6; the root 5 is the 2nd largest. The heap never needs to store more than k values.

## Complexity comparison

| Pattern | Time | Extra space |
|---|---|---|
| HashSet/HashMap lookup, insert, remove | Expected O(1) per operation | O(n) for n stored entries |
| Two Sum with HashMap | Expected O(n) | O(n) |
| Group Anagrams with a 26-count key | O(n × L) for n strings of average length L | O(n × L) for stored groups/keys |
| Heap peek | O(1) | — |
| Heap offer or poll | O(log h) for heap size h | O(h) storage |
| Kth largest with a size-k heap | O(n log k) | O(k) |
| Top K frequent with a size-k heap | O(n + m log k), where m is the number of distinct values | O(n + k) |

Hashing bounds are expected-case, not a promise of sorted order or unconditional worst-case O(1). The Top-K complexity depends on counting frequencies first and then maintaining the heap.

## Common mistakes

- Assuming HashMap iteration order is sorted or stable.
- Defining equals without a consistent hashCode.
- Mutating an object after using it as a hash key.
- Using subtraction in a comparator (a - b can overflow); prefer Integer.compare.
- Assuming PriorityQueue iteration returns sorted order; repeatedly poll if sorted order is required.
- Forgetting that equal priorities need an explicit tie-breaker if deterministic output matters.

## Practice

1. Count frequencies with HashMap.
2. Detect duplicates with HashSet.
3. Group lowercase anagrams by a 26-count signature.
4. Solve kth largest with a size-k min-heap.
5. Solve Top K frequent and explain how ties are handled.
6. Compare the heap approach with Quickselect for kth largest.

## Checkpoint

Explain why hashing is expected O(1), why a heap is not a sorted array, how a size-k heap maintains its invariant, and where each algorithm stores its auxiliary state.
