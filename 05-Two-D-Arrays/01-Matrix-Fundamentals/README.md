# Matrix Fundamentals

## Implemented Java solutions
- [Transpose](TransposeMatrix.java) — rectangular matrix transpose.
- [Spiral Matrix](SpiralMatrix.java) — boundary-based traversal.
- [Rotate Image](RotateMatrix90.java) — in-place 90-degree clockwise rotation of a square matrix.
- [Search Matrix](SearchMatrix.java) — binary search when the matrix is globally sorted row-wise.
- [Staircase Search](SearchRowColumnSortedMatrix.java) — search when every row and column is sorted.
- [Set Matrix Zeroes](SetMatrixZeroes.java) — in-place marker technique.

## Suggested next practice
- [ ] Row and column sums
- [ ] Main and secondary diagonal sums
- [ ] Reshape / Toeplitz matrix
- [ ] Diagonal traversal
- [ ] Maximum sum rectangle

## Complexity checkpoints
- Transpose: O(rows × columns) time and O(rows × columns) extra space.
- Spiral traversal: O(rows × columns) time.
- Clockwise rotation: O(n²) time and O(1) extra space.
- Globally sorted matrix search: O(log(rows × columns)) time.
- Staircase search in a row-and-column sorted matrix: O(rows + columns) time and O(1) auxiliary space.
- Set Matrix Zeroes: O(rows × columns) time and O(1) auxiliary space.
