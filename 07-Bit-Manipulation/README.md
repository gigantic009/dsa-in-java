# Bit Manipulation in Java

Bit manipulation works directly with the binary representation of integers. It is useful for compact flags, masks, parity, counting bits, and problems where XOR or subset selection reveals a simpler approach.

## Learning path

1. Understand fixed-width integer representation and the bitwise operators.
2. Practise checking, setting, clearing and toggling one bit.
3. Learn XOR identities and Brian Kernighan's set-bit count.
4. Apply masks to power-of-two checks, single-number problems and subset generation.

## Java integer representation

- A Java `int` has 32 bits; a `long` has 64 bits.
- Both are signed, fixed-width two's-complement integers. Bit 31 of an `int` is the sign bit; it is still a usable bit position.
- Bit positions are zero-based from the right. Position 0 is the least significant (rightmost) bit.
- For a negative number, bit operations act on its two's-complement representation. `Integer.bitCount(-1)` is 32 because all 32 bits are set.

## Operators

| Operator | Name | Meaning |
|---|---|---|
| `&` | AND | Result bit is 1 only when both input bits are 1 |
| `|` | OR | Result bit is 1 when at least one input bit is 1 |
| `^` | XOR | Result bit is 1 when the input bits differ |
| `~` | NOT | Flips every bit |
| `<<` | Left shift | Shifts left and fills low bits with zero |
| `>>` | Signed right shift | Copies the sign bit into new high positions |
| `>>>` | Unsigned right shift | Fills new high positions with zero |

Use parentheses around bitwise expressions when mixed with comparisons or arithmetic so the intended order is obvious.

## Bit masks

A mask has a 1 at the bit position being selected and 0 elsewhere.

For an `int`, `1 << bit` selects bit positions 0 through 31. For a `long`, use `1L << bit` for positions 0 through 63.

| Operation | Expression | Effect |
|---|---|---|
| Check | `(number & mask) != 0` | Tests whether the selected bit is 1 |
| Set | `number | mask` | Makes the selected bit 1 |
| Clear | `number & ~mask` | Makes the selected bit 0 |
| Toggle | `number ^ mask` | Changes 0 to 1 or 1 to 0 |

Java masks shift distances: only the low 5 bits of an `int` shift count and the low 6 bits of a `long` shift count are used. For example, shifting an `int` by 32 behaves like shifting by 0. Validate bit positions instead of relying on this wraparound. The four reusable bit-operation methods in this module accept only positions 0 through 31.

## Worked trace: select bit 2

Take `number = 10`, whose low four bits are `1010`. The mask is `1 << 2 = 0100`.

- Check: `1010 & 0100 = 0000`; bit 2 is not set.
- Set: `1010 | 0100 = 1110`, which is 14.
- Clear: starting with 14 (`1110`), clearing bit 2 gives `1010`, which is 10.
- Toggle: `1010 ^ 0100 = 1110`; only bit 2 changes.

## Useful patterns

### XOR cancels pairs

XOR is associative and commutative, with these identities:

- `x ^ x = 0`
- `x ^ 0 = x`

Therefore, XOR-ing an array where one value occurs once and every other value occurs twice leaves the single value. This assumes exactly that frequency pattern; it does not solve the general “one value occurs once, others occur k times” problem.

### Brian Kernighan's set-bit count

The expression `number & (number - 1)` removes the rightmost set bit. Repeating it until the number becomes zero takes one iteration per set bit. For a 32-bit negative integer, it counts the set bits in its 32-bit two's-complement representation.

### Power of two

A positive power of two has exactly one set bit. Thus `number > 0 && (number & (number - 1)) == 0` is true exactly for positive powers of two. The positivity check is essential because zero also satisfies the bit expression.

### Subsets with bitmasks

For n input positions, masks from 0 through `(1 << n) - 1` represent all `2^n` subsets. Bit i decides whether input position i is included. The implementation caps n at 16 because it stores every subset.

## Complexity and limits

| Example | Time | Extra/output space | Assumption |
|---|---|---|---|
| Check/set/clear/toggle one bit | O(1) | O(1) | Valid int bit position |
| Power of two | O(1) | O(1) | Positive input is required |
| Count set bits | O(k), k = number of set bits | O(1) | Counts the fixed-width int representation |
| Single Number | O(n) | O(1) | One value occurs once; all others occur twice |
| Generate all subsets | O(n × 2^n) | O(n × 2^n) output | n is at most 16 |

## Practice ladder

1. Convert small positive integers to binary by hand.
2. Check, set, clear and toggle bit positions 0, 1 and 31.
3. Explain the difference between `>>` and `>>>`` using a negative integer.
4. Count set bits for 0, 1, powers of two, -1 and Integer.MIN_VALUE.
5. Test the power-of-two method with zero, negative values and Integer.MIN_VALUE.
6. Generate subsets for an empty array, one element and three elements.
7. Explain why duplicate values at different positions can create duplicate-looking subsets.

## Checkpoint

- [ ] Explain two's-complement representation and the sign bit.
- [ ] Derive the mask for a requested bit.
- [ ] Explain why Java shift distances must be validated.
- [ ] Prove the XOR cancellation used by Single Number.
- [ ] Trace Brian Kernighan's method.
- [ ] Explain why subset generation takes exponential time and space.
