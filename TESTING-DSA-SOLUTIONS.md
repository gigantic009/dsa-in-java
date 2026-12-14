# Testing DSA Solutions: A Student's Correctness Playbook

A solution that passes a few examples may still be wrong. This guide gives a repeatable way to test Java implementations before submitting them or presenting them in an interview.

## 1. Turn the prompt into a contract

Write down:
- **Input domain:** sizes, value ranges, ordering, duplicates, nullability and whether input may be empty.
- **Output contract:** exact result, any valid result, stable ordering, or mutation requirements.
- **Constraints:** maximum input size and whether values can overflow int.
- **Forbidden assumptions:** for example, positive numbers only, unique values, or connected graphs—unless the prompt guarantees them.

When a judge supplies a method signature, preserve it exactly. Keep a separate main or demo driver out of the judge-facing method unless the exercise explicitly asks for a console program.

## 2. Build an edge-case matrix before coding

Choose cases that target different failure modes rather than generating many near-identical examples.

| Case | Typical examples | Bugs it exposes |
|---|---|---|
| Minimum size | empty input, one item (when allowed) | invalid indexing, missing base case |
| Extremes | minimum/maximum permitted values | overflow, incorrect sentinels |
| Repetition | all equal, duplicate boundary values | uniqueness assumptions, skipped counts |
| Order | sorted, reverse-sorted, alternating | hidden ordering assumptions |
| Boundary answer | answer at first/last index, zero, or full range | off-by-one, incorrect binary-search bounds |
| No solution | disconnected graph, impossible target | accidental default answer, infinite loop |
| Many valid answers | ties, multiple paths or permutations | overly strict comparison |
| Structure shape | chain, star, balanced tree; sparse/dense graph | recursion depth, traversal assumptions |

Only test cases permitted by the problem's contract. If empty input is disallowed, test the smallest valid size and document that precondition.

## 3. Use a slow oracle for small inputs

For many optimization problems, write a simple, obviously correct brute-force implementation for tiny inputs. It may be too slow for production constraints—that is fine. Compare the optimized algorithm with the oracle on many small cases.

Examples:
- Two-sum: enumerate every pair.
- Maximum subarray: enumerate every start/end pair.
- Shortest path on a tiny unweighted graph: use a simple BFS implementation independent of the optimized variant.
- Interval scheduling: enumerate subsets and reject overlapping selections.
- Sliding-window maximum: scan each window directly instead of using a deque.

The oracle must be meaningfully independent. Copying the optimized algorithm into a second method can reproduce the same defect.

## 4. Differential testing with a fixed seed

A deterministic random seed makes failures reproducible. Keep generated sizes small enough for the oracle, and print the seed and input on mismatch.

Illustrative Java pattern (adapt the oracle and generator to the problem):

```java
Random random = new Random(20261214L);

for (int trial = 0; trial < 5_000; trial++) {
    int n = random.nextInt(9); // small enough for brute force
    int[] input = new int[n];

    for (int i = 0; i < n; i++) {
        input[i] = random.nextInt(11) - 5; // duplicates and negatives
    }

    int expected = bruteForce(input);
    int actual = optimized(input);

    if (expected != actual) {
        System.out.println("Mismatch at trial " + trial);
        System.out.println("Input: " + Arrays.toString(input));
        throw new AssertionError("expected=" + expected + ", actual=" + actual);
    }
}
```

This is a template, not a universal test: bruteForce and optimized must match the problem's contract, and the random input generator must respect its constraints.

## 5. Check invariants—not just final answers

During a dry run, state what must remain true after each loop or operation:
- **Binary search:** the answer remains inside the candidate interval, or the discarded region is proven impossible.
- **Sliding window:** the maintained window satisfies the required condition; frequency counts correspond exactly to its contents.
- **Monotonic stack/deque:** stored candidates are ordered by the chosen key and every removed candidate is permanently dominated or expired.
- **BFS:** a node is marked at the correct discovery point so it is not redundantly enqueued; distance layers represent shortest unweighted paths.
- **Union-Find:** each parent chain reaches a representative; union connects representatives, not arbitrary stale roots.
- **DP:** each state has a precise meaning; transitions cover every valid predecessor and no invalid one.

If you cannot explain why an item is removed, a state is marked visited, or a range is discarded, the proof is not finished.

## 6. Java-specific traps to inspect

- Prefer mid = left + (right - left) / 2 when bounds may approach integer limits.
- Use Integer.compare(a, b) or Long.compare(a, b) in comparators; subtracting values can overflow and violate comparator ordering.
- Promote before arithmetic when necessary: (long) a * b, not (long) (a * b).
- Choose long only after checking the required range; it too can overflow.
- Do not use a magic number as infinity unless every valid answer is proven smaller. Guard additions to sentinels.
- Avoid modifying an input array unless mutation is allowed; test a clone if preserving input is part of the contract.
- For graph/tree recursion, consider maximum depth and whether an iterative stack is safer.
- Test duplicate keys, nulls and empty collections only when the API/problem permits them.

## 7. A small interview-ready test report

For each solution, record:
1. Contract and preconditions.
2. Core invariant or correctness argument.
3. Complexity, including auxiliary space.
4. Edge cases tested.
5. Oracle/differential tests used (if any), seed and number of trials.
6. Whether tests were **authored**, **executed**, and **passed**—these are three different claims.
7. Remaining limitations, such as untested maximum constraints or recursion depth.

Do not claim exhaustive correctness from a finite test suite. Tests provide evidence; a proof explains why the algorithm works.

## Further reading

- [LeetCode interview practice and problem pages](https://leetcode.com/problemset/)
- [DSA Tracker — pattern-oriented practice set](https://dsatracker.tech/patterns)
- [Masai — DSA interview patterns and study plan](https://www.masaischool.com/resources/dsa-interview-questions) (independent study guidance; not an official employer question bank)
- [Java SE documentation](https://docs.oracle.com/en/java/)

This guide is original learning material. Linked sites retain ownership of their problem statements and other content; use their pages for official constraints and requirements.
