# Pattern Recognition Under Interview Constraints

A pattern is a hypothesis about the structure of a problem—not a keyword shortcut. Before choosing one, identify the input guarantees, the required output, and what information must be remembered while processing the input.

## A five-question triage

1. **Is the input ordered or can it be sorted?** Binary search needs a monotonic condition; two pointers often need sorted order or a justified movement rule. Sorting may change original indices or stability requirements.
2. **Is the answer about a contiguous range?** Try a sliding window when validity can be maintained as the window expands/shrinks. Try prefix sums when range sums or signed values make a simple window invalid.
3. **Do earlier states repeat or combine?** Hash maps can store frequencies, first-seen indices, or prefix-state counts. State exactly what the key means and whether insertion happens before or after querying.
4. **Are choices independent, nested, or constrained by dependencies?** Backtracking explores choices and undoes them; DP reuses equivalent subproblems; topological sort orders a directed acyclic dependency graph.
5. **Do you need the best few, the next greater/smaller, connectivity, or shortest paths?** Consider heap/top-K, monotonic stack, DSU, BFS for unweighted edges, Dijkstra for nonnegative weights, or 0–1 BFS for weights in {0,1}.

## Signal-to-pattern map

| Problem signal | Candidate pattern | Required check |
|---|---|---|
| Sorted data, monotonic yes/no answer | Binary search | Prove the predicate changes at most once |
| Pair/triplet in sorted array | Two pointers | Prove which pointer movement cannot discard a solution |
| Longest/shortest valid contiguous segment | Sliding window | Can invalidity be repaired by moving one boundary? |
| Count subarrays with target sum, values may be negative | Prefix sum + frequency map | Query prior prefixes before recording current prefix |
| Next greater/smaller element | Monotonic stack | Define strict vs non-strict comparison and what is stored |
| Top k / repeatedly extract min or max | Heap | Decide whether a size-k heap or full heap is appropriate |
| Unweighted shortest path | BFS | Mark visited when enqueued to avoid duplicate queue entries |
| Directed prerequisites | Topological sort | Duplicate edges must not inflate indegree unless counted consistently |
| Dynamic connectivity under unions | DSU | Is there any operation that splits a component? DSU cannot support arbitrary deletions |
| Overlapping subproblems with a finite state | Dynamic programming | State must contain all information needed for future decisions |
| Enumerate valid arrangements/subsets | Backtracking | Define choose–explore–undo and prune only when safe |
| Weighted interval selection | DP or greedy candidate | Prove greedy exchange property; otherwise derive recurrence |

## Common false friends

- **Positive numbers do not automatically make every window problem easy:** the window condition must be monotone under expansion/shrinking.
- **A sorted array does not always imply binary search:** if the task asks for all pairs or counts, a linear scan or two pointers may be better.
- **Greedy is not “pick the locally largest”:** give a proof (exchange argument, cut property, or invariant) or compare against DP.
- **BFS is not weighted shortest path in general:** use BFS for equal edge costs; Dijkstra for nonnegative arbitrary weights; 0–1 BFS for binary weights.
- **DP is not just recursion plus a cache:** define state, transition, base cases, evaluation order, and why states cover the answer.
- **A hash map changes complexity assumptions:** discuss expected/average behavior and memory; don't call it guaranteed worst-case O(1).

## Interview explanation template

For a fresh problem, speak through these steps:

1. Restate input, output, constraints, and ambiguous cases; ask clarifying questions.
2. Give a correct brute-force baseline and its cost.
3. Name the pattern only after stating its preconditions.
4. Define the invariant/state in one sentence.
5. Walk through a small example and one adversarial edge case.
6. Explain why each update preserves correctness; then code.
7. Test empty/singleton inputs, duplicates, boundaries, overflow, and the largest constraint as relevant.
8. State time complexity and auxiliary space separately; mention sorting, recursion stack, and output storage where applicable.

## Practice drill

For each problem in the [interview practice index](../INTERVIEW-PROBLEMS.md), write down before coding:

- signal and candidate pattern;
- pattern precondition;
- brute-force baseline;
- invariant/state;
- one tempting but invalid approach;
- edge cases;
- time and auxiliary-space complexity;
- one follow-up that changes a constraint.

**Readiness test:** Can you solve a new variation without memorizing its original solution, explain why your pattern applies, and identify a constraint change that would invalidate it?
