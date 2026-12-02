# Queues — FIFO, Deques and Breadth-First Processing

## 1. Queue abstraction

A queue is **First In, First Out (FIFO)**: enqueue adds at the back and dequeue removes from the front.

Java choices:

- `Queue` describes FIFO operations.
- `ArrayDeque` is a good general-purpose queue and deque.
- `Deque` supports operations at both ends.
- `PriorityQueue` removes by priority, not insertion order.
- A custom circular array is useful for learning index wrap-around.

For an `ArrayDeque`, `offerLast` adds at the back, `pollFirst` removes from the front and returns null if empty, and `peekFirst` reads the front.

## 2. Circular queue invariant

A circular array reuses freed positions rather than shifting all remaining elements. Track head, tail and size:

- head points to the next element to remove.
- tail points to the next free position for insertion.
- size distinguishes empty from full.
- After moving an index, wrap it with (index + 1) % capacity.

For a capacity-three queue:

| Operation | Logical queue | head | tail | size |
|---|---|---:|---:|---:|
| Start | [] | 0 | 0 | 0 |
| Enqueue A | [A] | 0 | 1 | 1 |
| Enqueue B | [A, B] | 0 | 2 | 2 |
| Enqueue C | [A, B, C] | 0 | 0 | 3 |
| Dequeue | [B, C] | 1 | 0 | 2 |
| Enqueue D | [B, C, D] | 1 | 1 | 3 |

The tail wraps to index 0 after reaching the end. A capacity-one queue is a useful boundary test.

[Queue fundamentals](01-Queue-Fundamentals/README.md) covers implementation, circular queue, operations and complexity.

## 3. Breadth-first search

BFS uses a queue to process vertices in the order they are discovered. Mark a vertex visited **when it is enqueued**, not when it is later removed; otherwise the same vertex can be added multiple times.

For an unweighted graph, BFS from a start vertex visits vertices in nondecreasing distance from that start. With an adjacency list, it takes O(V + E) time and O(V) auxiliary space.

## 4. Deque and sliding-window maximum

For a sliding window, a deque can store indices in decreasing value order:

1. Remove indices that have moved outside the current window.
2. Remove smaller values from the back because they cannot become the maximum while a newer, larger value remains.
3. Add the current index.
4. Once the first full window is formed, the front index is the maximum.

Each index enters and leaves the deque at most once, so the full scan is O(n) time and O(k) deque space for window size k.

[Queue patterns](02-Queue-Problem-Patterns/README.md) covers BFS, deques and sliding-window patterns.

## Complexity

| Operation/pattern | Time | Auxiliary space |
|---|---:|---:|
| Enqueue/dequeue/peek | O(1) typical | O(n) storage |
| Circular queue operation | O(1) | O(capacity) |
| BFS with adjacency list | O(V + E) | O(V) |
| Sliding-window maximum | O(n) | O(k) |

## Common mistakes

- Confusing FIFO order with priority ordering.
- Shifting all elements on every removal instead of using a circular index.
- Incorrect wrap-around.
- Failing to distinguish full from empty in a custom queue.
- Marking BFS vertices visited too late.
- Keeping expired indices in a sliding-window deque.

## Checkpoint

Implement a circular queue, test wrap-around and capacity one, run BFS on a small graph, and trace the deque for a sliding-window maximum. Explain each invariant and complexity.
