# Advanced Pattern Practice: Choosing the Right State

This is an original practice guide, not a collection of copied interview prompts. Use it after learning the core patterns. The goal is to explain *why* a data structure or state representation fits the constraints—not to memorize a template.

## 1. Monotonic deque: sliding-window maximum

**Exercise:** Given an integer array and window width `k`, return the maximum for every contiguous window of width `k`.

- Clarify: Is `1 <= k <= n` guaranteed? What should invalid input do?
- Baseline: scan each window independently, `O(nk)` time.
- Improve: keep candidate indices in a deque. Remove indices outside the current window from the front; remove dominated values from the back; append the current index.
- Invariant: indices increase from front to back, values decrease, and every retained index is still eligible.
- Complexity: `O(n)` time because each index enters and leaves at most once; `O(k)` auxiliary space.
- Tests: `k=1`, `k=n`, duplicates, strictly increasing/decreasing values, negative values.

**Follow-up:** Return the minimum as well, or report the earliest index on ties. State how the invariant changes.

## 2. Sweep line: maximum overlap

**Exercise:** Given half-open intervals `[start, end)`, find the maximum number active at any time.

- Baseline: check every candidate time against every interval.
- Improve: sort endpoint events and accumulate active intervals.
- Important contract: for half-open intervals, process end events before start events at the same coordinate (or combine deltas consistently). Closed intervals require a different tie rule.
- Complexity: `O(n log n)` time and `O(n)` event storage.
- Tests: touching intervals, equal endpoints, zero-length intervals (define whether allowed), nested intervals, empty input.

**Follow-up:** Return the earliest time the maximum occurs. Explain how event ordering and tie handling affect the answer.

## 3. Bitmask DP: visit a subset of destinations

**Exercise:** For a small set of `n` destinations, compute the minimum cost to start at a fixed source, visit every destination once, and finish at a specified endpoint.

- State idea: `dp[mask][last]` is the minimum cost to reach `last` after visiting exactly the set represented by `mask`.
- Transition: extend a state by an unvisited destination; only update a state when the new cost improves it.
- Preconditions: `n` must be small enough for `2^n` states; define unreachable edges and overflow behavior.
- Complexity: typically `O(n^2 2^n)` time and `O(n 2^n)` space.
- Tests: one destination, asymmetric costs, unreachable finish, equal-cost routes, maximum supported `n`.

**Follow-up:** Reconstruct the route, not just the cost. Identify what predecessor information must be stored.

## 4. Heap plus frontier: merge sorted streams

**Exercise:** Merge `k` sorted sequences without flattening all values first.

- Keep one current item per nonempty sequence in a min-heap.
- Pop the smallest, emit it, then insert the next item from that same sequence.
- Complexity for `N` total items: `O(N log k)` time and `O(k)` heap space.
- Tests: empty sequences, `k=1`, duplicate values, very uneven sequence lengths.

**Follow-up:** If sequences arrive online, explain what changes and what guarantees can no longer be made.

## Pattern selection checklist

Before coding, write down:
1. The exact input contract and size bounds.
2. The brute-force solution and its bottleneck.
3. The state/candidates retained by the optimized method.
4. The invariant that makes discarded candidates safe to discard.
5. The tie, duplicate, empty and overflow rules.
6. A small counterexample that would break a tempting but invalid approach.

## Further reading

- TechScreen, *Coding Interview Patterns Cheat Sheet (2026)*: https://techscreen.app/articles/coding-interview-patterns-cheat-sheet-2026 (signal-to-pattern reference; third-party guide, not an authoritative interview question bank).
- Thita AI, *Top 50 Coding Interview Questions in 2026 with Patterns*: https://thita.ai/blog/interview/top-50-most-asked-coding-interview-questions-in-2026-with-patterns (broad pattern coverage; treat frequency claims cautiously).
- Repository [Core Patterns practice list](01-Core-Patterns/README.md) and [Interview Readiness guide](02-Interview-Readiness-and-Code-Review.md).

No company-specific prompt or proprietary solution is reproduced here.