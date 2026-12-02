# Recursion Patterns
## Easy
- [x] Binary strings without consecutive 1s — `BinaryStrings.generate(int)`
- [ ] Subsequences
## Medium
- [x] Position-based subsets — `SubsetGeneration.generate(int[])` (equal values at different positions can produce duplicate value lists)
- [ ] Duplicate-aware subsets (unique value lists)
- [x] Position-based permutations — `PermutationsRecursion.generate(int[])` (duplicate values can produce duplicate permutations)
- [ ] Combination sum
- [ ] Phone keypad combinations
- [ ] Palindrome partitioning
- [ ] Rat in a maze
## Hard
- [ ] N-Queens
- [ ] Sudoku solver
- [ ] Word search

## Pattern complexity
- Binary strings without consecutive ones: F(n + 2) outputs; O(n * F(n + 2)) time/output storage and O(n) working stack. The generator returns a list and uses a backtracked StringBuilder.
- Position-based subsets: O(n * 2^n) time/output storage and O(n) working stack. Equal values at different indices may create equal value lists.
- Position-based permutations: O(n * n!) time/output storage and O(n) stack. The input array is restored after generation; duplicate values are not deduplicated.

The subset and permutation methods reject a null input array. The binary-string method rejects a negative length; length zero produces one empty string.
