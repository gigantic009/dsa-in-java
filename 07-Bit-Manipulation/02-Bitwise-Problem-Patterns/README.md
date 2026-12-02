# Bitwise Problem Patterns

This folder applies bitwise operations to common problems. Read the [fundamentals guide](../01-Bitwise-Fundamentals/README.md) first.

## Patterns and assumptions

### Count set bits — Brian Kernighan

Each iteration applies `number &= number - 1`, removing the rightmost set bit. The loop runs once per set bit.

- Time: O(k), where k is the number of set bits.
- Extra space: O(1).
- For a negative int, count bits in its 32-bit two's-complement representation.

### Power of two

A positive power of two has one set bit. Removing its rightmost set bit therefore produces zero.

- Time: O(1).
- Extra space: O(1).
- The positive-number check is required because zero also satisfies the bit expression.

### Single Number

XOR all values. Each value that occurs twice cancels to zero, leaving the value that occurs once.

- Time: O(n).
- Extra space: O(1).
- Assumption: exactly one value occurs once and every other value occurs exactly twice.

### Generate subsets with bitmasks

For n input positions, enumerate masks from 0 to `(1 << n) - 1`. Bit i indicates whether input position i belongs in the subset.

For input [4, 7, 9], the masks are:

| Mask | Selected positions | Subset |
|---|---|---|
| 000 | none | [] |
| 001 | 0 | [4] |
| 010 | 1 | [7] |
| 011 | 0, 1 | [4, 7] |
| 100 | 2 | [9] |
| 101 | 0, 2 | [4, 9] |
| 110 | 1, 2 | [7, 9] |
| 111 | 0, 1, 2 | [4, 7, 9] |

The empty input has one subset: the empty subset. Equal values at different positions are treated as different choices, so duplicate-looking result lists can occur.

- Time: O(n × 2^n).
- Output space: O(n × 2^n), because all subsets are stored.
- The implementation intentionally caps input at **16 elements**. This is the same limit enforced by its method and console driver.

## Practice

1. Check, set, clear and toggle bit i.
2. Count set bits for zero, positive values and negative values.
3. Check powers of two including zero and negative inputs.
4. Find the unpaired value when all others occur twice.
5. Generate subsets for n = 0, 1, 2 and 3; explain why the count doubles when one element is added.

## Checkpoint

State the invariant for each pattern, identify its input assumptions, trace one example by hand, and justify its time and space complexity.
