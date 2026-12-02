# Stacks — LIFO and Monotonic Patterns

## Prerequisites
Arrays, linked lists, loops and complexity.

## 1. Stack abstraction

A stack is **Last In, First Out (LIFO)**:

- push adds an item to the top.
- pop removes the top item.
- peek reads the top item without removing it.

In modern Java, prefer a Deque such as ArrayDeque for general stack use.

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.peek(); // 20
int removed = stack.pop(); // 20
```

Check `isEmpty()` before popping when emptiness is possible. `ArrayDeque.pop()` throws when empty; `peek()` returns null when empty. ArrayDeque does not allow null elements.

## 2. Fundamental operations

A stack can be implemented with an array or linked nodes. An array implementation needs a top index and capacity checks; a linked implementation changes the head reference. Both can support O(1) push/pop when implemented correctly.

[Part A — Fundamentals](01-Part-A-Fundamentals/README.md) covers operations, balanced parentheses, expression handling and stack patterns.

## 3. Worked trace: balanced brackets

For the input `([{}])`:

| Character | Action | Stack after action |
|---|---|---|
| ( | Push | ( |
| [ | Push | (, [ |
| { | Push | (, [, { |
| } | Matches and pops { | (, [ |
| ] | Matches and pops [ | ( |
| ) | Matches and pops ( | empty |

The string is balanced because every closing bracket matches the most recent unmatched opening bracket and the stack is empty at the end. A closing bracket with an empty stack or a different top means the input is invalid.

**Invariant:** the stack contains exactly the opening brackets that have been seen but not yet matched, in their original order.

## 4. Monotonic stack

A monotonic stack keeps candidate values or indices in increasing or decreasing order. It is useful for next-greater/next-smaller boundaries, stock span and histogram problems.

For next greater element in [2, 1, 2, 4, 3], keep indices whose values are waiting for a greater value:

- 2 waits.
- 1 waits below 2.
- The next 2 resolves 1; keep the earlier equal 2 because the comparison is strictly greater.
- 4 resolves both remaining 2 values.
- 3 waits; no later value resolves it.

The next-greater results are [4, 2, 4, -1, -1].

[Part B — Monotonic Stack](02-Part-B-Monotonic-Stack/README.md) contains the corresponding implementations. Decide explicitly whether equal values should remain or be popped; changing < to <= changes the boundary definition.

## Complexity

| Operation/pattern | Time | Auxiliary space |
|---|---:|---:|
| Push, pop, peek | O(1) typical | O(n) storage for n items |
| Balanced parentheses | O(n) | O(n) |
| Next greater element | O(n) amortized | O(n) |
| Largest rectangle in histogram | O(n) amortized | O(n) |

A monotonic-stack loop may contain a while loop, but each index is pushed once and popped at most once. That is why the total work is O(n), not O(n²).

## Common mistakes

- Popping from an empty stack.
- Checking only the current bracket instead of the most recent unmatched opening bracket.
- Forgetting to require an empty stack at the end.
- Using the wrong increasing/decreasing invariant.
- Popping equal values when the problem requires a strictly greater/smaller boundary.

## Practice ladder

1. Implement a stack with an array.
2. Validate (), [] and {}.
3. Evaluate a postfix expression.
4. Find the next greater element to the right.
5. Solve stock span.
6. Solve largest rectangle in a histogram.

## Checkpoint

Explain LIFO, trace a bracket example, state the monotonic-stack invariant, and justify why each element is pushed and popped at most once.
