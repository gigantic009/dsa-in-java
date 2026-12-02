# Bitwise Fundamentals

Bitwise operators work on individual bits in Java's fixed-width integer representation. An `int` has 32 bits and a `long` has 64 bits; both use two's complement.

## Operators

| Operator | Meaning |
|---|---|
| `&` | AND: 1 only when both bits are 1 |
| `|` | OR: 1 when either bit is 1 |
| `^` | XOR: 1 when the bits differ |
| `~` | NOT: flips every bit |
| `<<` | Left shift; fills low bits with zero |
| `>>` | Signed right shift; preserves the sign |
| `>>>` | Unsigned right shift; fills high bits with zero |

## Bit positions and masks

Bit positions start at zero from the right. For an int, valid positions are 0 through 31. The sign bit at position 31 is still a valid bit.

```java
int mask = 1 << bit;       // int positions 0..31
long longMask = 1L << bit; // long positions 0..63
```

Java uses only the low five bits of an int shift count and the low six bits of a long shift count. An int shift by 32 therefore behaves like a shift by 0. Validate positions before shifting.

## Common operations

- Check: `(number & mask) != 0`
- Set: `number | mask`
- Clear: `number & ~mask`
- Toggle: `number ^ mask`

## XOR identities

- `x ^ x = 0`
- `x ^ 0 = x`
- XOR is associative and commutative.

These identities explain why XOR can find one unpaired value when every other value appears exactly twice.

## Worked trace: selecting bit 2

For `number = 10` (`1010`), the mask `1 << 2` is `0100`.

- Check: `1010 & 0100 = 0000`; bit 2 is unset.
- Set: `1010 | 0100 = 1110` (14).
- Clear: `1110 & ~0100 = 1010` (10).
- Toggle: `1010 ^ 0100 = 1110` (14).

## Negative numbers and shifts

Negative ints use two's-complement representation. `>>` copies the sign bit, while `>>>` fills with zero. For example, `-1 >> 1` remains -1, while `-1 >>> 1` becomes a large positive int.

The reusable methods in this folder validate positions 0 through 31. This avoids accidental shift-count wraparound for invalid input.

## Practice

- Check, set, clear and toggle a bit.
- Predict the result before running each expression.
- Compare signed and unsigned right shift on positive and negative values.
- Explain why `1 << 31` is negative as an int but still selects bit 31.
