# Heaps and Priority Queues

## Implemented examples

- [Kth largest element](KthLargestElement.java) — LeetCode 215
- [Top K frequent elements](TopKFrequent.java) — LeetCode 347

## 1. Heap property

A binary min-heap keeps each parent value less than or equal to its children. A max-heap reverses that relation. Only the parent/child priority property is guaranteed; the internal array is not fully sorted.

Java's PriorityQueue is a min-heap by default:

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
minHeap.offer(5);
minHeap.offer(2);
minHeap.offer(8);

int smallest = minHeap.peek(); // 2
int removed = minHeap.poll();  // 2
```

Use a reversed comparator for a max-heap. Prefer Integer.compare(a, b) over a - b because subtraction can overflow. PriorityQueue is not stable for equal priorities unless the comparator supplies a tie-breaker.

## 2. Kth largest with a size-k min-heap

For [3, 2, 1, 5, 6, 4] and k = 2:

- Add 3 and 2; the heap size is 2.
- Add 1; size becomes 3, so remove the smallest value 1.
- Add 5; remove 2.
- Add 6; remove 3.
- Add 4; remove 4.

The remaining values are 5 and 6. The min-heap root, 5, is the 2nd largest. The invariant is that after processing each prefix, the heap contains the largest at most k values seen so far.

Time: O(n log k). Extra space: O(k).

## 3. Top K frequent

First count each value with a HashMap. Then keep at most k candidates in a min-heap ordered by frequency. When the heap grows beyond k, remove its least frequent entry. At the end, the heap contains the k most frequent values.

LeetCode #347 guarantees that the answer is unique, so a tie that changes which values belong at the kth cutoff does not occur for valid inputs. The current example compares frequency only. For a general Top-K API where a tie can straddle the cutoff, add an explicit tie-breaker (for example, value ascending) and test the chosen membership rule. Comparing results as sets ignores output order; it does not make different tied memberships equivalent.

With n input values and m distinct values, frequency counting is expected O(n); heap selection is O(m log k). Space is O(n + k) for the map and heap. This is the straightforward heap solution, but when k is close to m it can be O(n log n); the problem's follow-up asks for better than O(n log n), for which bucket grouping by frequency can achieve O(n) time.

## Complexity

| Operation | Time |
|---|---:|
| Peek at root | O(1) |
| Offer / add | O(log h) |
| Poll / remove root | O(log h) |
| Build by repeated insertion | O(n log n) |
| Kth largest with size-k heap | O(n log k) |
| Top K frequent after counting | O(m log k) |

Here h is the current heap size and m is the number of distinct values.

## Future practice (not implemented)

- K closest points, merge K sorted arrays, median from data stream and task scheduler.
- Sliding-window median and smallest range covering K lists.

## Checkpoint

Explain why a min-heap of size k can return the kth largest value, trace every insertion/removal, and distinguish a heap's root guarantee from full sorting.
