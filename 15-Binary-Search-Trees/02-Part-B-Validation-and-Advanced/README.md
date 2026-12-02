# BST — Part B: Validation and Advanced

## Implemented
- [x] Validate a BST using inherited bounds — [ValidateBST.java](ValidateBST.java)
- [x] Kth smallest element — [KthSmallestBST.java](KthSmallestBST.java)
- [x] Convert a sorted distinct array into a height-balanced BST — [SortedArrayToBST.java](SortedArrayToBST.java)

## Worked trace: kth smallest

For this BST:

```text
        5
       / \
      3   7
     / \ / \
    2  4 6  8
```

Inorder traversal visits `2, 3, 4, 5, 6, 7, 8`. With `k = 4`, the visits are counted as 1, 2, 3, 4 and the method returns 5 immediately. The value of k is one-based; k = 0 or k larger than the node count throws `IllegalArgumentException`.

The iterative traversal stores the path down the left side in a stack. Its time is O(h + k) when it stops after k visits, with O(h) auxiliary space; the worst case is O(n).

## Worked trace: validation bounds

A valid BST must obey every ancestor's rule, not only the parent rule. If 12 appears as the right child of 5 inside the left subtree of 10, it is invalid: 12 is greater than 5 but still must be smaller than 10. `ValidateBST` passes inherited lower and upper bounds and uses `long` sentinels so `Integer.MIN_VALUE` and `Integer.MAX_VALUE` remain valid node values.

## Build a balanced BST from a sorted array

`SortedArrayToBST.build(values, low, high)` uses an inclusive range and requires that selected range to be strictly increasing. For `[1, 2, 3, 4, 5, 6, 7]`, the middle value 4 becomes the root, then the left and right halves are built recursively. Inorder traversal reproduces the original range.

An empty range is represented by `low == high + 1`; for an empty array, call `build(values, 0, -1)`. Duplicate values are rejected because this repository uses a strict BST.

## Edge-case checklist
- Empty tree, one node, and a skewed tree
- k = 0, k = 1, k = node count, and k greater than node count
- Integer.MIN_VALUE and Integer.MAX_VALUE as valid BST keys
- A duplicate key and a descendant that violates an ancestor's bound
- Empty sorted range, singleton range, duplicate values, unsorted values and invalid bounds

## Future practice (not implemented here)
- [ ] LCA in a BST
- [ ] Recover swapped nodes
- [ ] Merge BSTs
- [ ] Other balancing patterns

## Complexity
- Validate BST: O(n) time, O(h) recursion stack
- Kth smallest: O(h + k) until the answer is found, O(n) worst case; O(h) stack
- Sorted array to balanced BST: O(n) time and O(log n) recursion stack
