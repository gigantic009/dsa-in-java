# Binary Search Trees — Ordered Binary Trees

## BST invariant

For every node:

- Every value in its left subtree is strictly smaller.
- Every value in its right subtree is strictly larger.
- The rule applies to the entire subtree, not only to the immediate children.

These implementations use a strict BST: duplicate values are ignored by insertion and are not valid in a tree checked by `ValidateBST`.

## Part A — Operations

[Operations](01-Part-A-Operations/README.md) contains search, insertion and deletion.

### Search and insertion

At each node, compare the target with the current value. A smaller target can only be in the left subtree; a larger target can only be in the right subtree. Insertion follows the same path until it reaches an empty child position.

### Deletion: three cases

1. **Leaf:** remove the node by returning `null` to its parent.
2. **One child:** return the non-null child to replace the deleted node.
3. **Two children:** copy the inorder successor (the smallest value in the right subtree), then delete the successor from its old position.

For the sample tree rooted at 5, deleting 5 chooses 6 as its successor. The resulting inorder traversal is `2 3 4 6 7 8`.

## Part B — Validation and advanced

[Validation and advanced](02-Part-B-Validation-and-Advanced/README.md) contains BST validation, kth-smallest and sorted-array-to-balanced-BST.

### Why validation needs ancestor bounds

Checking only the immediate children is insufficient. In this tree, 12 is greater than its parent 5 but still violates the root 10's rule because it appears in the left subtree:

```text
      10
     /
    5
     \
      12   <- invalid: it belongs to the right of 10
```

`ValidateBST` carries a lower and upper bound from every ancestor. Strict comparisons reject duplicates. `long` bounds allow the full `int` range, including `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.

### Kth smallest

Inorder traversal visits values in increasing order. Count each visited node; the kth visited node is the answer. The iterative implementation uses a stack so it can stop as soon as the answer is found.

### Build a balanced BST from a sorted array

`SortedArrayToBST.build(values, low, high)` uses an inclusive range. The selected range must be non-null and strictly increasing. An empty range is represented by `low == high + 1`; for an empty array, use `build(values, 0, -1)`.

For `[1, 2, 3, 4, 5, 6, 7]`, the middle value 4 becomes the root. The left and right halves are built recursively, producing a balanced tree. Inorder traversal reproduces the input.

## Complexity

Let `h` be the tree height:

- Search, insert and delete: O(h) time; recursive stack O(h).
- Validate BST: O(n) time and O(h) stack.
- Kth smallest: O(n) worst-case time, O(h) auxiliary space, with early stopping.
- Sorted array to balanced BST: O(n) time and O(log n) recursion stack.

A balanced BST has O(log n) height. A degenerate tree can have O(n) height, so do not claim logarithmic operations unless balance is maintained or guaranteed.

## Checkpoint

1. Explain why checking only parent-child order does not validate a BST.
2. Trace deletion for a leaf, a node with one child, and a node with two children.
3. Explain why inorder traversal is sorted.
4. Test empty input, singleton input, duplicates, an unsorted range, invalid bounds and both integer extremes.
