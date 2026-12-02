# Backtracking

Backtracking explores a decision tree by **choosing, exploring, and undoing** choices. It is useful when a problem asks for all valid combinations, arrangements, or paths.

## Implemented examples
- [Generate Parentheses](01-Backtracking-Fundamentals/GenerateParentheses.java)
- [N-Queens](01-Backtracking-Fundamentals/NQueens.java)
- [Permutations](02-Backtracking-Problem-Patterns/Permutations.java)
- [Subset Sum](02-Backtracking-Problem-Patterns/SubsetSum.java)

## Topic roadmap
Subsets; subsequences; permutations; combinations; combination sum; palindrome partitioning; rat in a maze; Sudoku; N-Queens; word search.

## Core template
1. Choose a valid option.
2. Recurse to explore.
3. Undo the choice so the next branch starts cleanly.
4. Prune only when a branch cannot lead to a valid answer.

## Worked trace: subset sum
For values `[2, 3, 5]` and target `5`, each position has two choices: skip it or include it.

- Skip 2, skip 3, include 5 → remaining sum becomes 0, so save `[5]`.
- Include 2, include 3 → remaining sum becomes 0, so save `[2, 3]`.
- Other branches either finish with a nonzero remaining sum or explore another combination.

The code stores the current path and removes an included value before returning, so sibling branches reuse the path safely. Duplicate values at different positions can produce duplicate result lists; this version treats positions as separate choices.

## Complexity checkpoints

| Example | Time (worst case) | Output space | Working space |
|---|---|---|---|
| Generate Parentheses | O(Catalan(n) × n) | O(Catalan(n) × n) | O(n) recursion |
| N-Queens | O(n! × n) upper bound for this safety scan | O(number of solutions × n²) | O(n²) board plus O(n) recursion |
| Permutations | O(n × n!) | O(n × n!) | O(n) |
| Subset Sum | O(n × 2^n) | O(n × 2^n) | O(n) recursion/path |

When an algorithm returns every solution, output size is part of the cost. A problem may be correct but still become impractical as n grows.

## Practice
Subsets; combination sum; word search; palindrome partitioning; N-Queens; Sudoku solver.

Self-check: explain and trace the state, justify pruning, test boundary cases, and analyze complexity.
