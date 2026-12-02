# Binary Trees — Build a Strong Foundation

## Prerequisites

Recursion, references, stacks, queues and complexity analysis.

## Vocabulary

Root, parent, child, sibling, leaf, depth, height, subtree, path, complete, full and balanced. In this folder, maximum depth is measured in **nodes**; diameter is measured in **edges**.

## Learning sequence

- [Part 1: Fundamentals](01-Part-1-Fundamentals/README.md): node structure, counting nodes/leaves and maximum depth.
- [Part 2: Traversals](02-Part-2-Traversals/README.md): iterative inorder, preorder, postorder and level-order traversal.
- [Part 3: Advanced problems](03-Part-3-Advanced-Problems/README.md): invert tree, diameter, path sum and LCA.

## Worked trace: iterative traversals

For this tree:

```text
      1
     / \
    2   3
   / \
  4   5
```

- Preorder (node, left, right): 1, 2, 4, 5, 3.
- Inorder (left, node, right): 4, 2, 5, 1, 3.
- Postorder (left, right, node): 4, 5, 2, 3, 1.
- Level order (by depth): [1], [2, 3], [4, 5].

The iterative inorder stack stores ancestors whose left subtrees have not yet been completed. Level order uses a queue and snapshots its size before processing a level.

## Input contract for MaximumDepth

The console example reads level-order entries. The value -1 represents a missing child and is therefore reserved; it cannot also be used as an actual node value. A null root may be represented by an empty input or a single -1. Extra values after the queue has no parent are rejected rather than silently ignored.

## DFS vs BFS

DFS explores depth first, using recursion or a stack. BFS explores level by level using a queue. Choose the approach according to the information the problem requires.

## Important problem contracts

- Maximum depth counts nodes along the longest root-to-leaf path.
- Tree diameter counts edges along the longest path between any two nodes.
- Path Sum in this module checks root-to-leaf paths only.
- Lowest Common Ancestor assumes both target node references exist in the tree and compares references by identity (`==`), not node values. Duplicate values are safe when the correct node objects are passed.

## Complexity

A traversal that visits every node takes O(n) time. Recursive traversal uses O(h) stack space, where h is tree height; in a skewed tree h can be n. Level-order traversal uses O(w) queue space, where w is maximum width.

| Method | Time | Auxiliary space |
|---|---|---|
| Count nodes / leaves | O(n) | O(h) recursion |
| Maximum depth | O(n) | O(h) recursion |
| Iterative preorder / inorder | O(n) | O(h) stack |
| Iterative postorder (two stacks) | O(n) | O(n) |
| Level order | O(n) | O(w) queue |
| Invert tree | O(n) | O(h) recursion |
| Path sum / LCA | O(n) | O(h) recursion |
| Diameter | O(n) | O(h) recursion |

## Checkpoint

Build a small tree, perform all four basic traversals, calculate its depth and node count, invert it, and solve a root-to-leaf path sum problem. State whether each answer counts nodes or edges.


## LeetCode method-name adapters

| Problem | Judge method | Course method |
|---|---|---|
| #94 Binary Tree Inorder Traversal | `inorderTraversal(Node)` | `traverse(Node)` |
| #102 Binary Tree Level Order Traversal | `levelOrder(Node)` | `levels(Node)` |
| #226 Invert Binary Tree | `invertTree(Node)` | `invert(Node)` |
| #236 Lowest Common Ancestor | `lowestCommonAncestor(Node, Node, Node)` | `lca(Node, Node, Node)` |
| #112 Path Sum | `hasPathSum(Node, int)` | `exists(Node, int)` |
| #104 Maximum Depth | `maxDepth(Node)` | `maxDepth(Node)` |
| #543 Diameter of Binary Tree | `diameterOfBinaryTree(Node)` | `diameter(Node)` |

These aliases align method names and parameter order. The repository's nested `Node` type is not LeetCode's `TreeNode`; a submission still needs a wrapper/type adapter. This is not a claim that the files are ready to paste unchanged into the judge.
