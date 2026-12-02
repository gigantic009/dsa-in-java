# Recursion Fundamentals

Recursion solves a problem by calling the same method on a smaller instance. Every recursive design needs a stopping condition and progress toward that condition.

## The three questions
1. **Base case:** when is the answer already known?
2. **Progress:** how does each call make the problem smaller?
3. **Combine:** how do smaller answers or actions produce the current result?

## Learn in order
1. Call stack and base case
2. [Print numbers in both directions](./PrintNumbersRecursion.java)
3. [Sum](./SumNaturalNumbers.java) and [factorial](./FactorialRecursion.java)
4. [Fibonacci](./FibonacciRecursion.java) — naïve recursion and repeated work (limited to n ≤ 40 for a practical demonstration)
5. [Reverse a string](./RecursiveStringReverse.java) and [recursive palindrome](./RecursivePalindrome.java)
6. [First occurrence](./FirstOccurrence.java) and [check sorted array](./ArraySortedRecursion.java)
7. [Recursive binary search](./RecursiveBinarySearch.java)
8. [Fast power](./FastPower.java) — logarithmic recursion

Naïve Fibonacci is capped at 40 because its call count grows exponentially. For n = 41..46, use the [memoized Fibonacci example](../../20-Dynamic-Programming/01-Part-1-Fundamentals/FibonacciMemo.java), which runs in O(n) time and returns `int`. It rejects n > 46 because F(47) exceeds the `int` range. To support larger results, change the memo table and return type to `long` (through F(92)) or use `BigInteger`.

## Call stack
Each call keeps its local state until its child returns. Calls unwind in reverse order. Deep recursion can exhaust the stack.

## Practice ladder
- Easy: factorial, sum, first occurrence, sorted check, palindrome.
- Medium: Fibonacci, fast power, binary search, tiling, subsets.
- Challenge: multi-branch recursion and memoization.

## Mistakes
- Missing base case or no progress toward it
- Incorrectly combining returned values
- Forgetting to restore mutable state
- Ignoring stack depth or repeated work

## Complexity
- Sum/factorial: O(n) time and O(n) stack
- Naive Fibonacci: exponential time, O(n) stack
- Recursive string reverse: O(n²) time and O(n) stack in the current substring/concatenation implementation; repeated string copies also allocate O(n²) total characters.
- Recursive palindrome and sorted-array check: O(n) time and O(n) stack
- Recursive binary search: O(log n) time and stack
- Fast power: O(log n) calls and O(log n) stack; `Math.multiplyExact` throws when the exact result does not fit in `long`.

Recursive sum and factorial use O(n) stack; large n can exhaust the stack even when the mathematical result fits in `long`. Test empty, singleton, boundaries, typical inputs, and invalid input.