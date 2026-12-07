# Interview Readiness: Debug, Review, Explain

A strong interview solution is more than code that passes the sample. Practise explaining your reasoning, validating assumptions, finding defects and improving a working implementation.

This companion guide is informed by CoderPad's **State of Tech Hiring 2026** report (survey-based industry perspective, not a universal hiring rule): https://coderpad.io/survey-reports/coderpad-state-of-tech-hiring-2026/

The report highlights technical discussion, live coding, debugging, explaining trade-offs and handling edge cases as useful assessment signals. Keep practising algorithm fundamentals; use this guide to broaden how you demonstrate them.

## A repeatable interview workflow

1. **Restate the task.** Identify inputs, outputs, constraints and whether ordering or mutation is allowed.
2. **Ask about assumptions.** Can input be empty, null, unsorted, duplicated, negative or too large? Which cases are guaranteed?
3. **Build a baseline.** Describe a simple correct approach before optimizing. State its time and extra-space costs.
4. **Choose a pattern deliberately.** Explain the pattern's preconditions and the invariant or recurrence that makes it correct.
5. **Trace before coding.** Use a small example, then a boundary case that could break the approach.
6. **Implement in readable steps.** Prefer clear names, focused methods and explicit conditions over clever compression.
7. **Test adversarially.** Include smallest valid input, repeated values, extreme values, no solution, all-solution and overflow cases where relevant.
8. **Review the result.** Check correctness, complexity, API contract, readability and whether the code mutates input unexpectedly.
9. **Discuss trade-offs.** Explain why the optimized approach is appropriate and when another data structure or algorithm might be better.

## Original practice exercises: review and repair

These are original prompts, not copied platform problem statements. Each exercise specifies the defect so students can reason from a reproducible example rather than assume the title proves a bug.

### Exercise A — Off-by-one in a window

A method returns the maximum sum of any contiguous window of exactly k elements. Its loop does this on each iteration:

1. Add the incoming element to the running sum.
2. Compare the running sum with the current maximum.
3. If the running window now contains more than k elements, subtract the outgoing element.

- Define the invariant for a window of exactly k elements.
- Find the first iteration where the sum is evaluated at the wrong size.
- Give a minimal counterexample and repair the update/evaluation order.
- State behavior for k <= 0, k > array.length, and integer overflow.

### Exercise B — Unsafe binary-search midpoint

A binary search computes mid = (low + high) / 2.

- Explain why this can overflow for large nonnegative indices.
- Replace it with a safe midpoint formula.
- Verify loop termination when the target is absent and when the search interval has one element.
- Explain why sorted input is a precondition, not something binary search itself establishes.

### Exercise C — Duplicate enqueue and unstable parent in BFS

A breadth-first search uses this flawed pseudocode:

```text
queue.add(start)
while queue not empty:
    u = queue.remove()
    if visited[u]: continue
    visited[u] = true
    for v in neighbors(u):
        if not visited[v]:
            parent[v] = u
            queue.add(v)
```

Because a vertex is marked visited only when dequeued, two vertices at the same BFS layer can enqueue the same neighbor before its first dequeue. The duplicate queue entries can waste work and overwrite the recorded parent before the first copy is processed.

- Trace the graph S -> A, S -> B, A -> C, B -> C and show when C is enqueued twice.
- Explain how duplicate enqueue and parent overwrite occur in this exact pseudocode.
- Repair by marking discovery/visited when enqueuing, assigning parent once, and enqueueing each vertex at most once.
- State the complexity with adjacency lists and identify the assumptions behind it.

### Exercise D — Comparator overflow

A sorting comparator orders integers using subtraction: compare(a, b) = a - b.

- Show how subtraction can overflow and reverse the expected comparison.
- Use a safe comparison method.
- Explain comparator consistency and why a malformed comparator can break sorting behavior.

## Code-review checklist

- Does it satisfy the stated contract for every valid input?
- Are assumptions documented and checked when they are not guaranteed?
- Are boundary cases and integer-width choices handled intentionally?
- Is the loop invariant, recursion progress or DP state clear?
- Can a beginner follow the control flow without decoding one-line tricks?
- Are helper methods justified, named clearly and independently testable?
- Does complexity describe the actual implementation and data structure?
- Is any input mutation intentional and documented?
- Do tests include expected behavior and regression cases for discovered bugs?

## Practice log template

For each exercise, record: prompt in your own words; constraints; brute-force baseline; chosen pattern and preconditions; invariant/recurrence; implementation; test cases; time and auxiliary space; bug found during review; and one follow-up variation.

## Research caveat

Hiring reports summarize survey responses and trends; individual companies and interviewers differ. Do not treat this guide as a promise of specific interview formats or as a replacement for problem-solving practice.
