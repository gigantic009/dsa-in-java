# Advanced Binary Tree Problems

## Implemented
- [x] Invert a binary tree — [InvertBinaryTree.java](InvertBinaryTree.java) (LeetCode 226)
- [x] Diameter of a binary tree — [TreeDiameter.java](TreeDiameter.java) (LeetCode 543)
- [x] Root-to-leaf path sum — [PathSum.java](PathSum.java) (LeetCode 112)
- [x] Lowest common ancestor — [LowestCommonAncestor.java](LowestCommonAncestor.java) (LeetCode 236; assumes both targets exist)

## Worked trace: root-to-leaf path sum

For a path \`5 -> 4 -> 11 -> 2\`, the running sum is 5, then 9, then 20, then 22. A target of 22 matches because node 2 is a leaf. Reaching 22 at an internal node would not be enough: the method checks the sum only when both child references are null.

The implementation widens the target to \`long\` before subtracting node values. This avoids overflow when a path contains values near the \`int\` limits.

## Worked trace: lowest common ancestor

For a tree rooted at 6, with children 2 and 8, and node 2 having children 0 and 4:
- Targets 0 and 4 are found in different child branches of node 2, so node 2 is their lowest common ancestor.
- Targets 0 and 8 are found on opposite sides of the root, so node 6 is their lowest common ancestor.
- If both target references are the same node, that node is returned.

**Important:** the implementation compares node references with \`==\`, not their integer values. This is deliberate: two different nodes may contain the same value. Pass the actual target node objects. Both references must belong to the tree; behavior when a target is absent is outside this method's contract.

## Edge-case checklist
- Empty tree and one-node tree
- A skewed tree (recursion depth becomes O(n))
- Duplicate node values with distinct node references
- Negative values and \`Integer.MIN_VALUE\` / \`Integer.MAX_VALUE\` in path sums
- A target sum reached at an internal node but not at a leaf
- Same LCA target reference passed twice
- Inverting a tree twice should restore its original shape

## Future practice (not implemented here)
- [ ] Maximum width
- [ ] Nodes at distance K
- [ ] Maximum path sum
- [ ] Serialize/deserialize
- [ ] Reconstruct from traversal sequences

## Complexity
These implementations are linear-time tree traversals, O(n). Recursive auxiliary space is O(h), where h is tree height. In a skewed tree, h can be n.
