# Linked Lists — Understand References and Pointer Changes

## Prerequisites
Java references, classes, objects, arrays and basic complexity.

## 1. Node model

A linked list stores nodes connected through references. A singly linked node contains a value and a reference to the next node. The head reference identifies the first node; the last node points to null.

```text
head
 |
 v
[10 | next] -> [20 | next] -> [30 | null]
```

Nodes are not stored in one contiguous array. Following the next reference moves to the next node, so accessing an index requires traversal.

## 2. When a linked list helps

A linked list can insert or remove a node efficiently when the required link (and, for a singly linked list, its predecessor) is already known. It is not automatically faster than an array: searching for a value or reaching an index still takes O(n), and each node stores reference overhead.

## Part A — Singly linked lists

[Part A](01-Part-A-Singly-Linked-List/README.md) covers node design, traversal, insertion, deletion, search, length, reverse, middle, nth-from-end, merge and cycle detection.

## Part B — Doubly, circular and advanced lists

[Part B](02-Part-B-Doubly-Circular-and-Advanced/README.md) covers previous pointers, circular invariants, insertion/deletion and advanced list patterns.

## 3. Worked trace: reverse a singly linked list

Start with 10 → 20 → 30 → null. Keep three references:

- previous: the already reversed part.
- current: the node being processed.
- nextNode: the rest of the original list, saved before changing a link.

```java
Node previous = null;
Node current = head;

while (current != null) {
    Node nextNode = current.next;
    current.next = previous;
    previous = current;
    current = nextNode;
}

head = previous;
```

Trace:

| Step | previous | current | Link just changed |
|---:|---|---|---|
| Start | null | 10 | none |
| 1 | 10 | 20 | 10 → null |
| 2 | 20 → 10 | 30 | 20 → 10 |
| 3 | 30 → 20 → 10 | null | 30 → 20 |

Set head to previous. The final list is 30 → 20 → 10 → null.

**Invariant:** before each iteration, previous is the reversed prefix and current is the first node not yet processed. Saving nextNode before redirecting current.next prevents losing the rest of the list.

## 4. Doubly and circular list invariants

For a doubly linked list, a link change must keep both directions consistent: if A.next is B, then B.prev must be A. When removing a node, reconnect both its previous and next neighbours before discarding it.

A circular singly linked list has no null tail link. Starting from head, stop when traversal returns to head; do not wait for null or the loop will never terminate.

## Complexity

| Operation | Time | Notes |
|---|---:|---|
| Traverse or search | O(n) | May inspect every node |
| Access by index | O(n) | No random access |
| Insert at head | O(1) | Update head |
| Append | O(1) with tail, otherwise O(n) | Depends on whether tail is maintained |
| Delete a known node | O(1) when the required predecessor/link is available | Finding it may take O(n) |
| Reverse singly linked list | O(n) | O(1) extra space |
| Floyd cycle detection | O(n) | O(1) extra space |

Storing n nodes takes O(n) space. Recursive reversal uses O(n) call-stack space; iterative reversal avoids that stack cost.

## Common errors

- Losing the remainder of the list by overwriting next before saving it.
- Updating head incorrectly.
- Forgetting empty and single-node lists.
- Updating only one direction in a doubly linked list.
- Treating a circular list as though its tail points to null.
- Confusing the node to delete with the link that must be changed.

## Practice ladder

1. Traverse and count nodes.
2. Insert at the head and append using a tail reference.
3. Delete the head, tail and a middle value.
4. Reverse iteratively; then implement recursive reversal.
5. Find the middle and nth node from the end.
6. Detect a cycle using Floyd's slow and fast pointers.
7. Merge two sorted lists.
8. Repeat insertion and deletion for a doubly linked list.

## Checkpoint

- [ ] Draw the node links before and after each pointer update.
- [ ] Explain why the predecessor matters in a singly linked list.
- [ ] Handle empty, singleton, head and tail cases.
- [ ] Explain the doubly linked and circular invariants.
- [ ] State time and auxiliary-space complexity for each operation.
