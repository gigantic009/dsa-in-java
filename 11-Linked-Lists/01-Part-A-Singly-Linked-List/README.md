# Singly Linked Lists

A linked list stores elements in nodes. Each node references the next node; unlike an array, nodes need not be adjacent in memory. Access by position is not constant-time.

## Node model

A node commonly contains data and a reference to the next node. The list's head points to the first node; an empty list has head null.

## Core operations

- Traverse: follow next references until null.
- Insert at head: new node points to old head, then becomes head.
- Delete at head: head moves to head.next.
- Search: walk through nodes.
- Reverse: save `next`, redirect `current.next` to `previous`, then advance.
- Middle: move slow one step and fast two steps; this implementation returns the second middle for even-length lists.
- Remove nth from end: keep fast n links ahead of slow; a dummy node handles removal of the head.

## Worked pointer traces

### Iterative reverse

For `1 → 2 → 3 → null`:

| Step | previous | current | saved next | Link changed |
|---:|---|---|---|---|
| Start | null | 1 | — | — |
| 1 | 1 | 2 | 2 | 1 → null |
| 2 | 2 | 3 | 3 | 2 → 1 |
| 3 | 3 | null | — | 3 → 2 |

The new head is 3, giving `3 → 2 → 1 → null`. Save the next reference before redirecting a link, or the unprocessed suffix is lost.

### Remove the second node from the end

For `1 → 2 → 3 → 4 → 5` and n = 2, the fast pointer first moves two links from the dummy node. Then fast and slow advance together until fast reaches the tail. Slow is immediately before node 4, so changing `slow.next` to `slow.next.next` removes 4.

### Cycle detection

Floyd's algorithm moves slow by one link and fast by two. If they meet, a cycle exists; if fast reaches null, the list is acyclic. The demo's cycle-link index must be -1 (no cycle) or a valid node index.

## Complexity

| Operation | Time | Auxiliary space |
|---|---:|---:|
| Access/search | O(n) | O(1) |
| Iterative reverse | O(n) | O(1) |
| Recursive reverse | O(n) | O(n) call stack |
| Middle | O(n) | O(1) |
| Remove nth from end | O(n) | O(1) |
| Cycle detection | O(n) | O(1) |
| Palindrome check with restoration | O(n) | O(1) |

## Learning order

### Easy

Create/traverse, length, search, insertion/deletion, iterative/recursive reverse (`ReverseLinkedList.java`, `ReverseRecursive.java`), middle, remove duplicates (`RemoveDuplicatesSortedList.java`).

### Medium

Cycle detection (`LinkedListCycle.java`), merge sorted lists (`MergeSortedLists.java`), remove nth from end (`RemoveNthFromEnd.java`), palindrome (`LinkedListPalindrome.java`), intersection (`IntersectionOfLinkedLists.java`), add two numbers, reverse k groups.

### Challenge

Merge k sorted lists and copy a list with random pointers.

## Common mistakes

- Updating a pointer before saving the link needed next.
- Incorrect handling of head or empty list.
- Losing the tail in insertion.
- Forgetting dummy/sentinel nodes can simplify edge cases.
- Comparing node identity versus values when the problem requires node identity.
- Forgetting to restore the second half after checking a palindrome.
- Treating the first middle and second middle as interchangeable for even-length lists.

## Checkpoint

Draw pointer changes before implementing reverse, merge, cycle detection and remove nth from end. Test empty, one-node, two-node, odd-length, even-length and invalid-position cases.
