# Recursion — Build the Mental Model First

## Prerequisites
Methods, parameters, return values, loops and basic problem decomposition.

## 1. What is recursion?
A method solves a problem by calling itself on a smaller instance. Every correct recursive method must have a termination condition and progress toward it.

## 2. The two parts
- **Base case:** the smallest instance whose answer is directly known.
- **Recursive case:** reduces the problem and combines/returns the smaller answer.

## 3. Call stack
Each invocation has its own parameters and local variables. Calls wait for the child call to return. Draw the call stack and return sequence rather than treating recursion as magic.

## Fundamentals
See the [fundamentals roadmap](01-Part-A-Fundamentals/README.md) and the corresponding runnable examples for number recursion, Fibonacci, string reversal and palindrome, array recursion, search and fast power.

## Patterns
See [pattern lessons](02-Part-B-Patterns/README.md) for binary strings, position-based subsets and permutations. The binary-string generator returns a list of strings; the subset/permutation generators return lists and preserve positional choices. The README's remaining listed challenges (subsequences, duplicate-aware subsets, combination sum, keypad combinations, palindrome partitioning, maze paths, N-Queens, Sudoku and word search) are aspirational practice prompts unless linked to implemented code.

## Recursion vs backtracking
Backtracking explores choices, then restores state so another choice can be tried. This often follows a choose → recurse → undo structure. Avoid mutation unless state restoration is clear.

## Complexity
Count calls, output construction and depth separately. A single chain of n calls may have O(n) stack space; branching recursion may have much more time. State assumptions and recurrence.

| Implementation | Time | Working stack | Important contract |
|---|---|---|---|
| Factorial / recursive sum | O(n) | O(n) | Factorial accepts 0..20; deep sum can exhaust the stack |
| Fast power | O(log n) | O(log n) | Non-negative exponent; throws if the exact result does not fit in `long` |
| Binary strings without consecutive 1s | O(n * F(n + 2)) including output | O(n) | Returns F(n + 2) strings; n = 0 returns one empty string |
| Position-based subsets | O(n * 2^n) including copies | O(n) | Equal values at different positions can produce duplicate value lists |
| Position-based permutations | O(n * n!) including copies | O(n) | Duplicate input values are not deduplicated; input is restored |

The current `RecursiveStringReverse` example uses `substring` and string concatenation, so it takes O(n²) time and allocates O(n²) characters across the intermediate strings; its call-stack depth is O(n). A two-pointer helper over a character array can reduce the work to O(n) time, but still uses O(n) recursion depth.

## Practical limits
- Naive Fibonacci is exponential; this example accepts only `0..40` and rejects larger inputs. The memoized dynamic-programming example returns `int` and supports `0..46`. For larger results, use a wider type such as `long` (through F(92)) or `BigInteger`, and update the memo table type accordingly.
- Linear-depth examples such as recursive sum, printing, sorted-array checking, palindrome checking and string reversal can exhaust the Java stack on very large inputs.
- Binary-string, subset, permutation and N-Queens generators have rapidly growing output or search spaces. Test small cases before increasing the input size.

## Common mistakes
- Missing or unreachable base case
- Recursive input does not get smaller
- Incorrect return combination
- Mutable state not restored
- Counting stack space incorrectly
- Using recursion where depth may overflow the stack

## Checkpoint
Trace five recursive methods by hand, write five from scratch, explain stack space and solve pattern problems.